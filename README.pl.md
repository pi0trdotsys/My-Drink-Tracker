<div align="center">

# My Drink Tracker

**Aplikacja na Androida, która sumuje trunki z całego tygodnia i ostrzega, zanim przekroczysz własny limit.**

[🇬🇧 English](README.md) · 🇵🇱 Polski

[![CI](https://github.com/pi0trdotsys/My-Drink-Tracker/actions/workflows/ci.yml/badge.svg)](https://github.com/pi0trdotsys/My-Drink-Tracker/actions/workflows/ci.yml)
[![Wydanie](https://img.shields.io/github/v/release/pi0trdotsys/My-Drink-Tracker)](https://github.com/pi0trdotsys/My-Drink-Tracker/releases/latest)
![Android 8+](https://img.shields.io/badge/Android-8%2B-3DDC84?logo=android&logoColor=white)
[![Licencja](https://img.shields.io/github/license/pi0trdotsys/My-Drink-Tracker)](LICENSE)

[**Pobierz**](https://github.com/pi0trdotsys/My-Drink-Tracker/releases/latest) · [Lista zmian](CHANGELOG.md) · [Wszystkie funkcje](android/README.pl.md) · [Zgłoś problem](https://github.com/pi0trdotsys/My-Drink-Tracker/issues)

</div>

Wpisujesz, co było wypite, a aplikacja przelicza to na jednostki standardowe (SU), więc piwo, wino i wódkę można do siebie dodać. Wykres dni tygodnia i widget na ekranie głównym pokazują, ile zostało z limitu, który ustawiasz samodzielnie. Aplikacja szacuje też poziom alkoholu we krwi i odradza jazdę.

W telefonie aplikacja nazywa się **Drink Tracker** i jest po polsku i po angielsku.

## Zrzuty ekranu

| Tydzień | Zaloguj | Ustawienia |
|---|---|---|
| <img src="docs/screenshots/pl/week.png" width="240" alt="Ekran Tydzień: 6,6 z 14 jednostek, wykres dni tygodnia, szacowany poziom alkoholu we krwi z ostrzeżeniem, żeby nie prowadzić, i licznik trzeźwych dni"> | <img src="docs/screenshots/pl/log.png" width="240" alt="Ekran Zaloguj: trunki do wyboru, suwaki objętości i mocy, czas wpisu"> | <img src="docs/screenshots/pl/settings.png" width="240" alt="Ekran Ustawienia: suwaki limitów i przełączniki powiadomień"> |

Widget w trzech rozmiarach, 2×1, 2×2 i 4×2:

<img src="docs/screenshots/pl/widget-2x1.png" width="180" alt="Wąski widget: 6,6 z 14 jednostek i status"> <img src="docs/screenshots/pl/widget-2x2.png" width="180" alt="Kwadratowy widget z wykresem dni i przyciskiem dodawania wpisu"> <img src="docs/screenshots/pl/widget-4x2.png" width="360" alt="Szeroki widget z wykresem, statusem i przyciskiem dodawania wpisu">

Powiadomienie, które pomaga zaplanować tydzień:

<img src="docs/screenshots/pl/notification.png" width="480" alt="Powiadomienie „Plan tygodnia”: ile piw zostało i na ile dni">

Wpisy są zmyślone.

## Funkcje

- **Szybkie wpisywanie:** siedem gotowych trunków (piwo, wino, wódka, whisky, gin z tonikiem, drink, prosecco), własne typy oraz suwaki objętości i mocy. Wpis można też dodać wstecz.
- **Własne limity:** jednostki na tydzień, dni z alkoholem i próg ostrzeżenia. Status mówi `W normie`, `Uwaga` albo `Przekroczono`.
- **Szacowany poziom alkoholu we krwi:** liczony z masy ciała i płci, razem z czasem do trzeźwości.
- **Widget na ekran główny:** od 2×1 do 4×2, zawsze z liczbą, dniami i statusem. Odświeża się po każdym wpisie.
- **Powiadomienia, które planują tydzień:** po każdym wpisie aplikacja brzęka kieliszkami i podaje, ile piw zostało. Ostrzega blisko limitu i po jego przekroczeniu, a w niedzielę wieczorem wysyła podsumowanie.
- **Przypomnienia w ciągu dnia:** opcjonalne, w południe, około 17:00 i wieczorem, tylko gdy jest powód, na przykład alkohol jeszcze we krwi albo przekroczony limit.
- **Trzeźwe dni:** licznik z odznakami i krótkie hasła, które zależą od statusu.
- **Kropi:** każdy wpisany trunek trafia też do [Kropi](https://github.com/pi0trdotsys/Hydration-Buddy), aplikacji do picia wody, więc nie wpisujesz go dwa razy.
- **Aktualizacje z wnętrza aplikacji:** najpierw widzisz wszystkie zmiany, potem aplikacja pobiera, sprawdza i instaluje nową wersję.
- **Motyw Grażyna (18+):** opcjonalny, włącza się dopiero po potwierdzeniu. Wkurzona żona z patelnią bardzo wulgarnie gdera, żeby pić mniej.
- **Po polsku i po angielsku:** aplikacja mówi językiem telefonu albo tym, który wybierzesz w ustawieniach.

## Jak zacząć

### Instalacja

1. Na telefonie z Androidem 8 lub nowszym pobierz `DrinkTracker-<wersja>.apk` z [najnowszego wydania](https://github.com/pi0trdotsys/My-Drink-Tracker/releases/latest).
2. Otwórz plik. Android zapyta, czy przeglądarka może instalować aplikacje; zezwól i potwierdź.
3. W **Ustawieniach** podaj swoje limity, masę ciała i płeć. Od dwóch ostatnich zależy szacowany poziom alkoholu.
4. Żeby dodać widget, przytrzymaj puste miejsce na ekranie głównym, otwórz listę widgetów i wybierz **Spożycie alkoholu**.

### Aktualizacja

Aplikacja szuka nowej wersji po otwarciu, najwyżej co 6 godzin. Raz na dobę sprawdza też w tle, także gdy nikt jej nie otwiera, i wysyła jedno powiadomienie na wersję: z listą zmian i przyciskiem **Zaktualizuj**. Powiadomienia wyłączysz przełącznikiem w sekcji **Aktualizacje**. Przed aktualizacją wypisuje wszystkie zmiany od Twojej wersji, także z pominiętych wydań. Potem pobiera plik APK, sprawdza jego sumę SHA-256, nazwę pakietu, wersję i podpis i oddaje go Androidowi. Za pierwszym razem Android zapyta, czy Drink Tracker może instalować aplikacje. Dane zostają, a po aktualizacji aplikacja raz pokazuje, co nowego.

Możesz też sprawdzić to samodzielnie w **Ustawienia → Aktualizacje**, gdzie zostaje historia zmian.

Wersje starsze niż 1.3.0 nie umieją się aktualizować. Zainstaluj raz nowy plik APK na starą aplikację; wpisy i ustawienia zostają.

### Budowanie ze źródeł

Potrzebujesz JDK 21 i Android SDK (API 36).

```sh
git clone https://github.com/pi0trdotsys/My-Drink-Tracker.git
cd My-Drink-Tracker/android
./gradlew :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Możesz też otworzyć folder `android/` w Android Studio i uruchomić konfigurację `app`. Własna kompilacja ma inny podpis niż wydana, więc najpierw odinstaluj wydaną aplikację. To usuwa jej dane.

## Jak liczone są wyniki

- **Jednostki standardowe:** `SU = objętość w ml × moc w % / 100 × 0,789 / gramy na jednostkę`. Jedna jednostka to 10 g czystego alkoholu, a ustawić można od 8 do 14 g. Zmiana przelicza całą historię.
- **Tydzień:** od poniedziałku do niedzieli. Na początku limit to 14 SU i 4 dni z alkoholem.
- **Uwaga:** od 80% tygodniowego limitu (można ustawić od 50 do 100%) albo gdy wykorzystany jest ostatni dozwolony dzień.
- **Przekroczono:** więcej jednostek albo więcej dni, niż wynosi limit.
- **Alkohol we krwi:** wzór Widmarka, `‰ = gramy alkoholu / (masa w kg × r) − 0,15 × godziny`, gdzie `r` to 0,68 dla mężczyzn i 0,55 dla kobiet. Trunki sprzed północy też się liczą.
- **Nie prowadź:** to ostrzeżenie pojawia się od 0,2‰, czyli od polskiego limitu. Przy każdej wartości powyżej zera aplikacja odradza jazdę.

Poziom alkoholu we krwi to tylko szacunek, a nie pomiar. Nie decyduj na jego podstawie, czy możesz prowadzić.

## Prywatność

- Wpisy, limity, masa ciała i płeć są zapisane w telefonie. Nie ma konta ani analityki.
- Aplikacja łączy się tylko z GitHubem: pyta o listę wydań tego projektu i pobiera aktualizację, gdy dotkniesz przycisku. Nie wysyła niczego o Tobie ani o wpisach; GitHub widzi adres IP, jak każda strona.
- Jeśli na telefonie jest [Kropi](https://github.com/pi0trdotsys/Hydration-Buddy), dostaje objętość, czas i nazwę każdego wpisanego trunku. Obie aplikacje działają na tym samym telefonie. Wyłączysz to w **Ustawienia → Wpisy**.
- Jeśli w telefonie włączona jest kopia zapasowa Androida, może objąć dane aplikacji.

## Technologie

- **Aplikacja na Androida:** Kotlin, Jetpack Compose (Material 3), Glance do widgetu, DataStore, WorkManager
- **Wersje Androida:** od 8.0 (`minSdk 26`), budowana dla Androida 16 (`targetSdk 36`)
- **Makiety webowe:** TypeScript, React, TanStack Start, Tailwind CSS, zrobione w [Lovable](https://lovable.dev)
- **GitHub Actions:** testy, budowanie, kontrole bezpieczeństwa i wydania

## Dla deweloperów

| Ścieżka | Co jest w środku |
|---|---|
| [`android/`](android/README.pl.md) | aplikacja, z opisem wszystkich funkcji i kodu |
| `src/` | makiety webowe: widget w trzech rozmiarach i dwa ekrany aplikacji, z przykładowymi danymi |
| `docs/screenshots/` | obrazy pokazane wyżej, po angielsku (`en`) i po polsku (`pl`) |
| [`CHANGELOG.md`](CHANGELOG.md) | zmiany w każdej wersji; ten sam tekst aplikacja pokazuje przed aktualizacją i po niej |

Testy aplikacji:

```sh
cd android
./gradlew testDebugUnitTest
```

Żeby wydać wersję, podnieś `versionName` i `versionCode` w `android/app/build.gradle.kts`, opisz zmiany w `CHANGELOG.md`, scal i uruchom workflow **Release** w GitHub Actions.

Makiety powstały pierwsze i na ich podstawie zbudowano aplikację. Potrzebują [Node.js](https://github.com/nvm-sh/nvm#installing-and-updating) i otwierają się pod adresem `http://localhost:8080`:

```sh
npm i
npm run dev
```

Można je też edytować w [Lovable](https://lovable.dev/projects/4d99f760-d174-4881-8dd7-f35e587999b1). Zmiany zrobione tam trafiają do tego repozytorium, a każdy push na `main` wraca do Lovable, więc nie przepisuj historii tej gałęzi.

## Status projektu

Aktywny. Znane ograniczenia:

- Wpisy wsteczne trafiają do Kropi tylko, gdy ma ona wersję 1.14 lub nowszą.
- Makiety w `src/` niczego nie zapisują.

## Licencja

MIT, zobacz [LICENSE](LICENSE).
