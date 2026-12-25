# Zmiany

Te same opisy pokazuje aplikacja przed aktualizacją i po niej.

## Następna wersja

- Opis zmian jest tylko w języku aplikacji. Wcześniej wersje opisane po polsku i po angielsku pokazywały oba opisy naraz, także w powiadomieniu.

### English

- The list of changes is only in the language of the app. Versions described in Polish and in English used to show both at once, also in the notification.

## 1.5.0

### Nowości
- Aplikacja mówi też po angielsku, razem z Grażyną. Język jest taki jak w telefonie, a w ustawieniach możesz wybrać inny. Twoje wpisy i własne trunki zostają bez zmian.
- Animowany ekran startowy: kieliszek się napełnia, a na koniec wpada do niego wisienka. Na dole jest logo NullPointer Studio (Android 12 i nowsze).
- Znak studia na końcu ustawień.
- Aplikacja raz na dobę sama sprawdza w tle, czy jest nowa wersja, i wysyła powiadomienie z listą zmian i przyciskiem „Zaktualizuj”. Przełącznik jest w sekcji „Aktualizacje”.

### Poprawki
- Po zmianie języka w ustawieniach telefonu widget od razu mówi nowym językiem, także przy zamkniętej aplikacji.
- Przy dużej czcionce teksty na głównym ekranie i w ustawieniach nie wchodzą na siebie i nie łamią się w połowie słowa.

### English

- The app now speaks English too, Grażyna included. The language follows the phone, and you can pick another one in the settings. Your entries and your own drinks stay as they were.
- Animated start screen: a glass fills up and a cherry drops in at the end. The NullPointer Studio logo is at the bottom (Android 12 and newer).
- The studio mark is at the end of the settings.
- Once a day the app checks in the background for a new version and sends a notification with the list of changes and an “Update” button. The switch is in the “Updates” section.
- After you change the language in the phone's settings, the widget speaks the new one right away, also when the app is closed.
- With a large font, texts on the main screen and in the settings no longer run into each other or break in the middle of a word.

## 1.4.0

### Ważne
- „Nie prowadź” pojawia się już od 0,2‰, czyli od polskiego limitu. Wcześniej ostrzeżenie zaczynało się dopiero od 0,5‰. Przy każdej wartości powyżej zera aplikacja odradza jazdę.
- Własny trunek z mocą wpisaną jako „4,5” zapisuje się jako 4,5%, a nie 45%. Jeśli dodałeś kiedyś trunek z przecinkiem, sprawdź jego moc w **Ustawienia → Typy trunków**.

### Nowości
- Przed aktualizacją widzisz wszystkie zmiany z każdej wersji, której jeszcze nie masz, bez ucinania.
- Aplikacja sama proponuje nową wersję po otwarciu i instaluje ją bez wychodzenia na GitHuba.
- Po aktualizacji raz pokazuje się „Co nowego”, a cała historia zmian czeka w **Ustawienia → Aktualizacje**.

### Poprawki
- Tuż po północy wybór daty wpisu otwiera się na dzisiejszym dniu, a nie na wczorajszym.
- Trunku z mocą spoza zakresu 0–100% nie da się dodać przez pomyłkę.

## 1.3.0 (2026-11-20)

### Nowości

#### 💧 Połączenie z Kropi
Każdy zalogowany trunek trafia też do Kropi jako alkohol – z ilością, godziną i nazwą jako notatką. Nie trzeba już logować dwa razy, a Kropi od razu podnosi dzienny cel wody. Wpisy wsteczne lądują na właściwym dniu (wymaga **Kropi 1.14.0** lub nowszej). Przełącznik: **Ustawienia → Wpisy → Wysyłaj do Kropi**.

#### 🔊 Dźwięk przy każdym wpisie
Każdy wpis gra teraz dźwięk motywu (brzdęk kieliszków, kapeć albo patelnia). Wyskakujące okienko pojawia się tylko przy pierwszym wpisie tygodnia i gdy status się pogarsza. Wcześniejsze, cichsze zachowanie przywrócisz w **Ustawienia → Wpisy**.

#### ⬇️ Aktualizacje z poziomu aplikacji
**Ustawienia → Aktualizacje** sprawdza nowe wydania na GitHubie (także w tle – dostaniesz jedno powiadomienie na wersję), pobiera APK, sprawdza sumę kontrolną, wersję i podpis, a potem otwiera systemowy instalator. Przy pierwszej aktualizacji Android poprosi o zgodę na instalowanie aplikacji z Drink Trackera.

## 1.2.1 (2026-11-19)

Wydanie poprawkowe widgetu.

### Zmiany
- 🧩 **Pełna zawartość w rozmiarze 2×2** – nagłówek z ikoną, liczba z okrągłym przyciskiem **„+”** (otwiera ekran logowania), status, słupki dni, poziom wkurwu i dymek z komentarzem. Dymek dopasowuje liczbę linii do wysokości widgetu, a dłuższy tekst pokazuje tylko wtedy, gdy zmieści się w całości.
- 🔄 **Widget odświeża się na bieżąco** – po dodaniu wpisu, zmianie motywu czy limitu widget od razu pokazuje aktualne dane. Wcześniej potrafił wyświetlać nieaktualne wartości (np. stary motyw), dopóki system nie zrestartował widgetu.

## 1.2.0 (2026-11-19)

### Nowości

