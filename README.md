# My Drink Tracker

**Alcohol intake (standard drinks) tracker with a weekly widget · Tracker spożycia alkoholu (SU) z tygodniowym widżetem**

🇬🇧 English · [🇵🇱 Polski](README.pl.md)

[![CI](https://github.com/pi0trdotsys/My-Drink-Tracker/actions/workflows/ci.yml/badge.svg)](https://github.com/pi0trdotsys/My-Drink-Tracker/actions/workflows/ci.yml)
[![License](https://img.shields.io/github/license/pi0trdotsys/My-Drink-Tracker)](LICENSE)
[![Latest release](https://img.shields.io/github/v/release/pi0trdotsys/My-Drink-Tracker)](https://github.com/pi0trdotsys/My-Drink-Tracker/releases/latest)
![Kotlin](https://img.shields.io/badge/Kotlin-Android-7F52FF?logo=kotlin&logoColor=white)

Tracking alcohol intake over the current week: logging drinks converted to standard units (SU), a weekday chart, limits and warnings, and a scalable widget (2×1 / 2×2 / 4×2) that keeps the most important information always visible.

The repository contains two variants:

- **Web mockups (TypeScript)** – `src/`, built in [Lovable](https://lovable.dev) (React + TanStack + Tailwind). A visualisation of the widget in three sizes and of the app screens.
- **Native Android app (Kotlin)** – `android/`, a complete, working implementation of the mockups in Jetpack Compose.

## Preview

The widget in three sizes – scalable down to 2×1 while keeping all the key information:

![Alcohol intake widget in sizes 4x2, 2x2 and 2x1](android/docs/widget-sizes.svg)

<table>
  <tr>
    <td align="center"><img src="android/docs/home.svg" width="240" alt="Week screen"><br><sub><b>Week</b> · widget + BAC</sub></td>
    <td align="center"><img src="android/docs/log.svg" width="240" alt="Log screen"><br><sub><b>Log</b> · also backdated</sub></td>
    <td align="center"><img src="android/docs/settings.svg" width="240" alt="Settings screen"><br><sub><b>Settings</b> · BAC calculator</sub></td>
  </tr>
</table>

"Week-planning" notifications, with the sound of clinking glasses:

![Notifications that plan the week](android/docs/notifications.svg)

## Features

- **Drink logging** – ready-made types (beer, wine, vodka, whisky, gin, cocktail, prosecco), custom types, volume/strength sliders, an SU converter and an entry history; entries can also be logged backdated.
- **Limits and statuses** – weekly limit, maximum days with alcohol, a warning threshold, and the statuses `W normie / Uwaga / Przekroczono` (in range / careful / exceeded).
- **Blood alcohol content (BAC)** – an estimate of per-mille values with the Widmark formula from body weight and sex, with the time to sobriety. The "don't drive" warning starts at 0.2‰, the Polish limit; the app also advises against driving below it, because the number is only an estimate.
- **Notifications** – when approaching the limit, after exceeding it, and a weekly summary (WorkManager); notifications that turn the remaining limit into concrete beers.
- **Home-screen widget** (Glance) – scalable, reads the same data.
- **Fancy touches** – a golden "shimmer" on the main number, rotating witty lines, a sober-days counter with badges, and notifications with character.
- **Kropi integration** – every logged drink is also passed to the Kropi hydration app as alcohol (details in [`android/README.md`](android/README.md)).
- **In-app updates** – the app offers a new version by itself, lists every change since the installed one (skipped versions included), and downloads, verifies (SHA-256, package, version, signature) and installs it. "What's new" and the full history stay in the app. All changes are in [`CHANGELOG.md`](CHANGELOG.md).
- An experimental 18+ "Grażyna" theme with vulgar humour (opt-in, behind a confirmation).

The full feature list is in [`android/README.md`](android/README.md).

## Tech stack

- **Android (`android/`):** Kotlin, Jetpack Compose (Material 3), Glance (widget), DataStore, WorkManager. minSdk 26, targetSdk 36.
- **Web mockups (`src/`):** TypeScript, React, TanStack, Tailwind, built in Lovable.
- **CI:** GitHub Actions.

## Getting started

Download the ready-made APK from [Releases](https://github.com/pi0trdotsys/My-Drink-Tracker/releases/latest), or build the Android app yourself:

```sh
cd android
./gradlew :app:assembleDebug
# APK: android/app/build/outputs/apk/debug/app-debug.apk
```

Details are in [`android/README.md`](android/README.md).

To run the web mockups you need Node.js and npm - [install with nvm](https://github.com/nvm-sh/nvm#installing-and-updating):

```sh
git clone https://github.com/pi0trdotsys/My-Drink-Tracker.git
cd My-Drink-Tracker
npm i
npm run dev
```

## Project status

Active.

## License

MIT - see [LICENSE](LICENSE).

## Web mockups (`src/`)

This project was built with [Lovable](https://lovable.dev).

### Build with Lovable

Continue developing this project in the [Lovable editor](https://lovable.dev/projects/4d99f760-d174-4881-8dd7-f35e587999b1).

- **Ship faster**: describe what you want to build and Lovable handles the code.
- **Stay in sync**: every change made in Lovable is committed straight to this repository.
- **Full ownership**: this code is yours. Push to `main` on GitHub and your changes sync back into Lovable, ready for your next prompt.
