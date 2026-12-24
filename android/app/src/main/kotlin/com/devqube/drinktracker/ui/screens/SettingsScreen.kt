package com.devqube.drinktracker.ui.screens

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.devqube.drinktracker.StudioBadge
import com.devqube.drinktracker.data.AppLanguage
import com.devqube.drinktracker.data.AppTheme
import com.devqube.drinktracker.data.DrinkType
import com.devqube.drinktracker.data.KropiSync
import com.devqube.drinktracker.data.Sex
import com.devqube.drinktracker.data.Vulgarity
import com.devqube.drinktracker.data.days
import com.devqube.drinktracker.data.fmt
import com.devqube.drinktracker.data.parseAbv
import com.devqube.drinktracker.data.toUnits
import com.devqube.drinktracker.data.tr
import com.devqube.drinktracker.ui.AppViewModel
import com.devqube.drinktracker.ui.components.Card
import com.devqube.drinktracker.ui.components.Eyebrow
import com.devqube.drinktracker.ui.components.SettingSlider
import com.devqube.drinktracker.ui.theme.LocalDrinkColors
import com.devqube.drinktracker.update.UpdateCard
import com.devqube.drinktracker.update.UpdateTexts
import kotlin.math.roundToInt

@Composable
fun SettingsScreen(vm: AppViewModel, modifier: Modifier = Modifier) {
    val settings by vm.settings.collectAsStateWithLifecycle()
    val types by vm.drinkTypes.collectAsStateWithLifecycle()
    val colors = LocalDrinkColors.current
    var showAddType by remember { mutableStateOf(false) }

    val scroll = rememberScrollState()
    Column(
        modifier
            .fillMaxWidth()
            .verticalScroll(scroll)
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Card {
            Text(tr("Ustawienia limitów", "Limits"), style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(16.dp))

            SettingSlider(
                label = tr("Limit tygodniowy", "Weekly limit"),
                value = settings.unitLimit.toFloat(),
                valueText = { "${it.roundToInt()} SU" },
                onCommit = { v -> vm.updateSettings { it.copy(unitLimit = v.roundToInt().toDouble()) } },
                valueRange = 0f..30f,
                steps = 29,
            )
            Spacer(Modifier.height(10.dp))
            SettingSlider(
                label = tr("Maks. dni z alkoholem w tygodniu", "Max. drinking days a week"),
                value = settings.dayLimit.toFloat(),
                valueText = { days(it.roundToInt()) },
                onCommit = { v -> vm.updateSettings { it.copy(dayLimit = v.roundToInt()) } },
                valueRange = 0f..7f,
                steps = 6,
            )
            Spacer(Modifier.height(10.dp))
            SettingSlider(
                label = tr("Definicja jednostki (g czystego etanolu)", "One standard drink (g of pure ethanol)"),
                value = settings.gramsPerUnit.toFloat(),
                valueText = { "${it.roundToInt()} g" },
                onCommit = { v -> vm.updateSettings { it.copy(gramsPerUnit = v.roundToInt()) } },
                valueRange = 8f..14f,
                steps = 5,
            )
            Spacer(Modifier.height(10.dp))
            SettingSlider(
                label = tr("Próg ostrzeżenia", "Warning threshold"),
                value = settings.warnRatioPercent.toFloat(),
                valueText = { p ->
                    val pct = (p / 5f).roundToInt() * 5
                    "$pct% (${fmt(settings.unitLimit * pct / 100)} SU)"
                },
                onCommit = { v -> vm.updateSettings { it.copy(warnRatioPercent = (v / 5f).roundToInt() * 5) } },
                valueRange = 50f..100f,
                steps = 9,
            )
            Spacer(Modifier.height(14.dp))
            Row(
                Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(colors.surface2.copy(alpha = 0.7f))
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(tr("Powiadomienia (ostrzeżenia + podsumowanie tygodnia)", "Notifications (warnings and weekly summary)"), Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
                Switch(
                    checked = settings.notificationsEnabled,
                    onCheckedChange = { c -> vm.updateSettings { it.copy(notificationsEnabled = c) } },
                    colors = SwitchDefaults.colors(checkedTrackColor = MaterialTheme.colorScheme.primary),
                )
            }
            Spacer(Modifier.height(10.dp))
            Row(
                Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(colors.surface2.copy(alpha = 0.7f))
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(Modifier.weight(1f)) {
                    Text(tr("Przypomnienia w ciągu dnia", "Reminders during the day"), style = MaterialTheme.typography.bodyLarge)
                    Text(
                        tr("Południe, ok. 17:00 i wieczór – tylko gdy jest powód (np. wczoraj było picie, limit przekroczony).", "Noon, around 17:00 and evening, only when there is a reason (e.g. you drank yesterday or passed the limit)."),
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.muted,
                    )
                }
                Switch(
                    checked = settings.dailyNudges && settings.notificationsEnabled,
                    enabled = settings.notificationsEnabled,
                    onCheckedChange = { c -> vm.updateSettings { it.copy(dailyNudges = c) } },
                    colors = SwitchDefaults.colors(checkedTrackColor = MaterialTheme.colorScheme.primary),
                )
            }
        }

        // Dźwięk przy wpisach i integracja z Kropi.
        Card {
            Text(tr("Wpisy", "Entries"), style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(12.dp))
            SettingSwitchRow(
                title = tr("Dźwięk przy każdym wpisie", "Sound with every entry"),
                subtitle = tr(
                    "Wyłączony: dźwięk tylko przy pierwszym wpisie tygodnia i gdy status się pogarsza. " +
                        "Wyskakujące okienko i tak pojawia się tylko wtedy.",
                    "Off: a sound only with the first entry of the week and when your status gets worse. " +
                        "The pop-up appears only then anyway.",
                ),
                checked = settings.soundEveryLog && settings.notificationsEnabled,
                enabled = settings.notificationsEnabled,
                onChange = { c -> vm.updateSettings { it.copy(soundEveryLog = c) } },
            )
            Spacer(Modifier.height(10.dp))
            KropiRow(
                checked = settings.kropiSync,
                onChange = { c -> vm.updateSettings { it.copy(kropiSync = c) } },
            )
        }

        ThemeCard(
            current = settings.theme,
            vulgarity = settings.vulgarity,
            onVulgarity = { v -> vm.updateSettings { it.copy(vulgarity = v) } },
            onPick = { theme ->
                // Wejście w Grażynę włącza też jej gderanie w ciągu dnia; powrót niczego nie wyłącza.
                vm.updateSettings { it.copy(theme = theme, dailyNudges = it.dailyNudges || theme == AppTheme.GRAZYNA) }
            },
        )

        // Sekcja BAC – masa ciała i płeć.
        Card {
            Text(tr("Kalkulator poziomu alkoholu", "Blood alcohol calculator"), style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(6.dp))
            Text(
                tr("Używane do szacowania promili we krwi (wzór Widmarka).", "Used to estimate your blood alcohol level (Widmark formula)."),
                style = MaterialTheme.typography.bodyMedium,
                color = colors.muted,
            )
            Spacer(Modifier.height(14.dp))
            SettingSlider(
                label = tr("Masa ciała", "Body weight"),
                value = settings.weightKg.toFloat(),
                valueText = { "${it.roundToInt()} kg" },
                onCommit = { v -> vm.updateSettings { it.copy(weightKg = v.roundToInt().toDouble()) } },
                valueRange = 40f..150f,
                steps = 21,
            )
            Spacer(Modifier.height(14.dp))
            Text(tr("Płeć", "Sex"), style = MaterialTheme.typography.bodyMedium, color = colors.muted)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Sex.entries.forEach { s ->
                    SegChip(
                        label = s.label,
                        selected = settings.sex == s,
                        modifier = Modifier.weight(1f),
                        onClick = { vm.updateSettings { it.copy(sex = s) } },
                    )
                }
            }
        }

        Card {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Eyebrow(tr("Typy trunków", "Types of drinks"))
                Text(tr("+ Dodaj", "+ Add"), color = MaterialTheme.colorScheme.primary, modifier = Modifier.clickable { showAddType = true })
            }
            Spacer(Modifier.height(8.dp))
            types.forEach { t ->
                Row(Modifier.fillMaxWidth().padding(vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(t.emoji, fontSize = 18.sp)
                    Spacer(Modifier.width(10.dp))
                    Text(t.label, Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
                    Text(
                        "${t.volumeMl} ml · ${fmt(t.abv)}% · ${fmt(toUnits(t.volumeMl.toDouble(), t.abv, settings.gramsPerUnit))} SU",
                        style = MaterialTheme.typography.labelSmall,
                        color = colors.muted,
                    )
                    if (t.custom) {
                        IconButton(onClick = { vm.deleteCustomType(t.id) }) {
                            Icon(Icons.Default.Close, contentDescription = tr("Usuń typ", "Delete type"), tint = colors.muted)
                        }
                    }
                }
            }
        }

        LanguageCard()

        Card { UpdateCard(texts = remember { UpdateTexts(AppLanguage.polish.value) }) }

        StudioBadge(color = colors.muted)

        Spacer(Modifier.height(8.dp))
    }

    if (showAddType) {
        AddTypeDialog(
            onDismiss = { showAddType = false },
            onConfirm = { type ->
                vm.addCustomType(type)
                showAddType = false
            },
        )
    }
}

@Composable
private fun SegChip(label: String, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val colors = LocalDrinkColors.current
    Box(
        modifier
            .clip(RoundedCornerShape(14.dp))
            .background(if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.18f) else colors.surface2.copy(alpha = 0.6f))
            .border(1.dp, if (selected) MaterialTheme.colorScheme.primary else colors.border, RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            label,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
        )
    }
}

