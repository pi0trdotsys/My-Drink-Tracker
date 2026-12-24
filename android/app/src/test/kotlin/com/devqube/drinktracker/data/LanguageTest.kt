package com.devqube.drinktracker.data

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.io.File
import java.time.LocalDate
import java.time.ZoneId

/** Aplikacja mówi po polsku i po angielsku, a zmiana języka nie rusza zapisanych danych. */
class LanguageTest {

    private val polishLetters = Regex("[ąćęłńóśźżĄĆĘŁŃÓŚŹŻ]")

    @Before
    fun english() = AppLanguage.setForTest(polish = false)

    @After
    fun backToPolish() = AppLanguage.setForTest(polish = true)

    private fun week(vararg units: Double) =
        WeekData("", units.map { DayEntry("", it) } + List(7 - units.size) { DayEntry("", 0.0) }, 3, 14.0, 4, 0.8)

    private val weeks = listOf(week(2.0), week(4.0, 4.0, 3.8), week(13.5), week(14.0), week(8.0, 8.0), week(0.5, 0.5, 0.5, 0.5, 0.5))

    private val nudges = listOf(
        Nudge.DontDrive(0.6, 4.0), Nudge.AfterYesterday, Nudge.WeekOver(2.0, 0), Nudge.DaysUsedUp,
        Nudge.WeekendBudget(1, 2.0), Nudge.DryStreak(5), Nudge.EveningStop(5.0), Nudge.EveningDry,
    )

    /** Wszystko, co głos potrafi powiedzieć przy danym ziarnie. */
    private fun allTexts(v: Voice, seed: Int): List<String> = buildList {
        addAll(listOf(v.homeEyebrow, v.homeTitle, v.bacEyebrow, v.logTitle, v.addButton, v.recentTitle, v.weekHeader, v.quickAdd))
        Status.entries.forEach { s ->
            add(v.statusLabel(s)); add(v.tagline(s, seed))
            Moment.entries.forEach { m ->
                listOf(0, 3).forEach { n -> WidgetMoment(s, n, n, m, seed).let { add(v.widgetLine(it)); add(v.widgetSpeech(it)) } }
            }
        }
        add(v.daysLabel(2, 4, long = true)); add(v.daysLabel(2, 4, long = false))
        BacLevel.entries.forEach { addAll(v.bacLabel(it).toList()) }
        listOf(0, 1, 7).forEach { add(v.streakLine(it)) }
        weeks.map(::statusDetails).forEach { d ->
            addAll(v.planMessage(d, 2.0).toList()); addAll(v.weeklyMessage(d, 2).toList()); addAll(v.alert(d).toList())
            addAll(d.reasons); v.meter(d)?.let { add(it.mood) }
        }
        nudges.forEach { addAll(v.nudge(it).toList()) }
    }

    private fun voice(theme: AppTheme, level: Vulgarity, seed: Int): Voice =
        if (theme == AppTheme.GRAZYNA) EnglishGrazynaVoice(level) { seed * 60_000L } else voiceFor(theme, level)

    @Test
    fun `no voice says anything in Polish when the app is in English`() {
        for (seed in 0..120) for (theme in AppTheme.entries) for (level in Vulgarity.entries) {
            allTexts(voice(theme, level, seed), seed).forEach { text ->
                assertTrue("pusty tekst", text.isNotBlank())
                assertFalse("po polsku: $text", polishLetters.containsMatchIn(text) || Regex("\\bdni\\b|\\bpiw").containsMatchIn(text))
            }
        }
    }

    @Test
    fun `English Grazyna keeps the swearing level`() {
        val sharp = (0..120).flatMap { allTexts(voice(AppTheme.GRAZYNA, Vulgarity.SHARP, it), it) }.joinToString(" ").lowercase()
        val max = (0..120).flatMap { allTexts(voice(AppTheme.GRAZYNA, Vulgarity.MAX, it), it) }.joinToString(" ").lowercase()
        EnglishGrazynaLexicon.hardRoots.forEach { root ->
            assertFalse("„$root” w poziomie Ostry", sharp.contains(root))
            assertTrue("brak „$root” w poziomie MAX", max.contains(root))
        }
    }

