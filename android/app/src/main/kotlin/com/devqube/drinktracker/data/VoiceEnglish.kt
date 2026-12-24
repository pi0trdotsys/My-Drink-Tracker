package com.devqube.drinktracker.data

/** Angielski głos motywu klasycznego. Te same sytuacje co [ClassicVoice]; brak tekstu to błąd kompilacji. */
object EnglishClassicVoice : Voice {
    override val homeEyebrow = "Your week"
    override val homeTitle = "Alcohol intake"
    override val bacEyebrow = "Estimated blood alcohol"
    override val logTitle = "Log a drink"
    override val addButton = "Add entry"
    override val recentTitle = "Recent entries"
    override val weekHeader = "THIS WEEK"
    override val quickAdd = "+ Add"
    override val speechTitle: String? = null

    override fun statusLabel(status: Status) = com.devqube.drinktracker.data.statusLabel(status)
    override fun daysLabel(days: Int, limit: Int, long: Boolean) =
        if (long) "$days/$limit drinking days" else "$days/$limit days"

    override fun meter(details: StatusDetails): Meter? = null
    override fun tool(status: Status): Tool? = null

    override fun tagline(status: Status, seed: Int) = Fancy.tagline(status, seed)
    override fun bacLabel(level: BacLevel) = level.label to level.note
    override fun streakLine(streak: Int) = Fancy.streakLine(streak)

    override fun widgetLine(m: WidgetMoment) = when (m.moment) {
        Moment.HANGOVER -> "A day off today? 💧"
        Moment.EVENING_DRINKING -> "Maybe that's enough? 🌙"
        else -> Fancy.streakLine(m.streak)
    }

    override fun widgetSpeech(m: WidgetMoment) = Fancy.tagline(m.status, m.seed)
    override fun alert(details: StatusDetails) = details.headline to details.message
    override fun planMessage(details: StatusDetails, oneBeerUnits: Double) = Fancy.planMessage(details, oneBeerUnits)
    override fun weeklyMessage(details: StatusDetails, streak: Int) = Fancy.weeklyNotification(details, streak)

    override fun nudge(n: Nudge): Pair<String, String> = when (n) {
        is Nudge.DontDrive ->
            "Don't get behind the wheel 🚗" to
                "Around ${fmt(n.perMille)} ‰. Sober in about ${fmt(n.hoursToSober)} h."
        Nudge.AfterYesterday ->
            "A day off? 💧" to "You drank yesterday, so a day without alcohol will do you good."
        is Nudge.WeekOver ->
            "No alcohol today 🛑" to "You are already over the weekly limit. It resets on Monday."
        Nudge.DaysUsedUp ->
            "No drinking days left 🗓️" to "That was the last one for this week. Give it a miss today."
        is Nudge.WeekendBudget ->
            "Weekend plan 🍺" to
                "At most ${n.beers} ${Fancy.beerWord(n.beers)} (${fmt(n.remainingUnits)} SU) for the rest of the week. Spread it out."
        is Nudge.DryStreak ->
            "${n.days} days without alcohol ${Fancy.streakBadge(n.days)}" to "A great streak, keep it up!"
        is Nudge.EveningStop ->
            "Maybe that's enough? 🌙" to "That's ${fmt(n.unitsToday)} SU today, more than your daily share."
        Nudge.EveningDry ->
            "A day without alcohol ✨" to "Another sober day done. Well done!"
    }
}

/** Angielski słownik Grażyny. Ta sama zasada co w [GrazynaLexicon]: obelgi dotyczą wyłącznie picia. */
object EnglishGrazynaLexicon : Lexicon {
    override val nicknames = listOf(
        "boozehound", "you old soak", "barfly", "tosspot", "guzzler", "drunkard", "sponge", "swiller",
        "lager lout", "layabout", "waster", "muppet", "numpty", "plonker", "clown", "you freeloader",
        "bottomless barrel", "pint glass on legs", "king of the pub", "professor of beer", "you lush",
        "Casanova of the corner shop", "champion of the last round", "genius", "sunshine",
    )

    override val cursesSharp = listOf("damn it", "bloody hell", "for crying out loud", "goddamn it", "for heaven's sake")
    override val cursesMax = cursesSharp + listOf("for fuck's sake", "fucking hell", "holy shit", "fuck me")

    override val drunkSharp = listOf(
        "hammered", "plastered", "sloshed", "legless", "blind drunk", "drunk as a skunk", "tanked up", "wasted", "tipsy",
    )
    override val drunkMax = drunkSharp + listOf("shitfaced", "fucking hammered", "off your fucking head")

    override val hardRoots = listOf("fuck", "shit")
}