/** Język aplikacji: jak w telefonie, polski albo angielski. */
@Composable
private fun LanguageCard() {
    val context = LocalContext.current
    val chosen = AppLanguage.chosen(context)
    Card {
        // Nazwa po obu stronach, żeby dało się ją znaleźć także w obcym języku.
        Text(tr("Język · Language", "Language · Język"), style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(14.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            listOf(null to tr("Telefon", "Phone"), "pl" to "Polski", "en" to "English").forEach { (tag, name) ->
                SegChip(
                    label = name,
                    selected = tag == chosen,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        AppLanguage.choose(context, tag)
                        // Od Androida 13 ekran odświeża sam system.
                        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) (context as? Activity)?.recreate()
                    },
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            tr("„Telefon”: aplikacja mówi językiem telefonu.", "“Phone”: the app follows the language of the phone."),
            style = MaterialTheme.typography.bodyMedium,
            color = LocalDrinkColors.current.muted,
        )
    }
}

@Composable
private fun AddTypeDialog(onDismiss: () -> Unit, onConfirm: (DrinkType) -> Unit) {
    var name by remember { mutableStateOf("") }
    var emoji by remember { mutableStateOf("🥤") }
    var volume by remember { mutableStateOf("330") }
    var abv by remember { mutableStateOf("5") }
    val parsedAbv = parseAbv(abv)

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(tr("Nowy typ trunku", "New type of drink")) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(name, { name = it }, label = { Text(tr("Nazwa", "Name")) }, singleLine = true)
                OutlinedTextField(emoji, { emoji = it.take(2) }, label = { Text("Emoji") }, singleLine = true)
                OutlinedTextField(volume, { volume = it.filter(Char::isDigit) }, label = { Text(tr("Objętość (ml)", "Volume (ml)")) }, singleLine = true)
                OutlinedTextField(
                    abv, { abv = it.filter { c -> c.isDigit() || c == '.' || c == ',' } },
                    label = { Text(tr("Moc (%)", "Strength (%)")) }, singleLine = true, isError = parsedAbv == null,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                )
            }
        },
        confirmButton = {
            TextButton(enabled = parsedAbv != null, onClick = {
                val v = volume.toIntOrNull() ?: 330
                val a = parsedAbv ?: return@TextButton
                onConfirm(
                    DrinkType(
                        id = "custom_${System.currentTimeMillis()}",
                        name = name.ifBlank { tr("Własny trunek", "My drink") },
                        emoji = emoji.ifBlank { "🥤" },
                        volumeMl = v,
                        abv = a,
                        custom = true,
                    )
                )
            }) { Text(tr("Dodaj", "Add")) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(tr("Anuluj", "Cancel")) } },
    )
}