    @Test
    fun `any alcohol comes with a warning against driving in English too`() {
        val warnings = listOf("don't drive", "behind the wheel", "car keys")
        for (theme in AppTheme.entries) for (level in Vulgarity.entries) (BacLevel.entries - BacLevel.SOBER).forEach { bac ->
            val text = voice(theme, level, 0).bacLabel(bac).toList().joinToString(" ").lowercase()
            assertTrue("$bac: $text", warnings.any { it in text })
        }
    }

    @Test
    fun `numbers, days and plurals follow the language`() {
        val monday = LocalDate.of(2026, 7, 27)
        assertEquals("9.8", fmt(9.8))
        assertEquals("1 day", days(1))
        assertEquals("3 beers", "3 " + Fancy.beerWord(3))
        assertEquals("27 Jul – 2 Aug", buildWeek(emptyList(), AppSettings(), ZoneId.of("Europe/Warsaw"), monday).range)
        AppLanguage.setForTest(polish = true)
        assertEquals("9,8", fmt(9.8))
        assertEquals("1 dzień", days(1))
        assertEquals("4 dni", days(4))
        assertEquals("27 lip – 2 sie", buildWeek(emptyList(), AppSettings(), ZoneId.of("Europe/Warsaw"), monday).range)
    }

    @Test
    fun `ready-made names are translated only on screen and names from the user stay`() {
        assertEquals("Beer", drinkName("Piwo"))
        assertEquals("Cocktail", drinkName("Drink"))
        assertEquals("Śliwowica od wujka", drinkName("Śliwowica od wujka"))
        assertEquals("Piwo", DrinkType("custom_1", "Piwo", "🍺", 500, 6.0, custom = true).label)
        AppLanguage.setForTest(polish = true)
        assertEquals("Piwo", drinkName("Beer"))
        assertEquals("Drink", drinkName("Drink"))
        // Zapis się nie zmienia, więc dane sprzed aktualizacji są takie same.
        assertEquals("Piwo", DEFAULT_DRINK_TYPES.first().name)
        assertEquals(listOf("beer", "wine", "vodka", "whisky", "gin", "drink", "prosecco"), DEFAULT_DRINK_TYPES.map { it.id })
    }

    /** `tr()` i [Voice] wymagają obu języków; ten test pilnuje, żeby nikt nie wpisał polskiego napisu z ich pominięciem. */
    @Test
    fun `Polish text stands only next to English`() {
        val pairedFiles = setOf("AppLanguage.kt", "Voice.kt", "VoiceEnglish.kt", "GrazynaLexicon.kt", "Models.kt")
        val pairs = Regex("(MALE|FEMALE|HOME|LOG|SETTINGS)\\(\"[^\"]*\", \"[^\"]*\"|\"[^\"]*\" to \"[^\"]*\"|DrinkType\\(\"[^\"]*\", \"[^\"]*\"")
        val missing = File("src/main/kotlin").walk()
            .filter { it.extension == "kt" && it.name !in pairedFiles }
            .flatMap { file ->
                val code = file.readText()
                    .replace(Regex("/\\*.*?\\*/", RegexOption.DOT_MATCHES_ALL), "")
                    .replace(Regex("(?m)^\\s*//.*$|\\s// .*$"), "")
                    .replace(pairs, "")
                Regex("\"[^\"\\n]*\"").findAll(withoutPairs(code)).map { it.value }
                    .filter { polishLetters.containsMatchIn(it) }
                    .map { "${file.name}: $it" }
            }.toList()
        assertEquals(emptyList<String>(), missing)
    }

    /** Kod bez wywołań `tr(…)` razem z ich zawartością. */
    private fun withoutPairs(code: String): String {
        val out = StringBuilder()
        var i = 0
        while (i < code.length) {
            val call = code.startsWith("tr(", i) && (i == 0 || !code[i - 1].isLetterOrDigit())
            if (!call) {
                out.append(code[i++])
                continue
            }
            var depth = 0
            i += 2
            do {
                if (code[i] == '(') depth++
                if (code[i] == ')') depth--
                i++
            } while (depth > 0 && i < code.length)
        }
        return out.toString()
    }
}
