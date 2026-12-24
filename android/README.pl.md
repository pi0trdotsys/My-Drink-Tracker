# Drink Tracker: aplikacja na Androida

[🇬🇧 English](README.md) · 🇵🇱 Polski

W tym folderze jest aplikacja. Do czego służy, jak ją zainstalować i z czym się łączy, opisuje [główne README](../README.pl.md). Poniżej są wszystkie funkcje i mapa kodu.

## Wpisywanie

- **Gotowe trunki:** piwo (500 ml, 5%), lampka wina (150 ml, 12%), kieliszek wódki (50 ml, 40%), whisky (50 ml, 43%), gin z tonikiem (250 ml, 9%), drink (200 ml, 14%), prosecco (120 ml, 11%).
- **Własne trunki:** nazwa, emoji, objętość i moc, dodawane w Ustawieniach.
- **Każdy wpis można dopasować:** objętość od 25 do 750 ml, moc od 1 do 60% i własna nazwa.
- **Wpis wstecz:** pole `Kiedy` otwiera wybór daty i godziny. Wpis trafia na właściwy dzień i nie zawyża bieżącego poziomu alkoholu.
- **Historia:** ostatnie 20 wpisów, każdy z przyciskiem usuwania.
- **Dźwięk przy każdym wpisie:** domyślnie włączony. Po wyłączeniu w Ustawieniach słychać go tylko przy pierwszym wpisie tygodnia i gdy status się pogarsza.

## Powiadomienia

| Powiadomienie | Kiedy |
|---|---|
| Plan tygodnia, na przykład `Zostało Ci maksymalnie 2 piwa` | po każdym wpisie |
| `Blisko limitu` i `Stop na ten tydzień` | po wpisie, który pogarsza status; wyskakuje nad innymi aplikacjami |
| Podsumowanie tygodnia | w niedzielę około 20:00 |
| Przypomnienie w ciągu dnia | w południe, około 17:00 i wieczorem, najwyżej raz o każdej z tych pór |
| Nowa wersja aplikacji | raz na wersję, bez dźwięku |

Przypomnienia są domyślnie wyłączone. Pojawiają się tylko, gdy jest powód: alkohol jeszcze we krwi („nie siadaj za kierownicę”), picie poprzedniego dnia, przekroczony limit, wykorzystane dni, to, co zostało na weekend, albo kilka trzeźwych dni z rzędu.

Wszystkie powiadomienia poza informacją o nowej wersji mają własny dźwięk brzdęku kieliszków. Wygenerował go program, to nie jest nagranie (`res/raw/clink_cheers.wav`).

## Widget

- **2×1:** liczba, dni, status i krótka linijka, jeśli się zmieści.
- **2×2:** dodatkowo słupki dni, pasek limitu, komentarz i okrągły przycisk **+**.
- **4×2:** to samo w dwóch kolumnach, z większym przyciskiem.

Dotknięcie widgetu otwiera aplikację, a przycisku ekran dodawania wpisu. Komentarz zmienia się co godzinę i po każdym wpisie. Tuż po północy widget przechodzi na nowy dzień.

## Kropi

Każdy wpisany trunek trafia też do [Kropi](https://github.com/pi0trdotsys/Hydration-Buddy) jako alkohol, z objętością, czasem i nazwą, a Kropi podnosi cel wody na ten dzień. Wpisy wsteczne wymagają Kropi 1.14 lub nowszej. Przełącznik jest w **Ustawienia → Wpisy**.

## Motyw Grażyna (18+)

Eksperymentalny żart: wkurzona żona, która przeklina, gdera i straszy patelnią, zawsze po to, żeby pić mniej. Włącza się go w **Ustawienia → Motyw** po potwierdzeniu, a wyłącza jednym dotknięciem. Razem z nim włączają się przypomnienia w ciągu dnia.

- Panterka ze szminkowym różem w aplikacji i na widgecie.
- Własne teksty w aplikacji, powiadomieniach i na widgecie, z 25 ksywkami, inne rano, po 16:00 i wieczorem.
- Dźwięki patelni i kapcia.
- Na widgecie: narzędzie (kapeć, patelnia albo wałek), pasek pokazujący, jak bardzo jest wkurzona, zamiast paska limitu, dymek i przycisk `+ Przyznaję się`.
- Dwa poziomy: `Bez hamulców` (domyślny) i `Ostry` (bez najcięższych słów).

## Drobiazgi

- Po głównej liczbie przesuwa się złoty połysk.
- Krótkie hasła pod tytułem zmieniają się razem ze statusem.
- Licznik trzeźwych dni ma odznaki po 1, 3, 7, 14 i 30 dniach: 🌱 ⭐ 🔥 🥇 🏆.

## Kod

Kod jest w `app/src/main`:

| Ścieżka | Co jest w środku |
|---|---|
| `kotlin/…/data/` | obliczenia i dane: trunki i jednostki, alkohol we krwi, tydzień, zapis, Kropi, teksty obu motywów |
| `kotlin/…/ui/` | ekrany, komponenty i motywy w Jetpack Compose |
| `kotlin/…/notifications/` | kanały powiadomień, decyzja o dźwięku, podsumowanie tygodnia i przypomnienia |
| `kotlin/…/widget/` | widget w Glance i jego odświeżanie o północy |
| `kotlin/…/update/`, `java/…/update/` | aktualizacje z wnętrza aplikacji |

Budowanie i testy: [główne README](../README.pl.md#budowanie-ze-źródeł).
