package com.devqube.drinktracker.data

import kotlin.math.max

/** Gęstość etanolu (g/ml). */
const val ETHANOL_DENSITY = 0.789

/** Gramy czystego etanolu na jedną jednostkę standardową (SU). */
const val GRAMS_PER_UNIT_DEFAULT = 10

/** Typ trunku – łatwy do dostosowania w ustawieniach. */
data class DrinkType(
    val id: String,
    val name: String,
    val emoji: String,
    val volumeMl: Int,
    val abv: Double,
    /** true dla typów dodanych przez użytkownika. */
    val custom: Boolean = false,
) {
    /** Nazwa na ekran. Własne typy zostają tak, jak wpisał je użytkownik. */
    val label: String get() = if (custom) name else drinkName(name)
}

/** Polskie i angielskie nazwy gotowych trunków oraz wpisów, którym nikt nie nadał nazwy. */
private val DRINK_NAMES = listOf(
    "Piwo" to "Beer",
    "Lampka wina" to "Glass of wine",
    "Kieliszek wódki" to "Shot of vodka",
    "Whisky" to "Whisky",
    "Gin z tonikiem" to "Gin and tonic",
    "Drink" to "Cocktail",
    "Prosecco" to "Prosecco",
    "Trunek" to "Some drink",
)

/**
 * Wpisy pamiętają nazwę z chwili zapisu, w dowolnym z dwóch języków. Zapisanych danych nie zmieniamy: tłumaczymy
 * nazwę dopiero na ekranie i tylko wtedy, gdy nadała ją aplikacja, a nie użytkownik.
 */
fun drinkName(stored: String): String =
    DRINK_NAMES.firstOrNull { (pl, en) -> stored == pl || stored == en }?.let { (pl, en) -> tr(pl, en) } ?: stored

val DEFAULT_DRINK_TYPES: List<DrinkType> = listOf(
    DrinkType("beer", "Piwo", "🍺", 500, 5.0),
    DrinkType("wine", "Lampka wina", "🍷", 150, 12.0),
    DrinkType("vodka", "Kieliszek wódki", "🥃", 50, 40.0),
    DrinkType("whisky", "Whisky", "🥃", 50, 43.0),
    DrinkType("gin", "Gin z tonikiem", "🍸", 250, 9.0),
    DrinkType("drink", "Drink", "🍹", 200, 14.0),
    DrinkType("prosecco", "Prosecco", "🍾", 120, 11.0),
)

/** Przelicza objętość i moc na jednostki standardowe (SU). */
fun toUnits(volumeMl: Double, abv: Double, gramsPerUnit: Int = GRAMS_PER_UNIT_DEFAULT): Double =
    (volumeMl * (abv / 100.0) * ETHANOL_DENSITY) / gramsPerUnit

/** Gramy czystego etanolu z objętości i mocy. */
fun toGrams(volumeMl: Double, abv: Double): Double = volumeMl * (abv / 100.0) * ETHANOL_DENSITY

/** Moc wpisana ręcznie: „4,5” i „4.5” znaczą to samo. Null, gdy to nie jest liczba od 0 do 100. */
fun parseAbv(text: String): Double? =
    text.trim().replace(',', '.').toDoubleOrNull()?.takeIf { it in 0.0..100.0 }

/** Jedno miejsce po przecinku, z przecinkiem po polsku i kropką po angielsku. */
fun fmt(n: Double): String = String.format(AppLanguage.locale, "%.1f", n)

enum class Status { OK, WARN, OVER }

fun statusLabel(status: Status): String = when (status) {
    Status.OK -> tr("W normie", "Within limits")
    Status.WARN -> tr("Uwaga", "Careful")
    Status.OVER -> tr("Przekroczono", "Exceeded")
}

data class DayEntry(val label: String, val units: Double)

