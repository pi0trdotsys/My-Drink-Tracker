package com.devqube.drinktracker.data

import kotlin.math.max

enum class Sex(private val pl: String, private val en: String, val r: Double) {
    MALE("Mężczyzna", "Male", 0.68),
    FEMALE("Kobieta", "Female", 0.55);

    val label: String get() = tr(pl, en)
}

/** Tempo eliminacji alkoholu z krwi (‰ na godzinę). */
const val ELIMINATION_PER_HOUR = 0.15

/** Od tego stężenia (‰) pokazujemy „Nie prowadź”: to polski limit dla kierowców. */
const val DRIVING_LIMIT = 0.2

data class BacEstimate(
    /** Szacowane stężenie we krwi w promilach (‰). */
    val perMille: Double,
    /** Godziny do trzeźwości (BAC = 0). */
    val hoursToSober: Double,
    val level: BacLevel,
)

enum class BacLevel {
    SOBER,

    // Poniżej limitu też odradzamy jazdę: wynik to szacunek, a alkohol działa od pierwszego kieliszka.
    LIGHT,
    IMPAIRED,
    HIGH;

    val label: String
        get() = when (this) {
            SOBER -> tr("Trzeźwy", "Sober")
            LIGHT -> tr("Alkohol we krwi", "Alcohol in your blood")
            IMPAIRED -> tr("Nie prowadź", "Don't drive")
            HIGH -> tr("Bardzo dużo", "Very high")
        }

    val note: String
        get() = when (this) {
            SOBER -> tr("Brak alkoholu we krwi", "No alcohol in your blood")
            LIGHT -> tr("Nie prowadź, dopóki nie spadnie do zera", "Don't drive until it drops to zero")
            IMPAIRED -> tr("Alkohol spowalnia refleks i osłabia ocenę sytuacji", "Alcohol slows your reactions and clouds your judgement")
            HIGH -> tr("Nie prowadź i zadbaj o bezpieczeństwo", "Don't drive, and stay safe")
        }
}

private const val MILLIS_PER_HOUR = 3_600_000.0

fun bacLevel(perMille: Double): BacLevel = when {
    perMille <= 0.0 -> BacLevel.SOBER
    perMille < DRIVING_LIMIT -> BacLevel.LIGHT
    perMille < 1.5 -> BacLevel.IMPAIRED
    else -> BacLevel.HIGH
}

/**
 * Szacuje stężenie alkoholu we krwi w chwili [nowMillis] (model Widmarka z eliminacją).
 *
 * Trunki przetwarzane są chronologicznie: każdy dodaje `gramy / (masa × r)` ‰, a między
 * kolejnymi trunkami organizm spala [ELIMINATION_PER_HOUR] ‰/h (nie schodząc poniżej zera).
 * Dzięki temu długa przerwa „zeruje" stan, a picie przez północ liczy się poprawnie.
 * Trunki z przyszłości (względem [nowMillis]) są pomijane.
 *
 * @param drinks pary (czas w ms, gramy czystego etanolu)
 */
fun bacAt(
    drinks: List<Pair<Long, Double>>,
    weightKg: Double,
    sex: Sex,
    nowMillis: Long,
): BacEstimate {
    if (weightKg <= 0) return BacEstimate(0.0, 0.0, BacLevel.SOBER)
    val distribution = weightKg * sex.r

    var bac = 0.0
    var lastTime: Long? = null
    drinks.filter { it.first <= nowMillis && it.second > 0 }
        .sortedBy { it.first }
        .forEach { (time, grams) ->
            lastTime?.let { bac = max(bac - ELIMINATION_PER_HOUR * (time - it) / MILLIS_PER_HOUR, 0.0) }
            bac += grams / distribution
            lastTime = time
        }
    lastTime?.let { bac = max(bac - ELIMINATION_PER_HOUR * (nowMillis - it) / MILLIS_PER_HOUR, 0.0) }

    return BacEstimate(bac, bac / ELIMINATION_PER_HOUR, bacLevel(bac))
}
