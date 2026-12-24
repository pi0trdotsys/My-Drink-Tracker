<div align="center">

# My Drink Tracker

**An Android app that adds up your drinks for the week and warns you before you pass your own limit.**

🇬🇧 English · [🇵🇱 Polski](README.pl.md)

[![CI](https://github.com/pi0trdotsys/My-Drink-Tracker/actions/workflows/ci.yml/badge.svg)](https://github.com/pi0trdotsys/My-Drink-Tracker/actions/workflows/ci.yml)
[![Release](https://img.shields.io/github/v/release/pi0trdotsys/My-Drink-Tracker)](https://github.com/pi0trdotsys/My-Drink-Tracker/releases/latest)
![Android 8+](https://img.shields.io/badge/Android-8%2B-3DDC84?logo=android&logoColor=white)
[![License](https://img.shields.io/github/license/pi0trdotsys/My-Drink-Tracker)](LICENSE)

[**Download**](https://github.com/pi0trdotsys/My-Drink-Tracker/releases/latest) · [Changelog](CHANGELOG.md) · [All features](android/README.md) · [Report a problem](https://github.com/pi0trdotsys/My-Drink-Tracker/issues)

</div>

You log what you drank and the app turns it into standard drinks (SU), so beer, wine and vodka can be added up. A weekday chart and a home-screen widget show how much is left of the limit you set yourself. The app also estimates your blood alcohol level and tells you not to drive.

On the phone the app is called **Drink Tracker**. The interface is in Polish, so names from the app are given here with a translation.

## Screenshots

| Week | Log a drink | Settings |
|---|---|---|
| <img src="android/docs/home.svg" width="240" alt="Week screen: 9.8 of 14 standard drinks, a weekday chart, the estimated blood alcohol level and a counter of sober days"> | <img src="android/docs/log.svg" width="240" alt="Log screen: seven kinds of drinks, sliders for volume and strength, the time of the entry and the result in standard drinks"> | <img src="android/docs/settings.svg" width="240" alt="Settings screen: sliders for the limits, a notification switch, body weight and sex for the blood alcohol estimate"> |

The widget in three sizes:

![Widget in sizes 4×2, 2×2 and 2×1: the number of standard drinks, the weekday chart, days with alcohol and the status](android/docs/widget-sizes.svg)

Notifications that help you plan the week:

![Three notifications: how many beers are left, close to the limit, stop for this week](android/docs/notifications.svg)

*These are drawings with sample data, not photos of a phone. The app has more than they show: Settings also contain sounds, themes, Kropi and updates, and the bigger widgets have a button for adding an entry.*

## Features

- **Quick logging:** seven ready-made drinks (beer, wine, vodka, whisky, gin and tonic, cocktail, prosecco), your own types, and sliders for volume and strength. An entry can also be backdated.
- **Your own limits:** standard drinks per week, days with alcohol and the warning threshold. The status says `W normie`, `Uwaga` or `Przekroczono` (within limits, careful, exceeded).
- **Blood alcohol estimate:** calculated from body weight and sex, with the time left until you are sober.
- **Home-screen widget:** from 2×1 to 4×2, always with the number, the days and the status. It updates after every entry.
- **Notifications that plan the week:** after each entry the app clinks glasses and tells you how many beers are left. It warns you close to the limit and past it, and sends a summary on Sunday evening.
- **Reminders during the day:** optional, at noon, around 17:00 and in the evening, only when there is a reason, for example alcohol still in the blood or a limit already passed.
- **Sober days:** a counter with badges, and short lines that change with your status.
- **Kropi:** every drink you log also goes to [Kropi](https://github.com/pi0trdotsys/Hydration-Buddy), a water tracker, so you don't enter it twice.
- **Updates from inside the app:** you see every change first, then the app downloads, checks and installs the new version.
- **Grażyna theme (18+):** optional and turned on only after a confirmation. An angry wife with a frying pan nags you, in very vulgar Polish, to drink less.

## Getting started

### Install

1. On a phone with Android 8 or newer, download `DrinkTracker-<version>.apk` from the [latest release](https://github.com/pi0trdotsys/My-Drink-Tracker/releases/latest).
2. Open the file. Android asks whether your browser may install apps; allow it and confirm.
3. In **Ustawienia** (Settings) set your limits, body weight and sex. The blood alcohol estimate depends on the last two.
4. To add the widget, press and hold an empty spot on the home screen, open the widget list and choose **Spożycie alkoholu** (alcohol intake).

### Update

The app looks for a new version when you open it, at most every 6 hours. About once a day it also checks in the background, even if you never open it, and sends one notification per version, with the list of changes and an **Update** button. A switch in the **Updates** section turns the notifications off. Before the update it lists every change since your version, including the versions you skipped. Then it downloads the APK, checks its SHA-256, package name, version and signature, and hands it to Android. The first time, Android asks whether Drink Tracker may install apps. Your data stays, and after the update the app shows once what is new.

You can also check yourself in **Ustawienia → Aktualizacje** (Settings → Updates), where the history of changes is kept.

Versions older than 1.3.0 can't update themselves. Install the new APK over the old one once; your entries and settings stay.

### Build from source

You need JDK 21 and the Android SDK (API 36).

```sh
git clone https://github.com/pi0trdotsys/My-Drink-Tracker.git
cd My-Drink-Tracker/android
./gradlew :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

You can also open the `android/` folder in Android Studio and run the `app` configuration. Your own build is signed with a different key than the released one, so uninstall the released app first. This deletes its data.

## How the numbers are calculated

- **Standard drinks:** `SU = volume in ml × strength in % / 100 × 0.789 / grams per unit`. One unit is 10 g of pure alcohol, and you can set anything from 8 to 14 g. A change recalculates the whole history.
- **Week:** from Monday to Sunday. The app starts with a limit of 14 SU and 4 days with alcohol.
- **Careful:** from 80% of the weekly limit (you can set 50 to 100%), or when the last allowed day is used.
- **Exceeded:** more units or more days than the limit.
- **Blood alcohol:** the Widmark formula, `‰ = grams of alcohol / (weight in kg × r) − 0.15 × hours`, where `r` is 0.68 for men and 0.55 for women. Drinks from before midnight count too.
- **Don't drive:** the warning `Nie prowadź` starts at 0.2‰, the Polish limit. The app advises against driving at any value above zero.

The blood alcohol level is only an estimate, not a measurement. Don't use it to decide whether you can drive.

## Privacy

- Your entries, limits, weight and sex are stored on the phone. There is no account and no analytics.
- The app connects only to GitHub: it asks for the list of this project's releases and downloads an update when you tap the button. It sends nothing about you or your entries; GitHub sees your IP address, like any website.
- If [Kropi](https://github.com/pi0trdotsys/Hydration-Buddy) is installed, it receives the volume, time and name of every drink you log. Both apps are on the same phone. You can turn this off in **Ustawienia → Wpisy** (Settings → Entries).
- If Android's own backup is turned on, it may include the app's data.

## Tech stack

- **Android app:** Kotlin, Jetpack Compose (Material 3), Glance for the widget, DataStore, WorkManager
- **Android versions:** from 8.0 (`minSdk 26`), built for Android 16 (`targetSdk 36`)
- **Web mockups:** TypeScript, React, TanStack Start, Tailwind CSS, made in [Lovable](https://lovable.dev)
- **GitHub Actions:** tests, builds, security checks and releases

## Development

| Path | What is inside |
|---|---|
| [`android/`](android/README.md) | the app, with a description of all features and of the code |
| `src/` | web mockups: the widget in three sizes and two app screens, with sample data |
| [`CHANGELOG.md`](CHANGELOG.md) | changes in every version, in Polish; the app shows the same text before and after an update |

Tests of the app:

```sh
cd android
./gradlew testDebugUnitTest
```

To release a version, raise `versionName` and `versionCode` in `android/app/build.gradle.kts`, describe the changes in `CHANGELOG.md`, merge, and run the **Release** workflow in GitHub Actions.

The mockups came first and the app was built from them. They need [Node.js](https://github.com/nvm-sh/nvm#installing-and-updating) and open at `http://localhost:8080`:

```sh
npm i
npm run dev
```

They can also be edited in [Lovable](https://lovable.dev/projects/4d99f760-d174-4881-8dd7-f35e587999b1). Changes made there are committed to this repository, and every push to `main` goes back to Lovable, so don't rewrite the history of that branch.

## Project status

Active. Known limitations:

- The interface is only in Polish.
- Backdated entries reach Kropi only if it is version 1.14 or newer.
- The mockups in `src/` don't save anything.

## License

MIT, see [LICENSE](LICENSE).