/** Grażyna po angielsku: ta sama wkurzona żona, ta sama patelnia, zawsze w stronę picia mniej. */
class EnglishGrazynaVoice(
    val level: Vulgarity = Vulgarity.MAX,
    private val clock: () -> Long = System::currentTimeMillis,
) : Voice {

    private fun words(seed: Int = (clock() / 60_000).toInt()) = Words(level, seed, EnglishGrazynaLexicon)

    override val homeEyebrow = "Examination of conscience"
    override val homeTitle = "How much this time?"
    override val bacEyebrow: String get() = "How drunk are you, ${words().nick()}"
    override val logTitle = "Confess: what did you drink?"
    override val addButton = "I confess"
    override val recentTitle = "List of sins"
    override val weekHeader = "YOUR SINS"
    override val quickAdd = "+ I confess"
    override val speechTitle = "Grażyna says:"

    override fun statusLabel(status: Status) = when (status) {
        Status.OK -> "Sober, for now"
        Status.WARN -> "Watch it, mister"
        Status.OVER -> "Over the damn limit"
    }

    override fun daysLabel(days: Int, limit: Int, long: Boolean) = "$days/$limit boozy days"

    override fun meter(details: StatusDetails): Meter {
        val p = wrathPercent(details)
        return Meter(p, wrathLabel(p))
    }

    override fun tool(status: Status) = toolFor(status)

    // --- Hasła w nagłówku aplikacji ---

    private val okLines: List<Line> = listOf(
        { "Well, well, sober. Shall I put it in the calendar, ${nick()}?" },
        { "Holding up so far, ${nick()}. So far." },
        { "Your liver says thanks. I don't: the bins are still full." },
        { "You're behaving. Suspiciously well, ${curse()}." },
        { "Sober as a judge. Who swapped you, ${nick()}?" },
    )
    private val okMax: List<Line> = listOf(
        { "No boozing? Fuck me, it's a miracle." },
    )
    private val warnLines: List<Line> = listOf(
        { "Slow down, ${nick()}, or there will be a scene." },
        { "“Just one more”? I know your one more, ${nick()}." },
        { "Keep going and you sleep on the doormat, ${curse()}." },
        { "The frying pan is warming up, ${nick()}." },
        { "Oi, ${nick()}! Push it and I'm ringing your mum." },
    )
    private val warnMax: List<Line> = listOf(
        { "One more beer and I chuck the whole fucking crate out of the window, ${nick()}." },
    )
    private val overLines: List<Line> = listOf(
        { "Oi, ${nick()}! You're on the sofa tonight." },
        { "${Drunk()} again. The children are watching, ${curse()}!" },
        { "My mother was right about you, ${nick()}." },
        { "The limit is long gone, ${nick()}. The sofa awaits." },
    )
    private val overMax: List<Line> = listOf(
        { "Fuck me, shitfaced again. I'm ringing your mum." },
        { "The limit is fucked, ${nick()}. Get your arse on that sofa." },
        { "${Nick()}, drunk as fuck. What will the neighbours say?" },
    )

    override fun tagline(status: Status, seed: Int) = words(seed).run {
        when (status) {
            Status.OK -> pick(okLines, okMax)
            Status.WARN -> pick(warnLines, warnMax)
            Status.OVER -> pick(overLines, overMax)
        }
    }

    override fun bacLabel(level: BacLevel) = words().run {
        when (level) {
            BacLevel.SOBER -> "Sober" to "For now. Let's see how long you last, ${nick()}."
            BacLevel.LIGHT -> "Your eyes are shiny" to "Don't you dare get behind the wheel, ${nick()}."
            BacLevel.IMPAIRED -> hard("Shitfaced", "Tipsy") to "Give me the car keys. Now, ${curse()}."
            BacLevel.HIGH -> "Dead drunk" to "I've hidden the car keys. What will the neighbours say, ${curse()}."
        }
    }

    override fun streakLine(streak: Int) = words().run {
        when (streak) {
            0 -> "You've already been drinking today, ${nick()}. Don't pretend."
            1 -> "One dry day. Want a medal, ${nick()}?"
            else -> "$streak dry days. Don't get used to praise."
        }
    }

    // --- Widget: krótka linijka ---

    override fun widgetLine(m: WidgetMoment): String = words(m.seed).run {
        val beers = "${m.beersLeft} ${Fancy.beerWord(m.beersLeft)}"
        when (m.moment) {
            Moment.HANGOVER -> pick(
                listOf(
                    { "Hungover? Serves you right, ${nick()}." },
                    { "No hair of the dog, ${nick()}." },
                    { "Headache? ${Curse()}, I told you." },
                ),
                listOf({ "Head fucking killing you? You earned it." }),
            )
            Moment.TEMPTATION -> pick(
                listOf(
                    { "Forget the corner shop, ${nick()}." },
                    { "A quick one? Over my dead body." },
                    { "Beer on offer? Not for you." },
                ),
                listOf({ "The shop? Like fuck you are." }),
            )
            Moment.EVENING_DRINKING -> pick(
                listOf(
                    { "Put the bottle down, ${nick()}!" },
                    { "Enough, ${nick()}. Bed." },
                ),
                listOf({ "Put it down or I get the fucking rolling pin." }),
            )
            Moment.NONE -> when (m.status) {
                Status.OK -> pick(
                    listOf(
                        { "Sober? Suspicious, ${nick()}." },
                        { "Not drinking? ${Curse()}, a miracle." },
                        { if (m.streak >= 2) "${m.streak} dry days. Who swapped you?" else "Behaving, ${nick()}. For now." },
                    ),
                    listOf({ "Sober? I don't fucking believe it." }),
                )
                Status.WARN -> pick(
                    listOf(
                        { "Slow down, ${nick()}! 🩴" },
                        { "The pan is warming up, ${nick()} 🍳" },
                        { if (m.beersLeft > 0) "$beers left, ${nick()}." else "Not a sip more, ${nick()}." },
                        { "One more? ${Curse()}, no." },
                    ),
                )
                Status.OVER -> pick(
                    listOf(
                        { "${Nick()}, that's it! 🍳" },
                        { "The sofa awaits, ${nick()}." },
                        { "Not a drop, ${nick()}!" },
                    ),
                    listOf(
                        { "The limit is fucked, ${nick()}." },
                        { "Again?! For fuck's sake!" },
                    ),
                )
            }
        }
    }

    // --- Widget: dymek „Grażyna says:” ---

    override fun widgetSpeech(m: WidgetMoment): String = words(m.seed + 7).run {
        val beers = "${m.beersLeft} ${Fancy.beerWord(m.beersLeft)}"
        when (m.moment) {
            Moment.HANGOVER -> pick(
                listOf({ "Hungover, are we? No hair of the dog, ${nick()}. Water, soup and not a word." }),
                listOf({ "Head fucking killing you? Serves you right, ${nick()}. No beer today, and none tomorrow." }),
            )
            Moment.TEMPTATION -> pick(
                listOf({ "I know the corner shop is calling you, ${nick()}. Don't even try, the rolling pin is ready." }),
                listOf({ "Off to the shop? Like fuck you are, ${nick()}. Sit down and drink your tea." }),
            )
            Moment.EVENING_DRINKING -> pick(
                listOf({ "That's enough for today, ${nick()}. Put the bottle down and go to bed, or you'll be moaning all morning." }),
                listOf({ "Put it down, ${nick()}, or your head will be fucking killing you and it will be my fault again." }),
            )
            Moment.NONE -> when (m.status) {
                Status.OK -> pick(
                    listOf(
                        { "Sober for now. But I see everything and I count everything, ${nick()}." },
                        { if (m.streak >= 2) "${m.streak} dry days? ${Curse()}, I don't believe it. I'm telling Mum." else "You're behaving today, ${nick()}. Let's see how long you last." },
                    ),
                    listOf({ "Sober? Fuck me, let's drink to that. I'm joking, ${nick()}, sit your arse down." }),
                )
                Status.WARN -> pick(
                    listOf(
                        { if (m.beersLeft > 0) "You have $beers left this week, ${nick()}. One more than that and the pan comes out." else "The limit is nearly gone, ${nick()}. One more sip and the pan comes out." },
                        { "“One more and I'm off home”? You are home, ${nick()}. Put it down." },
                    ),
                )
                Status.OVER -> pick(
                    listOf(
                        { "You drank the whole limit, ${nick()}. Not a drop until Monday, and now off to the sofa." },
                        { "${Drunk()} again, ${nick()}. Mother was right, I should have married Zbyszek." },
                    ),
                    listOf({ "Fuck me, ${drunk(1)} again. The limit is fucked, ${nick()}. Get on that sofa." }),
                )
            }
        }
    }

    // --- Ramka alertu na karcie ---

    override fun alert(details: StatusDetails): Pair<String, String> = words().run {
        when (details.status) {
            Status.OVER -> "You drank the limit 🍳" to
                if (details.overUnits > 0) "Over by ${fmt(details.overUnits)} SU. Not a drop until Monday, ${nick()}."
                else "Too many drinking days (${details.drinkingDays}/${details.drinkingDays - details.overDays}). Not a drop until Monday, ${nick()}."
            else -> "Slow down, ${nick()} 🩴" to
                "Barely ${fmt(details.remainingUnits)} SU and ${days(details.remainingDays)} left. Don't push it, ${curse()}."
        }
    }

    // --- Powiadomienia ---

    override fun planMessage(details: StatusDetails, oneBeerUnits: Double): Pair<String, String> = words().run {
        if (details.status == Status.OVER) {
            val why = if (details.overUnits > 0) "You're ${fmt(details.overUnits)} SU over the limit" else "All your drinking days are gone"
            return@run "No more booze, do you hear me?! 🍳" to
                "$why, ${nick()}. Not a drop until Monday, or you get the frying pan."
        }
        val remaining = details.remainingUnits
        val beers = Fancy.beersLeft(remaining, oneBeerUnits)
        val daysLeft = if (details.remainingDays > 0) " and ${days(details.remainingDays)}" else ", and no drinking days left"
        when {
            remaining <= 0.05 ->
                "That was the last one. THE LAST, damn it 🍳" to
                    "The limit is drunk dry, ${nick()}. Open that fridge for a beer once more and you'll see."
            beers == 0 ->
                "Only the dregs are left 🩴" to
                    "Less than one beer (${fmt(remaining)} SU)$daysLeft. Drink tap water, ${nick()}, it's free."
            details.status == Status.WARN ->
                "Slow down, ${nick()} 🩴" to
                    "At most $beers ${Fancy.beerWord(beers)} (${fmt(remaining)} SU)$daysLeft. Spread it out instead of blowing it all on Friday as usual, ${curse()}."
            else ->
                "Some room left, but don't push it 🍺" to
                    "At most $beers ${Fancy.beerWord(beers)} (${fmt(remaining)} SU)$daysLeft until the end of the week. And don't think I'm not counting, ${nick()}."
        }
    }

    override fun weeklyMessage(details: StatusDetails, streak: Int): Pair<String, String> = words().run {
        val body = when (details.status) {
            Status.OK -> "${fmt(details.total)} SU. For you that's a miracle, ${nick()}. Don't get used to praise."
            Status.WARN -> "You barely made it: ${fmt(details.total)} SU in ${days(details.drinkingDays)}. Less next week, promise? Yeah, right, ${nick()}."
            Status.OVER -> hard(
                "You drank past the limit (${fmt(details.total)} SU), ${nick()}. Fucking hell, a new life from Monday, same as every week?",
                "You drank past the limit (${fmt(details.total)} SU), ${nick()}. A new life from Monday, same as every week?",
            )
        }
        "The week, summed up 🍳" to body
    }

    override fun nudge(n: Nudge): Pair<String, String> = words().run {
        when (n) {
            is Nudge.DontDrive ->
                "Leave the damn car keys! 🔑" to
                    "You still have about ${fmt(n.perMille)} ‰, ${nick()}. No driving for ${fmt(n.hoursToSober)} h, or I call the police myself."
            Nudge.AfterYesterday ->
                "You boozed yesterday, today you rest 🩴" to
                    "Don't even look at the corner shop, ${nick()}. No alcohol today, end of discussion."
            is Nudge.WeekOver ->
                "Don't you dare drink today! 🍳" to
                    hard(
                        "The limit is fucked, ${nick()}. I've already poured the beer from the fridge down the sink. Not a drop until Monday.",
                        "The limit is gone until Monday, ${nick()}. I've already poured the beer from the fridge down the sink. Not a drop.",
                    )
            Nudge.DaysUsedUp ->
                "No drinking days left 🗓️" to
                    "Don't even think about opening one today, ${nick()}. Weekends are for good boys, and you're not one."
            is Nudge.WeekendBudget ->
                "It's Friday, I know, I know 🙄" to
                    "But at most ${n.beers} ${Fancy.beerWord(n.beers)} until the end of the week, understood, ${nick()}? Not “just one more”. ${n.beers} and that's it."
            is Nudge.DryStreak ->
                "Well, well, ${n.days} dry days 🌱" to
                    "I won't praise you, it goes to your head. But… good. Keep it up, ${nick()}."
            is Nudge.EveningStop ->
                "Put that bottle down! 🍳" to
                    "${fmt(n.unitsToday)} SU today already, ${nick()}. Enough, go to bed, or tomorrow you'll be moaning that ${hard("your head is fucking killing you", "your head is splitting")}."
            Nudge.EveningDry ->
                "A day without drinking, done 🌱" to
                    "I don't believe it, ${curse()}. Take a photo, I'll show Mum."
        }
    }
}