@Composable
private fun ThemeCard(
    current: AppTheme,
    vulgarity: Vulgarity,
    onVulgarity: (Vulgarity) -> Unit,
    onPick: (AppTheme) -> Unit,
) {
    val colors = LocalDrinkColors.current
    var confirmGrazyna by remember { mutableStateOf(false) }

    Card {
        Text(tr("Motyw", "Theme"), style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(6.dp))
        Text(
            tr("Wygląd, teksty, dźwięki powiadomień i widget.", "Look, texts, notification sounds and widget."),
            style = MaterialTheme.typography.bodyMedium,
            color = colors.muted,
        )
        Spacer(Modifier.height(14.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            SegChip(
                label = AppTheme.CLASSIC.label,
                selected = current == AppTheme.CLASSIC,
                modifier = Modifier.weight(1f),
                onClick = { onPick(AppTheme.CLASSIC) },
            )
            SegChip(
                label = AppTheme.GRAZYNA.label,
                selected = current == AppTheme.GRAZYNA,
                modifier = Modifier.weight(1f),
                onClick = { if (current != AppTheme.GRAZYNA) confirmGrazyna = true },
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(
            tr("🔞 Grażyna (eksperymentalny): memiczna, wulgarna „wkurzona żona” – patelnia, kapeć i gderanie w powiadomieniach.", "🔞 Grażyna (experimental): a foul-mouthed “angry wife” straight from a meme, with a frying pan, a slipper and nagging notifications."),
            style = MaterialTheme.typography.bodyMedium,
            color = colors.muted,
        )
        if (current == AppTheme.GRAZYNA) {
            Spacer(Modifier.height(14.dp))
            Text(tr("Poziom wulgarności", "How much swearing"), style = MaterialTheme.typography.bodyMedium, color = colors.muted)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Vulgarity.entries.forEach { v ->
                    SegChip(
                        label = v.label,
                        selected = vulgarity == v,
                        modifier = Modifier.weight(1f),
                        onClick = { onVulgarity(v) },
                    )
                }
            }
            Spacer(Modifier.height(6.dp))
            Text(
                if (vulgarity == Vulgarity.MAX) tr("Wszystkie przekleństwa: „ja pierdolę”, „najebany”, „w pizdu”…", "All the swearing: “fucking hell”, “shitfaced”…")
                else tr("Ksywki i „kurwa”, bez najcięższych przekleństw.", "Names and “damn it”, without the heaviest swearing."),
                style = MaterialTheme.typography.bodyMedium,
                color = colors.muted,
            )
        }
    }

    if (confirmGrazyna) {
        AlertDialog(
            onDismissRequest = { confirmGrazyna = false },
            title = { Text(tr("Włączyć Grażynę? 🍳", "Turn on Grażyna? 🍳")) },
            text = {
                Text(
                    tr(
                        "Eksperymentalny motyw 18+ z wulgaryzmami i memicznym humorem. Zmienia wygląd, teksty, " +
                            "dźwięki i widget oraz włącza przypomnienia w ciągu dnia. Domyślnie bez hamulców – " +
                            "poziom wulgarności możesz złagodzić w Ustawieniach. Wrócić możesz w każdej chwili.",
                        "An experimental 18+ theme with swearing and meme humour. It changes the look, the texts, " +
                            "the sounds and the widget, and turns on reminders during the day. No brakes by default; " +
                            "you can tone the swearing down in Settings and switch back at any time.",
                    ),
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    confirmGrazyna = false
                    onPick(AppTheme.GRAZYNA)
                }) { Text(tr("Dawaj, niech gdera", "Go on, let her nag")) }
            },
            dismissButton = { TextButton(onClick = { confirmGrazyna = false }) { Text(tr("Anuluj", "Cancel")) } },
        )
    }
}

@Composable
private fun SettingSwitchRow(
    title: String,
    subtitle: String?,
    checked: Boolean,
    enabled: Boolean = true,
    onChange: (Boolean) -> Unit,
) {
    val colors = LocalDrinkColors.current
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(colors.surface2.copy(alpha = 0.7f))
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            subtitle?.let { Text(it, style = MaterialTheme.typography.bodyMedium, color = colors.muted) }
        }
        Spacer(Modifier.width(10.dp))
        Switch(
            checked = checked,
            enabled = enabled,
            onCheckedChange = onChange,
            colors = SwitchDefaults.colors(checkedTrackColor = MaterialTheme.colorScheme.primary),
        )
    }
}