data class WeekData(
    val range: String,
    val days: List<DayEntry>,
    val todayIndex: Int,
    val unitLimit: Double,
    val dayLimit: Int,
    val warnRatio: Double,
)

data class WeekSummary(val total: Double, val drinkingDays: Int, val status: Status)

fun weekSummary(week: WeekData): WeekSummary {
    val total = week.days.sumOf { it.units }
    val drinkingDays = week.days.count { it.units > 0 }
    val status = when {
        total > week.unitLimit || drinkingDays > week.dayLimit -> Status.OVER
        total >= week.unitLimit * week.warnRatio || drinkingDays >= week.dayLimit -> Status.WARN
        else -> Status.OK
    }
    return WeekSummary(total, drinkingDays, status)
}

data class StatusDetails(
    val total: Double,
    val drinkingDays: Int,
    val status: Status,
    val ratio: Double,
    val overUnits: Double,
    val remainingUnits: Double,
    val overDays: Int,
    val remainingDays: Int,
    val headline: String,
    val message: String,
    val reasons: List<String>,
)

fun statusDetails(week: WeekData): StatusDetails {
    val (total, drinkingDays, status) = weekSummary(week)
    val overUnits = max(total - week.unitLimit, 0.0)
    val remainingUnits = max(week.unitLimit - total, 0.0)
    val overDays = max(drinkingDays - week.dayLimit, 0)
    val remainingDays = max(week.dayLimit - drinkingDays, 0)
    val ratio = if (week.unitLimit > 0) total / week.unitLimit else 0.0

    val reasons = mutableListOf<String>()
    if (overUnits > 0) reasons.add(tr("+${fmt(overUnits)} SU ponad limit", "+${fmt(overUnits)} SU over the limit"))
    if (overDays > 0) reasons.add(tr("+${days(overDays)} z alkoholem ponad limit", "+${days(overDays)} with alcohol over the limit"))
    if (status == Status.WARN) {
        if (overUnits == 0.0 && remainingUnits <= week.unitLimit * (1 - week.warnRatio))
            reasons.add(tr("zostało ${fmt(remainingUnits)} SU", "${fmt(remainingUnits)} SU left"))
        if (overDays == 0 && remainingDays == 0) reasons.add(tr("wykorzystane wszystkie dni", "no drinking days left"))
    }

    val headline: String
    val message: String
    when (status) {
        Status.OVER -> {
            headline = tr("Limit przekroczony", "Over the limit")
            message = if (overUnits > 0)
                tr("Przekroczono tygodniowy limit o ${fmt(overUnits)} SU. Zrób przerwę do końca tygodnia.", "You are ${fmt(overUnits)} SU over the weekly limit. Take a break until the end of the week.")
            else
                tr("Przekroczono limit dni z alkoholem ($drinkingDays/${week.dayLimit}). Zrób przerwę do końca tygodnia.", "Too many drinking days ($drinkingDays/${week.dayLimit}). Take a break until the end of the week.")
        }
        Status.WARN -> {
            headline = tr("Blisko limitu", "Close to the limit")
            message = if (remainingUnits > 0)
                tr(
                    "Zostało tylko ${fmt(remainingUnits)} SU i ${days(remainingDays)} z alkoholem.",
                    "Only ${fmt(remainingUnits)} SU and ${days(remainingDays)} with alcohol left.",
                )
            else
                tr("Wykorzystano cały limit dni z alkoholem w tym tygodniu.", "You have used all your drinking days this week.")
        }
        Status.OK -> {
            headline = tr("W normie", "Within limits")
            message = tr(
                "Zostało ${fmt(remainingUnits)} SU i ${days(remainingDays)} z alkoholem.",
                "${fmt(remainingUnits)} SU and ${days(remainingDays)} with alcohol left.",
            )
        }
    }

    return StatusDetails(
        total, drinkingDays, status, ratio, overUnits, remainingUnits,
        overDays, remainingDays, headline, message, reasons,
    )
}