#### 🧩 Widget w pełnym motywie Grażyny
- Tło w panterkę z różową ramką i nagłówek „RACHUNEK SUMIENIA”.
- Ikona narzędzia zależna od statusu: 🩴 kapeć → 🍳 patelnia → wałek.
- **Wkurw Grażyny** zamiast paska limitu: spokojna → łypie krzywo → szuka wałka → patelnia w dłoni → dzwoni do teściowej.
- Statusy „Na razie trzeźwy / Uważaj, łajzo / Przechlane, kurwa” i „dni chlania”.
- Trzy układy: **2×1** (ikona, liczba, zaczepka), **2×2** (+ słupki i wkurw), **4×2** (+ dymek „Grażyna mówi:” i przycisk **„+ Przyznaję się”**, który otwiera ekran logowania).
- Teksty zmieniają się co godzinę i po każdym wpisie, zależnie od pory dnia: kac rano, pokusa po 17:00, „odstaw butelkę” wieczorem.

#### 🤬 Bogatsze słownictwo
Już nie tylko „pijus”: moczymordo, ochlapusie, opoju, łajzo, gąbko, menelu, żulu, beczko bez dna, kuflu z nogami, Januszu, Mirku, Sebixie… Do tego stany upojenia, przekleństwa i memiczne zwroty – w widgecie, aplikacji i powiadomieniach.

#### 🎚️ Poziom wulgarności
**Bez hamulców** (domyślnie) albo **Ostry** – bez najcięższych słów. Ustawienia → Motyw.

### Poprawki
- Hasło pod tytułem na ekranie głównym zmienia się (wcześniej stało w miejscu).
- Widget 2×1 pokazuje zaczepkę na telefonach z wyższymi komórkami pulpitu.

## 1.1.0 (2026-11-19)

### Nowości

#### 🍳 Motyw „Grażyna” (eksperymentalny, 18+)
Memiczna, wulgarna „wkurzona żona”, która gdera, przeklina i straszy patelnią – zawsze po to, żebyś pił mniej.
- Panterkowy wygląd ze szminkowym różem.
- Własne teksty w aplikacji („Ile znowu wychlałeś”, „Lista grzechów”, „Zalany w trupa”).
- Powiadomienia z charakterem: „Hamuj, pijusie 🩴”, „Koniec chlania, słyszysz?! 🍳”.
- Dźwięki: uderzenie w patelnię i plaśnięcie kapciem.
- Widget w tym samym motywie, z komentarzem („Moczymordo, koniec!”).

Włączasz w **Ustawienia → Motyw** (z potwierdzeniem 18+), wyłączasz jednym kliknięciem.

#### ⏰ Przypomnienia w ciągu dnia (opcjonalne)
W południe, ok. 17:00 i wieczorem – ale tylko gdy jest powód, najwyżej raz na porę dnia:
alkohol jeszcze we krwi („nie siadaj za kółko”), picie poprzedniego dnia, przekroczony limit („Dzisiaj nie waż się pić!”), wykorzystane dni, weekendowy budżet w piwach, pochwała za trzeźwe dni.

### Poprawki
- Widget po powiększeniu pokazuje teraz słupki dni i dodatkową linijkę (wcześniej zawsze wyglądał jak najmniejszy).
- Ikony paska statusu są jasne i czytelne na ciemnym tle.

## 1.0.2 (2026-11-19)

Wydanie poprawkowe: dokładniejsze promile, spójne jednostki i mniej hałaśliwe powiadomienia.

### Poprawki
- 🩸 **Promile przez północ** – szacowany poziom alkoholu uwzględnia trunki sprzed północy (wcześniej o 00:00 spadał do zera).
- 🔢 **Spójne jednostki** – zmiana definicji jednostki (g etanolu) przelicza całą historię, zamiast mieszać stare i nowe wartości.
- 🧩 **Widget o północy** – widget sam przechodzi na nowy dzień i nowy tydzień.
- 🔔 **Mniej dźwięków** – dźwięk przy pierwszym wpisie tygodnia i przy zmianie statusu na gorszy; kolejne wpisy aktualizują powiadomienie po cichu.
- 🎚️ **Ustawienia** – suwaki zapisują wartość po puszczeniu, a nie przy każdym ruchu.
- Drobne: unikalne ID wpisów, domyślnie wybrany trunek na ekranie logowania, bezpieczny zapis ustawień.

## 1.0.1 (2026-07-30)

Aktualizacja natywnej aplikacji Android.

### Nowości
- 🕐 **Logowanie wstecz** – selektor „Kiedy" z wyborem daty i godziny; wpis trafia na właściwy dzień tygodnia i nie zawyża bieżącego promila (BAC).
- 📅 **Powiadomienia z planowaniem tygodnia** – po każdym wpisie podpowiadają, ile jeszcze możesz wypić, przeliczając pozostały limit na konkretne piwa („Zostało Ci maksymalnie 2 piwa, zaplanuj to dobrze"), a po przekroczeniu limitu przełączają się na ton „Stop na ten tydzień 🛑".
- 🥂 **Własny dźwięk powiadomień** – „brzdęk kieliszków" (toast/cheers) podpięty do wszystkich kanałów.

## 1.0.0 (2026-07-29)

Pierwsze wydanie natywnej aplikacji Android (Kotlin / Jetpack Compose).

### Funkcje
- 🍺 Logowanie trunków przeliczanych na jednostki standardowe (SU) + własne typy
- 📊 Tygodniowy wykres dni i statusy limitu (W normie / Uwaga / Przekroczono)
- 🩸 Szacowany poziom alkoholu we krwi (BAC) wzorem Widmarka na podstawie masy ciała i płci
- 🔔 Powiadomienia: zbliżanie do limitu, przekroczenie limitu, cotygodniowe podsumowanie
- 🧩 Skalowalny widget na ekran główny (2×1 / 2×2 / 4×2)
- ✨ Fancy smaczki: złoty shimmer, dowcipne hasła i licznik trzeźwych dni
