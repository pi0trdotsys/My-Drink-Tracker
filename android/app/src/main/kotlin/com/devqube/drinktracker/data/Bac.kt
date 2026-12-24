package com.devqube.drinktracker.data

import kotlin.math.max

enum class Sex(val label: String, val r: Double) {
    MALE("Mężczyzna", 0.68),
    FEMALE("Kobieta", 0.55),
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

enum class BacLevel(val label: String, val note: String) {
    SOBER("Trzeźwy", "Brak alkoholu we krwi"),
    // Poniżej limitu też odradzamy jazdę: wynik to szacunek, a alkohol działa od pierwszego kieliszka.
    LIGHT("Alkohol we krwi", "Nie prowadź, dopóki nie spadnie do zera"),
    IMPAIRED("Nie prowadź", "Alkohol spowalnia refleks i osłabia ocenę sytuacji"),
    HIGH("Bardzo dużo", "Nie prowadź i zadbaj o bezpieczeństwo"),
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
