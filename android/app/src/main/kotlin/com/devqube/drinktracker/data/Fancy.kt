package com.devqube.drinktracker.data

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

/**
 * "Fancy smaczek" – lekki, dowcipny charakter aplikacji: rotujące hasła,
 * licznik trzeźwych dni oraz teksty powiadomień z pazurem.
 */
object Fancy {

    private val okTaglines get() = listOf(
        tr("Twoja wątroba przybija Ci piątkę 🖐️", "Your liver gives you a high five 🖐️"),
        tr("Forma mistrzowska. Tak trzymaj! ✨", "Champion form. Keep it up! ✨"),
        tr("Spokojna głowa – trzymasz się planu 🧊", "All calm, you are sticking to the plan 🧊"),
        tr("Nawodnienie > procenty. Dobra robota 💧", "Hydration > alcohol. Well done 💧"),
    )
    private val warnTaglines get() = listOf(
        tr("Ostatnia prosta – może dziś woda? 💧", "Final stretch: water today, maybe? 💧"),
        tr("Balansujesz na krawędzi limitu 🎚️", "You are right on the edge of the limit 🎚️"),
        tr("Jeszcze chwila i limit powie „dość” ⏳", "Any moment now the limit will say “enough” ⏳"),
    )
    private val overTaglines get() = listOf(
        tr("Czas na tryb detoks 🌿", "Time for detox mode 🌿"),
        tr("Limit macha białą flagą 🏳️", "The limit is waving a white flag 🏳️"),
        tr("Dziś wygrywa herbata 🍵", "Tea wins today 🍵"),
    )

    fun tagline(status: Status, seed: Int): String {
        val pool = when (status) {
            Status.OK -> okTaglines
            Status.WARN -> warnTaglines
            Status.OVER -> overTaglines
        }
        return pool[(seed % pool.size + pool.size) % pool.size]
    }

    /** Emblemat statusu na widgecie/nagłówku. */
    fun emblem(status: Status): String = when (status) {
        Status.OK -> "🟢"
        Status.WARN -> "🟡"
        Status.OVER -> "🔴"
    }

    /**
     * Liczba kolejnych najświeższych dni bez alkoholu (dry streak), licząc wstecz
     * od dziś aż do ostatniego dnia z alkoholem. Bez historii picia zwraca 0.
     */
    fun dryStreak(
        entries: List<DrinkEntry>,
        zone: ZoneId = ZoneId.systemDefault(),
        today: LocalDate = LocalDate.now(zone),
    ): Int {
        if (entries.isEmpty()) return 0
        val drinkingDays = entries
            .map { Instant.ofEpochMilli(it.timestamp).atZone(zone).toLocalDate() }
            .toSet()
        val lastDrink = drinkingDays.max()
        var streak = 0
        var day = today
        // Dzisiaj liczy się tylko, jeśli nic dziś nie wypito.
        while (day !in drinkingDays && !day.isBefore(lastDrink)) {
            streak++
            day = day.minusDays(1)
        }
        return streak
    }

    fun streakBadge(streak: Int): String = when {
        streak >= 30 -> "🏆"
        streak >= 14 -> "🥇"
        streak >= 7 -> "🔥"
        streak >= 3 -> "⭐"
        streak >= 1 -> "🌱"
        else -> "🍻"
    }

    fun streakLine(streak: Int): String = when (streak) {
        0 -> tr("Dziś już z procentami – jutro nowe otwarcie", "A drink today, a fresh start tomorrow")
        1 -> tr("1 trzeźwy dzień – dobry początek!", "1 sober day, a good start!")
        else -> tr("$streak trzeźwych dni z rzędu ${streakBadge(streak)}", "$streak sober days in a row ${streakBadge(streak)}")
    }

    // --- System "planowania" tygodnia: ile jeszcze możesz wypić ---

    /** Odmiana: 1 piwo, 2–4 piwa, 5+ piw; po angielsku 1 beer, 2 beers. */
    fun beerWord(n: Int): String {
        if (!AppLanguage.polish.value) return if (n == 1) "beer" else "beers"
        val m10 = n % 10
        val m100 = n % 100
        return when {
            n == 1 -> "piwo"
            m10 in 2..4 && m100 !in 12..14 -> "piwa"
            else -> "piw"
        }
    }