/** Wysyłanie alkoholu do Kropi – ze stanem: zainstalowana / za stara na wpisy wsteczne / brak. */
@Composable
private fun KropiRow(checked: Boolean, onChange: (Boolean) -> Unit) {
    val context = LocalContext.current
    // Sprawdzane przy każdym wejściu na ekran (np. po zainstalowaniu Kropi w tle).
    val version = remember { KropiSync.installedVersion(context) }
    val status = when {
        version == null -> tr("Nie znaleziono Kropi na tym telefonie.", "Kropi is not on this phone.")
        version < KropiSync.MIN_VERSION_WITH_TIME ->
            tr("Kropi jest za stara na wpisy wsteczne – trunki z datą wsteczną nie zostaną przekazane. Zaktualizuj Kropi do 1.14+.", "Your Kropi is too old for backdated entries, so they will not be passed on. Update Kropi to 1.14 or newer.")
        else -> tr("Każdy zalogowany trunek trafia też do Kropi jako alkohol (podnosi tam dzienny cel wody).", "Every drink you log also goes to Kropi as alcohol (it raises the daily water goal there).")
    }
    SettingSwitchRow(
        title = tr("Wysyłaj do Kropi 💧", "Send to Kropi 💧"),
        subtitle = status,
        checked = checked && version != null,
        enabled = version != null,
        onChange = onChange,
    )
}
