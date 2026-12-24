# My Drink Tracker

**Alcohol intake (standard drinks) tracker with a weekly widget · Tracker spożycia alkoholu (SU) z tygodniowym widżetem**

[🇬🇧 English](README.md) · 🇵🇱 Polski

[![CI](https://github.com/pi0trdotsys/My-Drink-Tracker/actions/workflows/ci.yml/badge.svg)](https://github.com/pi0trdotsys/My-Drink-Tracker/actions/workflows/ci.yml)
[![License](https://img.shields.io/github/license/pi0trdotsys/My-Drink-Tracker)](LICENSE)
[![Najnowsze wydanie](https://img.shields.io/github/v/release/pi0trdotsys/My-Drink-Tracker)](https://github.com/pi0trdotsys/My-Drink-Tracker/releases/latest)
![Kotlin](https://img.shields.io/badge/Kotlin-Android-7F52FF?logo=kotlin&logoColor=white)

Śledzenie spożycia alkoholu w bieżącym tygodniu: logowanie trunków przeliczanych na
jednostki standardowe (SU), wykres dni tygodnia, limity i ostrzeżenia oraz skalowalny
widget (2×1 / 2×2 / 4×2) z najważniejszymi informacjami zawsze widocznymi.

Repozytorium zawiera dwa warianty:

- **Makiety webowe (TypeScript)** – `src/`, zbudowane w [Lovable](https://lovable.dev)
  (React + TanStack + Tailwind). Wizualizacja widgetu w trzech rozmiarach i ekranów aplikacji.
- **Natywna aplikacja Android (Kotlin)** – `android/`, pełne, działające odwzorowanie makiet
  w Jetpack Compose.

## Podgląd

Widget w trzech rozmiarach – skalowalny do 2×1 z zachowaniem wszystkich kluczowych informacji:

![Widget spożycia alkoholu w rozmiarach 4x2, 2x2 i 2x1](android/docs/widget-sizes.svg)

<table>
  <tr>
    <td align="center"><img src="android/docs/home.svg" width="240" alt="Ekran Tydzień"><br><sub><b>Tydzień</b> · widget + BAC</sub></td>
    <td align="center"><img src="android/docs/log.svg" width="240" alt="Ekran Zaloguj"><br><sub><b>Zaloguj</b> · także wstecz</sub></td>
    <td align="center"><img src="android/docs/settings.svg" width="240" alt="Ekran Ustawienia"><br><sub><b>Ustawienia</b> · kalkulator BAC</sub></td>
  </tr>
</table>

Powiadomienia „planujące" tydzień, z dźwiękiem brzdęku kieliszków:

![Powiadomienia z planowaniem tygodnia](android/docs/notifications.svg)

## Funkcje

- **Logowanie trunków** – gotowe typy (piwo, wino, wódka, whisky, gin, drink, prosecco),
  własne typy, suwaki objętości/mocy, przelicznik SU, historia wpisów; wpisy można też dodawać wstecz.
- **Limity i statusy** – limit tygodniowy, maks. dni z alkoholem, próg ostrzeżenia,
  statusy `W normie / Uwaga / Przekroczono`.
- **Poziom alkoholu we krwi (BAC)** – szacowanie promili wzorem Widmarka na podstawie
  masy ciała i płci, wraz z czasem do trzeźwości. Ostrzeżenie „Nie prowadź" pojawia się od 0,2‰,
  czyli od polskiego limitu; poniżej aplikacja też odradza jazdę, bo wynik to tylko szacunek.
- **Powiadomienia** – przy zbliżaniu do limitu, po jego przekroczeniu oraz cotygodniowe
  podsumowanie (WorkManager); powiadomienia przeliczające pozostały limit na konkretne piwa.
- **Widget na ekran główny** (Glance) – skalowalny, czyta te same dane.
- **Fancy smaczek** – złoty „shimmer" na głównej liczbie, rotujące dowcipne hasła, licznik
  trzeźwych dni z odznakami oraz powiadomienia z charakterem.
- **Integracja z Kropi** – każdy zalogowany trunek trafia też do aplikacji nawodnienia Kropi
  jako alkohol (szczegóły w [`android/README.md`](android/README.md)).
- **Aktualizacje z poziomu aplikacji** – aplikacja sama proponuje nową wersję, wypisuje wszystkie
  zmiany od zainstalowanej (także z pominiętych wydań), pobiera ją, sprawdza (SHA-256, pakiet,
  wersja, podpis) i instaluje. „Co nowego" i cała historia zostają w aplikacji. Lista zmian jest
  w [`CHANGELOG.md`](CHANGELOG.md).
- Eksperymentalny motyw „Grażyna" (18+) z wulgarnym humorem (opcjonalny, po potwierdzeniu).

Pełna lista funkcji jest w [`android/README.md`](android/README.md).

## Technologie

- **Android (`android/`):** Kotlin, Jetpack Compose (Material 3), Glance (widget), DataStore, WorkManager. minSdk 26, targetSdk 36.
- **Makiety webowe (`src/`):** TypeScript, React, TanStack, Tailwind, zbudowane w Lovable.
- **CI:** GitHub Actions.

## Jak zacząć

Pobierz gotowy plik APK z sekcji [Releases](https://github.com/pi0trdotsys/My-Drink-Tracker/releases/latest)
albo zbuduj aplikację Android samodzielnie:

```sh
cd android
./gradlew :app:assembleDebug
# APK: android/app/build/outputs/apk/debug/app-debug.apk
```

Szczegóły w [`android/README.md`](android/README.md).

Do uruchomienia makiet webowych potrzebujesz Node.js i npm - [instalacja przez nvm](https://github.com/nvm-sh/nvm#installing-and-updating):

```sh
git clone https://github.com/pi0trdotsys/My-Drink-Tracker.git
cd My-Drink-Tracker
npm i
npm run dev
```

## Status projektu

Aktywny.

## Licencja

MIT - zobacz [LICENSE](LICENSE).

## Makiety webowe (`src/`)

Projekt zbudowany w [Lovable](https://lovable.dev).

### Build with Lovable

Rozwijaj projekt dalej w [edytorze Lovable](https://lovable.dev/projects/4d99f760-d174-4881-8dd7-f35e587999b1).

- **Szybciej**: opisz, co chcesz zbudować, a Lovable zajmie się kodem.
- **Synchronizacja**: każda zmiana w Lovable jest commitowana prosto do tego repozytorium.
- **Pełna własność**: ten kod jest Twój. Wypchnij zmiany na `main` na GitHubie, a wrócą do Lovable.