    /** Ile piw (dla podanego przelicznika 1 piwa w SU) mieści się w pozostałym limicie. */
    fun beersLeft(remainingUnits: Double, oneBeerUnits: Double): Int {
        if (oneBeerUnits <= 0) return 0
        return kotlin.math.floor(remainingUnits / oneBeerUnits).toInt().coerceAtLeast(0)
    }

    /**
     * Komunikat "planujący" po zalogowaniu trunku: ile jeszcze możesz wypić,
     * wyrażone również w konkretnych piwach, z podpowiedzią by dobrze to rozplanować.
     */
    fun planMessage(details: StatusDetails, oneBeerUnits: Double): Pair<String, String> {
        if (details.status == Status.OVER) {
            val title = tr("Stop na ten tydzień 🛑", "Stop for this week 🛑")
            val body = if (details.overUnits > 0)
                tr("W tym tygodniu już więcej nie pij — jesteś ${fmt(details.overUnits)} SU ponad plan. Reset w poniedziałek 🔁", "No more this week: you are ${fmt(details.overUnits)} SU over the plan. It resets on Monday 🔁")
            else
                tr("Wykorzystano wszystkie dni z alkoholem (${details.drinkingDays}/${details.drinkingDays + details.remainingDays}). Do poniedziałku odpuść 🔁", "You have used all your drinking days (${details.drinkingDays}/${details.drinkingDays + details.remainingDays}). Give it a rest until Monday 🔁")
            return title to body
        }

        val remaining = details.remainingUnits
        val beers = beersLeft(remaining, oneBeerUnits)
        val daysTail = if (details.remainingDays > 0) tr(" i ${days(details.remainingDays)} z alkoholem", " and ${days(details.remainingDays)} with alcohol") else tr(", ale dni z alkoholem masz już wykorzystane", ", but no drinking days")

        return when {
            remaining <= 0.05 ->
                tr("To był ostatni w tym tygodniu 🎯", "That was the last one this week 🎯") to
                    tr("Limit dokładnie wykorzystany. Resztę tygodnia zaplanuj na spokojnie 🧘", "Exactly at the limit. Take the rest of the week easy 🧘")
            beers == 0 ->
                tr("Ostatnie krople 🤏", "Last drops 🤏") to
                    tr("Zostało Ci mniej niż jedno piwo (${fmt(remaining)} SU)$daysTail. Trzymaj się planu!", "You have less than one beer left (${fmt(remaining)} SU)$daysTail. Stick to the plan!")
            else -> {
                val head = if (details.status == Status.WARN) tr("Blisko limitu ${emblem(details.status)}", "Close to the limit ${emblem(details.status)}") else tr("Plan tygodnia 🍺", "Plan for the week 🍺")
                head to
                    tr("Zostało Ci maksymalnie $beers ${beerWord(beers)} (${fmt(remaining)} SU)$daysTail. Zaplanuj to dobrze 📅", "You have at most $beers ${beerWord(beers)} left (${fmt(remaining)} SU)$daysTail. Plan it well 📅")
            }
        }
    }

    // --- Teksty powiadomień z charakterem ---

    fun warnNotification(details: StatusDetails): Pair<String, String> =
        tr("Blisko limitu 🟡", "Close to the limit 🟡") to
            tr("${tagline(Status.WARN, details.drinkingDays)} Zostało ${fmt(details.remainingUnits)} SU.", "${tagline(Status.WARN, details.drinkingDays)} ${fmt(details.remainingUnits)} SU left.")

    fun overNotification(details: StatusDetails): Pair<String, String> =
        tr("Limit przekroczony 🔴", "Over the limit 🔴") to
            "${tagline(Status.OVER, details.drinkingDays)} ${details.message}"

    fun weeklyNotification(details: StatusDetails, streak: Int): Pair<String, String> {
        val title = tr("Podsumowanie tygodnia ${emblem(details.status)}", "Your week ${emblem(details.status)}")
        val verdict = when (details.status) {
            Status.OK -> tr("Tydzień w normie – ${fmt(details.total)} SU. ${streakLine(streak)}", "Within limits this week: ${fmt(details.total)} SU. ${streakLine(streak)}")
            Status.WARN -> tr("Blisko granicy – ${fmt(details.total)} SU w ${days(details.drinkingDays)}.", "Close to the line: ${fmt(details.total)} SU in ${days(details.drinkingDays)}.")
            Status.OVER -> tr("Przekroczono limit o ${fmt(details.overUnits)} SU. Nowy tydzień = nowy start.", "${fmt(details.overUnits)} SU over the limit. New week, new start.")
        }
        return title to verdict
    }
}
