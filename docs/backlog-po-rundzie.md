# Backlog SafeSpot po rundzie inwestorskiej

**Stan:** propozycja na zadanie 1, 3 grudnia 2026. Zespół jej jeszcze nie zatwierdził. Wywiad z prowadzącym w roli klienta i uwagi drugiego zespołu są puste — celowo, bo tych rozmów jeszcze nie ma w materiałach.

**Produkt zostaje ten sam.** Mieszkaniec Gdańska przed spacerem czyta niedawną obserwację sąsiada albo sam ją zostawia. Aplikacja nie obiecuje, że teren jest bezpieczny. Pusta mapa nie oznacza braku zwierząt. Promień 50 m nie jest zalecanym dystansem. Potwierdzenie innego telefonu nie jest werdyktem służb.

**MVP** opisuje `SafeSpot.md`. Tego opisu ten plik nie rozszerza wstecz. Nowe historie są zakresem następnej rundy.

Cztery historie Must są pomyślane tak, żeby każda osoba z zespołu miała później własny kawałek do zbudowania i do commita. Zadanie 1 samo jest wspólnym dokumentem.

Issues są wolne. Propozycja właściciela stoi w treści issue. Osoba, która bierze historię, przypisuje się do niej.

| ID | Issue | Priorytet |
| --- | --- | --- |
| US-05 | [#1](https://github.com/ABMeritoGdansk/safespot/issues/1) | Must |
| US-06 | [#2](https://github.com/ABMeritoGdansk/safespot/issues/2) | Must |
| US-07 | [#3](https://github.com/ABMeritoGdansk/safespot/issues/3) | Must |
| US-08 | [#4](https://github.com/ABMeritoGdansk/safespot/issues/4) | Must |
| US-09 | [#5](https://github.com/ABMeritoGdansk/safespot/issues/5) | Should |
| US-10 | [#6](https://github.com/ABMeritoGdansk/safespot/issues/6) | Should |
| US-11 | [#7](https://github.com/ABMeritoGdansk/safespot/issues/7) | Should |
| US-12 | [#8](https://github.com/ABMeritoGdansk/safespot/issues/8) | Should |
| US-13 | [#9](https://github.com/ABMeritoGdansk/safespot/issues/9) | Could |
| US-14 | [#10](https://github.com/ABMeritoGdansk/safespot/issues/10) | Could |
| US-15 | [#11](https://github.com/ABMeritoGdansk/safespot/issues/11) | Must |
| US-16 | [#12](https://github.com/ABMeritoGdansk/safespot/issues/12) | Could |
| US-17 | [#13](https://github.com/ABMeritoGdansk/safespot/issues/13) | Should |

## Dlaczego akurat te cztery

Na pokazie inwestorskim zespół sam zostawił luki, które da się zamknąć produktem. Na rundzie padło wprost pytanie o rozszerzenie: co poza dzikami.

1. W produkcie jest tylko dzik. Na rundzie padło pytanie, co poza dzikami. Publiczna mapa dostaje zgubionego psa i inne świeże zagrożenia na spacerze (US-05). Osobno da się założyć prywatną grę na zaproszenie i trzymać jej punkty do 24 godzin (US-15).
2. Fałszywe zgłoszenie odróżnia od prawdziwego tylko limit pięciu zapisów na godzinę.
3. Punkt mówi, gdzie telefon stał, i milczy o tym, w którą stronę zwierzę poszło oraz jak wyglądało.

Czwarta luka z pokazu brzmiała: czy ktoś tego używa i kto za to zapłaci. Na pokazie hipotezą płatnika był zarządca osiedla. Uwaga z rundy, 3 grudnia 2026, stawia w tym miejscu grant miejski. Aplikacja nie składa wniosku i nie ma cennika. Daje tylko liczby użycia, które da się wpisać do wniosku (US-13).

## Już zrobione w MVP

| ID | Historia | Priorytet | Stan |
| --- | --- | --- | --- |
| US-01 | Jako mieszkanka przed spacerem chcę zobaczyć niedawne zgłoszenia na mapie Gdańska, aby zdecydować o wyjściu na podstawie czasu i miejsca, a nie obietnicy bezpieczeństwa. | Must | Zrobione |
| US-02 | Jako mieszkaniec, który właśnie widzi zwierzę, chcę dodać punkt w miejscu telefonu bez konta i bez komentarza, aby sąsiedzi dostali informację od razu. | Must | Zrobione |
| US-03 | Jako mieszkanka chcę, żeby zgłoszenie zniknęło po czasie workspace (dziś 120 minut), aby wczorajszy punkt nie udawał dzisiejszej obserwacji. | Must | Zrobione |
| US-04 | Jako mieszkanka chcę dostać powiadomienie, gdy nowe zgłoszenie wpada w wybrane przeze mnie koło, aby nie odświeżać mapy przed każdym wyjściem. | Must | Zrobione w kodzie. Dostarczenie na fizyczny telefon zespołu jest nadal do sprawdzenia, nie jest nową funkcją. |

### US-01 Odczyt mapy

- **Given** aplikacja jest otwarta i są aktywne zgłoszenia wybranych kategorii, **when** mieszkanka patrzy na mapę, **then** widzi punkt, obszar 50 m i po stuknięciu kategorię, miejsce oraz czas zgłoszenia.
- **Given** w okolicy nie ma aktywnego zgłoszenia, **when** mapa jest pusta, **then** interfejs nie komunikuje, że teren jest bezpieczny.
- Szczegóły: FR-01, FR-02, FR-03, FR-10 w `SafeSpot.md`.

### US-02 Zgłoszenie z miejsca telefonu

- **Given** telefon jest w granicy administracyjnej Gdańska i użytkownik wybrał kategorię, **when** zatwierdza Dodaj, **then** powstaje zgłoszenie w miejscu urządzenia, z czasem równym chwili zapisu.
- **Given** ta sama instalacja dodała już 5 zgłoszeń w ciągu 60 minut, **when** próbuje dodać szóste, **then** widzi odmowę i punkt nie powstaje.
- Szczegóły: FR-04, FR-07, FR-08.

### US-03 Koniec ważności

- **Given** zgłoszenie ma `expiresAt` w przyszłości, **when** mapa pokazuje aktywne punkty, **then** to zgłoszenie jest widoczne.
- **Given** `expiresAt` minął, **when** mapa odświeża stan, **then** punktu nie ma wśród aktywnych.
- Szczegóły: FR-05, FR-06.

### US-04 Powiadomienie w wybranym kole

- **Given** w Profilu włączona jest obserwacja koła od 200 m do 5 km, **when** inne urządzenie doda zgłoszenie wewnątrz tego koła, **then** ten telefon dostaje powiadomienie push.
- **Given** zgłoszenie leży poza kołem albo obserwacja jest wyłączona, **when** zgłoszenie powstaje, **then** push na ten telefon nie wychodzi.
- **Given** instalacja sama dodała zgłoszenie, **when** zapis się udaje, **then** ta instalacja nie dostaje pusha o własnym punkcie.
- Szczegóły: FR-11. Sprawdzenie na fizycznym telefonie zostaje testem, nie story.

## Must — po jednej historii na osobę

Właściciel w tabeli jest propozycją podziału. Zespół może zamienić osoby bez ruszania treści historii.

| ID | Właściciel | Historia w jednym zdaniu | Zamyka lukę |
| --- | --- | --- | --- |
| US-05 | Oliwia | Zgubiony pies i inne świeże zagrożenia na publicznej mapie. | „Co poza dzikami?”. |
| US-15 | wolne | Prywatna gra na zaproszenie, punkt żyje najwyżej 24 godziny. | Harcerze i dłuższe szukanie psa. |
| US-06 | Anna | Potwierdzenie na miejscu wzmacnia punkt, a „już nie ma” go osłabia. | „Czy to jeszcze tam jest?”. |
| US-07 | Paweł | Do zgłoszenia można dodać jedno zdjęcie, które żyje tyle, co punkt. | „Jak to wyglądało?”. |
| US-08 | Michał | Zgłaszający podaje kierunek, w którym zwierzę poszło. | „Punkt stoi, zwierzę nie”. |

### US-05 Zgubiony pies i inne zagrożenia na spacerze

**Priorytet:** Must. **Właściciel:** Oliwia. **Issue:** [#1](https://github.com/ABMeritoGdansk/safespot/issues/1).

Jako osoba na spacerze chcę zgłosić i zobaczyć nie tylko dzika, ale też zgubionego psa, psa bez smyczy, przeszkodę na ścieżce albo inne świeże zagrożenie, aby sąsiad wiedział, na co uważać w najbliższych dwóch godzinach.

To są publiczne obserwacje. Żyją tyle, ile workspace, dziś 120 minut. Miejsce bierze telefon. Pusta mapa nadal nie oznacza bezpiecznego terenu. Zgłoszenie do urzędu, numer telefonu właściciela psa i punkt stawiany palcem zostają poza tą historią. Dłuższe szukanie psa albo gra, którą widać tylko na zaproszenie, jest w US-15.

Typy na liście:

- Dzik. Zostaje wybrany na starcie.
- Zgubiony pies. Sąsiad widział psa, który wygląda na bez opiekuna.
- Pies bez smyczy. Pies jest zagrożeniem dla spaceru, a nie ogłoszeniem „szukam Azora”.
- Przeszkoda na ścieżce. Coś leży albo blokuje przejście teraz: drzewo, ślisko, zamknięte przejście.
- Inne zagrożenie. Własna nazwa w jednym zdaniu, na przykład „rój os przy ławce” albo „sarna na jezdni”.

**Kryteria akceptacji**

- **Given** użytkownik otwiera Dodaj w Gdańsku, **when** wybiera typ, **then** widzi pięć typów z listy powyżej. Dzik jest wybrany na starcie.
- **Given** użytkownik wybiera zgubionego psa, psa bez smyczy albo przeszkodę i zatwierdza zapis, **when** zapis się udaje, **then** na mapie jest punkt tego typu, z własnym kolorem, obszarem 50 m i czasem zgłoszenia. Znika po 120 minutach, tak jak dzik.
- **Given** użytkownik wybiera „inne zagrożenie” i zostawia puste zdanie, **when** zatwierdza, **then** zapis nie wychodzi i widać, że ten typ potrzebuje jednego zdania do 80 znaków.
- **Given** zdanie przy „innym zagrożeniu” ma od 1 do 80 znaków, **when** zapis się udaje, **then** szczegóły pokazują to zdanie jako nazwę zagrożenia.
- **Given** w Moje typy zgłoszeń zgubiony pies jest wyłączony, **when** mapa rysuje punkty, **then** te zgłoszenia zostają w bazie i nie są narysowane.
- **Given** ktoś próbuje zapisać typ spoza listy albo czas inny niż czas workspace, **when** zapis dochodzi do bazy, **then** baza go odrzuca.
- **Given** na mapie jest zgubiony pies, **when** ktoś czyta szczegóły, **then** widzi, że to niepotwierdzona obserwacja. Nie ma pola na telefon ani imię właściciela.
- **Given** formularz publiczny, **when** użytkownik chce postawić punkt palcem w innym miejscu niż telefon, **then** nie ma takiej możliwości.

**Poza tą historią:** gra na zaproszenie, czas do 24 godzin, zdjęcie, kontakt do właściciela, zgłoszenie dziury w jezdni do urzędu.

### US-06 Potwierdzenie wzmacnia punkt

**Priorytet:** Must. **Właściciel:** Anna. **Issue:** [#2](https://github.com/ABMeritoGdansk/safespot/issues/2).

Jako sąsiad, który jest przy cudzym zgłoszeniu, chcę jednym stuknięciem potwierdzić, że to nadal tam jest, aby punkt stał się wyraźniejszy i pożył trochę dłużej.

Tak działa gest znany z aplikacji drogowych w rodzaju Janosika: potwierdzenie podtrzymuje zgłoszenie, a informacja, że zdarzenia już nie ma, je gasi. Tu nie ma drogi, patrolu ani mandatu. Chodzi o dzika, psa albo przeszkodę na spacerze.

W poradniku [Jak korzystać z Yanosika](https://smartopia.pl/jak-korzystac-z-yanosika-w-telefonie-nawigacja-i-zglaszanie-zagrozen/) stoją zdania: „potwierdzenie wydłuża czas jego widoczności w systemie” oraz „odwołanie skraca czas wyświetlania alertu”. Strona pomocy producenta Yanosika tego nie opisuje. Janosik i Yanosik to dwie aplikacje. Liczby poniżej są regułą SafeSpot.

Potwierdzenie nie jest werdyktem służb. Pusta mapa nadal nie oznacza bezpiecznego terenu. Nie ma rang użytkowników.

**Kryteria akceptacji**

- **Given** aktywne publiczne zgłoszenie i telefon innej instalacji w promieniu 50 m, **when** ta osoba wybiera „Też to widzę”, **then** powstaje jedno potwierdzenie z tej instalacji.
- **Given** telefon jest dalej niż 50 m albo zgłoszenie wygasło, **when** otwiera szczegóły, **then** potwierdzenia nie da się dodać.
- **Given** instalacja, która dodała zgłoszenie, **when** otwiera własne szczegóły, **then** nie potwierdza własnego punktu i nie zgłasza, że go już nie ma.
- **Given** instalacja już raz potwierdziła ten punkt, **when** stuka ponownie, **then** licznik się nie zwiększa.
- **Given** zero potwierdzeń, **when** mapa rysuje punkt, **then** pinezka ma zwykły rozmiar i znika po 120 minutach.
- **Given** jedno, dwa albo trzy i więcej potwierdzeń, **when** mapa rysuje punkt, **then** pinezka jest kolejno większa, a na niej widać liczbę potwierdzeń. Powyżej trzech potwierdzeń rozmiar już nie rośnie.
- **Given** nowe potwierdzenie, **when** liczy się koniec widoczności, **then** punkt dostaje dodatkowe 30 minut, ale nie dalej niż 4 godziny od chwili zgłoszenia.
- **Given** potwierdzenia i sygnały „już nie ma”, **when** ktoś czyta szczegóły, **then** widzi obie liczby i zdanie, że to głosy telefonów na miejscu, a nie weryfikacja służb.
- **Given** punkt prywatnej gry, **when** ktoś go ogląda, **then** nie ma potwierdzenia ani wzmocnienia. Obowiązuje czas ustawiony w grze, do 24 godzin.

**Poza tą historią:** lajk z kanapy, ranga użytkownika, konto, punkt żyjący dłużej niż 4 godziny, alert na drodze.

**Granica zapisu:** klient nie poprawia cudzego zgłoszenia. Potwierdzenie i „już nie ma” są osobnymi zapisami. Czas końca wylicza się z chwili zgłoszenia oraz tych dwóch liczb.

### US-07 Jedno zdjęcie obok punktu

**Priorytet:** Must. **Właściciel:** Paweł.

Jako osoba czytająca zgłoszenie chcę zobaczyć jedno zdjęcie z chwili zapisu, aby odróżnić zwierzę od cienia, psa albo pomyłki.

Zdjęcie jest dobrowolne. Zgłoszenie bez zdjęcia zostaje pełnoprawne.

**Kryteria akceptacji**

- **Given** formularz Dodaj, **when** użytkownik nie dodaje zdjęcia i zatwierdza, **then** powstaje zwykłe zgłoszenie, a szczegóły nie pokazują pustej ramki jako błędu.
- **Given** użytkownik wybrał jedno zdjęcie z aparatu albo z galerii, **when** czyta formularz przed zapisem, **then** widzi, że zdjęcie zobaczy każdy, kto otworzy to zgłoszenie, przez czas jego widoczności.
- **Given** zdjęcie mieści się w limicie 1 MB i zapis się udaje, **when** inna osoba otwiera szczegóły aktywnego zgłoszenia, **then** widzi to zdjęcie.
- **Given** wysłanie zdjęcia się nie udaje, **when** użytkownik dostaje komunikat, **then** może dokończyć zgłoszenie bez zdjęcia.
- **Given** zgłoszenie wygasło, **when** ktoś otwiera aktywną mapę, **then** nie widzi ani punktu, ani jego zdjęcia.
- **Given** użytkownik próbuje dodać drugie zdjęcie albo film, **when** wybiera plik, **then** formularz przyjmuje tylko jedno zdjęcie.

**Poza tą historią:** automatyczne zamazywanie twarzy i tablic, galeria wielu zdjęć, komentarz pod zdjęciem, rozpoznawanie gatunku.

**Granica prywatności:** zdjęcie z podwórka może pokazać dom, dziecko albo numer auta. Aplikacja mówi o tym przed wysłaniem. Nie obiecuje filtrowania treści.

### US-08 Kierunek, w którym zwierzę poszło

**Priorytet:** Must. **Właściciel:** Michał.

Jako mieszkanka przed spacerem chcę wiedzieć, w którą stronę zwierzę szło w chwili zgłoszenia, aby nie iść dokładnie za nim tylko dlatego, że punkt leży przy mojej drodze.

Kierunek jest wspomnieniem zgłaszającego z tej chwili. Nie jest śladem ruchu i nie aktualizuje się samo.

**Kryteria akceptacji**

- **Given** formularz Dodaj, **when** użytkownik nic nie wybiera, **then** zapis ma wartość „nie wiem” i punkt na mapie nie ma strzałki.
- **Given** użytkownik wybiera jeden z ośmiu kierunków albo „stoi w miejscu”, **when** zapis się udaje, **then** szczegóły pokazują ten wybór słowem.
- **Given** zapisany jest konkretny kierunek, **when** mapa rysuje punkt, **then** przy punkcie widać strzałkę tego kierunku.
- **Given** zapisane jest „stoi w miejscu” albo „nie wiem”, **when** mapa rysuje punkt, **then** strzałki nie ma.
- **Given** punkt już istnieje, **when** zgłaszający albo ktoś inny chce zmienić kierunek, **then** aplikacja na to nie pozwala.
- **Given** typ to przeszkoda na ścieżce, **when** użytkownik wypełnia formularz, **then** wyboru kierunku nie ma, a zapis zostaje przy „nie wiem”.

**Poza tą historią:** śledzenie zwierzęcia, rysowanie trasy, przewidywanie gdzie będzie za dziesięć minut, obowiązkowy kierunek.

### US-15 Prywatna gra na zaproszenie

**Priorytet:** Must. **Właściciel:** wolne. Bierze osoba, która chce tę historię. **Issue:** [#11](https://github.com/ABMeritoGdansk/safespot/issues/11).

Jako prowadzący grę, na przykład drużynowy harcerzy, chcę założyć prywatne punkty widoczne tylko dla osób z zaproszeniem i ustawić im czas do 24 godzin, aby grupa mogła rozstawić zadania na jeden dzień.

Ta sama historia służy rodzinie, która szuka psa dłużej niż dwie godziny. Zakłada grę „szukamy Azora”, zaprasza ludzi kodem i stawia punkty, które widzą tylko oni. Publiczna mapa dzików, zgubionych psów i przeszkód zostaje osobno i dalej żyje 120 minut.

Nie ma konta. Zaproszenie to kod, który prowadzący pokazuje albo wysyła swoim kanałem. Telefon i imię nie wchodzą do aplikacji.

**Kryteria akceptacji**

- **Given** użytkownik zakłada grę, **when** zapis się udaje, **then** dostaje kod zaproszenia i sam widzi tę grę.
- **Given** druga osoba wpisuje ten kod na swoim telefonie, **when** kod jest aktualny, **then** widzi punkty tej gry. Osoba bez kodu tych punktów nie widzi.
- **Given** formularz punktu w grze, **when** użytkownik wybiera czas, **then** może ustawić co najwyżej 24 godziny. Próba 25 godzin albo pustego czasu nie przechodzi.
- **Given** punkt gry ustawiony na 24 godziny, **when** ten czas minie, **then** punkt znika u wszystkich, którzy mają kod.
- **Given** publiczne zgłoszenie dzika albo zgubionego psa, **when** ktoś patrzy na formularz publiczny, **then** nie ma wyboru 24 godzin. Obowiązuje 120 minut workspace i widać je bez kodu.
- **Given** punkt w grze, **when** prowadzący stawia go na mapie Gdańska, **then** może wskazać miejsce palcem. Publiczne zgłoszenie nadal powstaje tylko w miejscu telefonu.
- **Given** punkt poza granicą Gdańska, **when** ktoś próbuje go zapisać w grze, **then** zapis nie przechodzi.
- **Given** punkt gry, **when** mapa go rysuje, **then** widać podpis „gra”, krótką nazwę punktu i czas końca. Nie używa pinezki dzika.
- **Given** autor punktu gry, **when** usuwa swój punkt, **then** znika on u zaproszonych. Nie może usunąć cudzego punktu ani publicznego zgłoszenia.
- **Given** ktoś ma włączone publiczne powiadomienie o okolicy, **when** w tym kole powstaje punkt gry, **then** push o tym punkcie nie wychodzi.
- **Given** jedna gra, **when** zaproszeni dodają punkty, **then** mogą dodać ich do 30. Publiczny limit 5 zgłoszeń na godzinę zostaje przy publicznych obserwacjach.

**Poza tą historią:** konto i lista znajomych, gra poza Gdańskiem, punkt gry dłuższy niż 24 godziny, powiadomienia push do uczestników gry, telefon właściciela psa.

## Should — ten sam ekran, druga osoba może to dociągnąć

| ID | Bierze, gdy jej Must stoi | Historia |
| --- | --- | --- |
| US-09 | Michał, razem z formularzem US-08 | Krótka notatka. |
| US-10 | Oliwia, na mapie US-05 | Wiek punktu bez wchodzenia w szczegóły. |
| US-11 | Anna, tym samym gestem co US-06 | „Już tego nie ma” osłabia punkt. |
| US-12 | Paweł, obok istniejącego przełącznika powiadomień | Ciche godziny. |

### US-09 Jedno zdanie przy zgłoszeniu

**Priorytet:** Should. **Właściciel propozycji:** Michał.

Jako mieszkaniec chcę dodać jedno krótkie zdanie, na przykład „z warchlakami”, „przebiegł przez jezdnię” albo „czarny pies, czerwona obroża”, aby sąsiad dostał szczegół, którego nie niesie sam typ i kierunek.

Przy typie „inne zagrożenie” to zdanie jest obowiązkowe i powstaje już w US-05. Przy pozostałych typach zostaje dobrowolne.

**Kryteria akceptacji**

- **Given** puste pole notatki, **when** użytkownik zapisuje zgłoszenie, **then** zapis przechodzi tak jak dziś, z pustym opisem.
- **Given** tekst ma od 1 do 80 znaków, **when** zapis się udaje, **then** szczegóły pokazują to zdanie bez zmian.
- **Given** tekst jest dłuższy niż 80 znaków, **when** użytkownik zatwierdza, **then** zapis nie wychodzi i widać limit.
- **Given** zapisane zdanie, **when** ktokolwiek chce je skomentować albo poprawić, **then** nie ma odpowiedzi ani edycji. To nie jest wątek.

Pole `description` w modelu MVP jest na to gotowe. Dziś interfejs zawsze zapisuje pusty tekst.

### US-10 Wiek punktu na mapie

**Priorytet:** Should. **Właściciel propozycji:** Oliwia.

Jako mieszkanka chcę przy punkcie zobaczyć, sprzed ilu minut jest zgłoszenie, aby ocenić świeżość bez otwierania karty.

**Kryteria akceptacji**

- **Given** aktywne zgłoszenie sprzed 12 minut, **when** mapa je rysuje, **then** przy punkcie widać informację rzędu „12 min”.
- **Given** zgłoszenie wygasło, **when** mapa rysuje aktywne punkty, **then** tego punktu i jego wieku nie ma.
- **Given** kilka punktów blisko siebie, **when** napisy wieku się nakładają, **then** da się stuknąć wybrany punkt i otworzyć jego szczegóły.

### US-11 Już tego nie ma

**Priorytet:** Should. **Właściciel propozycji:** Anna. **Issue:** [#7](https://github.com/ABMeritoGdansk/safespot/issues/7).

Jako osoba przy zgłoszeniu chcę powiedzieć „już tego nie ma”, aby punkt zrobił się słabszy, a przy wyraźnej przewadze takich głosów zniknął z mapy.

Jeden telefon nie kasuje punktu, który inni właśnie potwierdzili.

**Kryteria akceptacji**

- **Given** aktywne cudze zgłoszenie publiczne i telefon w promieniu 50 m, **when** użytkownik wybiera „Już tego nie ma”, **then** powstaje jeden taki sygnał z tej instalacji.
- **Given** sygnał zapisany, **when** ta sama instalacja wybiera akcję drugi raz, **then** licznik się nie zmienia.
- **Given** jeden sygnał „już nie ma” i co najmniej jedno potwierdzenie, **when** mapa rysuje punkt, **then** punkt zostaje. Jest mniejszy niż sam wynik potwierdzeń i jego koniec jest o 30 minut wcześniej.
- **Given** co najmniej dwa sygnały „już nie ma” i jest ich więcej niż potwierdzeń, **when** mapa rysuje aktywne punkty, **then** tego punktu nie ma.
- **Given** autor zgłoszenia, **when** otwiera własny punkt, **then** nie oznacza go jako nieaktualnego.
- **Given** punkt prywatnej gry, **when** ktoś otwiera szczegóły, **then** akcji „już tego nie ma” nie ma. Autor usuwa własny punkt gry tak, jak w US-15.

### US-12 Ciche godziny powiadomień

**Priorytet:** Should. **Właściciel propozycji:** Paweł.

Jako mieszkanka z włączoną obserwacją okolicy chcę wyłączyć dźwięk powiadomień w wybranych godzinach, aby nocny spacer sąsiada nie budził telefonu.

**Kryteria akceptacji**

- **Given** obserwacja okolicy jest włączona i ciche godziny są wyłączone, **when** zgłoszenie wpada w koło, **then** push wychodzi jak w US-04.
- **Given** ciche godziny obejmują bieżącą godzinę, **when** zgłoszenie wpada w koło, **then** push na ten telefon nie wychodzi.
- **Given** ciche godziny się kończą, **when** kolejne zgłoszenie wpada w koło, **then** push znowu wychodzi.
- **Given** użytkownik ustawia początek i koniec na tę samą godzinę, **when** zapisuje ustawienie, **then** widzi, że zakres jest pusty albo dostaje prostą poprawkę. Aplikacja nie gasi powiadomień na całą dobę przez pomyłkę.

Cisza dotyczy wysyłki. Zgłoszenia na mapie zostają.

## Could — bierzemy je, gdy wywiad je podniesie

### US-13 Liczby użycia pod grant miejski

**Priorytet:** Could. **Właściciel:** wolne. **Issue:** [#9](https://github.com/ABMeritoGdansk/safespot/issues/9).

Jako osoba z zespołu, która przygotowuje wniosek o grant miejski, chcę zobaczyć liczby publicznych zgłoszeń z ostatnich 7 dni, aby wpisać je do wniosku bez danych mieszkańców.

Zarząd osiedla nie jest w tej historii płatnikiem. Może pomóc zaprosić ludzi, ale zakup przez zarządcę odpadł po uwadze z rundy. Wniosek, budżet i pismo do urzędu powstają poza aplikacją.

**Kryteria akceptacji**

- **Given** w ostatnich 7 dniach są publiczne zgłoszenia, **when** otwiera się podsumowanie, **then** widać ich liczbę, liczbę dni z co najmniej jednym zgłoszeniem oraz liczbę każdego publicznego typu: dzik, zgubiony pies, pies bez smyczy, przeszkoda na ścieżce, inne zagrożenie.
- **Given** w tym czasie są też punkty prywatnej gry, **when** czyta się liczby do wniosku, **then** punkty gry nie wchodzą do licznika publicznych zgłoszeń. Gra harcerska nie jest sygnałem dla miasta.
- **Given** podsumowanie, **when** ktoś je czyta, **then** nie ma imion, telefonów, tokenów ani identyfikatorów instalacji.
- **Given** podsumowanie, **when** szuka akcji, **then** nie może stamtąd usuwać zgłoszeń, pisać do mieszkańców ani wysłać wniosku.

Cennika i formularza grantu w aplikacji nie ma.

### US-14 Czytelniej po zmroku

**Priorytet:** Could. **Właściciel:** wolne.

Jako osoba na wieczornym spacerze chcę większych punktów i czytelnego czasu, aby odczytać mapę na zewnątrz, przy słabym świetle.

**Kryteria akceptacji**

- **Given** włączony tryb po zmroku w Ustawieniach, **when** mapa rysuje punkt, **then** punkt i napis wieku są większe niż w trybie zwykłym.
- **Given** tryb po zmroku, **when** użytkownik czyta szczegóły, **then** tekst kategorii i czasu da się odczytać bez zgadywania koloru ikony.
- **Given** wyłączony tryb, **when** mapa się rysuje, **then** zostaje dotychczasowy wygląd.

### US-16 Przygotuj wpis, wyślij go sam

**Priorytet:** Could. **Właściciel:** wolne. **Issue:** [#12](https://github.com/ABMeritoGdansk/safespot/issues/12).

Jako mieszkaniec chcę z publicznego zgłoszenia przygotować krótki wpis i sam zdecydować, czy wysłać go dalej, na przykład na Twittera, aby ostrzeżenie mogło wyjść poza aplikację bez automatycznej publikacji.

Aplikacja nie ma konta na Twitterze i nie wysyła wpisu sama. Nowe zgłoszenie nie pojawia się w sieci, dopóki człowiek nie zatwierdzi wysyłki w systemie telefonu. Gotowy tekst nie zawiera zdjęcia, współrzędnych, ulicy, numeru domu, telefonu ani imienia. Jest w nim typ, nazwa dzielnicy albo osiedla, czas zgłoszenia i zdanie, że obserwacja jest niepotwierdzona.

Adres bierze się z miejsca telefonu. Użytkownik go nie wpisuje. Najpierw sprawdzane jest osiedle, potem dzielnica. Lista dzielnic jest już w wymaganiach: 35 nazw z podziału administracyjnego Gdańska. Osiedle wygrywa, gdy jego obrys jest w aplikacji i zawiera punkt. Pierwsze takie osiedle to Morena, wewnątrz Piecek-Migowa. Dopóki tego obrysu nie ma, punkt w tym miejscu dostaje nazwę Piecki-Migowo.

Przykłady adresu: Olszynka, Piecki-Migowo, Morena, Wzgórze Mickiewicza, Chełm. To samo zdanie jest linią adresu przy publicznym zgłoszeniu. Pinezka dalej stoi w punkcie. Do wpisu idzie nazwa, nie współrzędne.

**Kryteria akceptacji**

- **Given** aktywne publiczne zgłoszenie, **when** użytkownik wybiera przygotowanie wpisu, **then** widzi tekst przed wysłaniem i może go poprawić albo zrezygnować.
- **Given** użytkownik rezygnuje, **when** zamyka przygotowanie, **then** nic nie wychodzi z telefonu.
- **Given** gotowy tekst, **when** ktoś go czyta, **then** nie ma w nim zdjęcia, współrzędnych, ulicy, numeru domu, identyfikatora instalacji, telefonu ani imienia. Jest typ, nazwa dzielnicy albo osiedla, czas i informacja, że zgłoszenie jest niepotwierdzone.
- **Given** punkt w Olszynce, na Chełmie albo na Wzgórzu Mickiewicza, **when** powstaje tekst, **then** adresem jest ta dzielnica.
- **Given** punkt w obrysie Moreny, **when** powstaje tekst, **then** adresem jest Morena. Bez tego obrysu adresem jest Piecki-Migowo.
- **Given** publiczne zgłoszenie na mapie, **when** użytkownik czyta jego adres, **then** widzi tę samą nazwę, która weszłaby do wpisu.
- **Given** punkt prywatnej gry, **when** ktoś otwiera jego szczegóły, **then** przygotowania wpisu nie ma.
- **Given** nowe publiczne zgłoszenie, **when** nikt nie wybiera wysyłki, **then** aplikacja nie publikuje go na Twitterze ani w innej sieci.

**Poza tą historią:** automatyczny eksport każdego zgłoszenia, klucz do konta Twittera w aplikacji, dołączanie zdjęcia do wpisu, ulica i numer domu, ręczne wpisanie adresu.

### US-17 Stopka: znak Gdańska, hasło dnia, potem grant

**Priorytet:** Should. **Właściciel:** wolne. **Issue:** [#13](https://github.com/ABMeritoGdansk/safespot/issues/13).

Jako mieszkanka chcę na dole ekranu widzieć znak Gdańska i krótkie hasło, aby było widać, że obserwacje dotyczą tego miasta, a aplikacja nie udaje komunikatu służb.

Hasło jest tymczasowe. Gdy zespół wpisze nazwę grantu, który naprawdę dostał, hasło schodzi, a w jego miejscu staje zdanie o dofinansowaniu. Znak Gdańska zostaje w obu stanach. Dziś grantu nie ma, więc stopka nie pisze, że miasto dofinansowało aplikację.

Hasło jest jedno na cały dzień i takie samo na każdym telefonie. Zestaw na siedem dni:

1. Niedawna obserwacja sąsiada. Nie obietnica bezpieczeństwa.
2. Pusta mapa nie znaczy, że nikogo tu nie było.
3. Dzik mógł już pójść dalej.
4. Zgłoś to, co widzisz teraz.
5. Punkt żyje krótko. Potem znika.
6. Głos z miejsca wzmacnia punkt.
7. To Gdańsk. Obserwacje są niepotwierdzone.

**Kryteria akceptacji**

- **Given** mapa albo ekran startowy, **when** użytkownik patrzy na dół, **then** nad dolnym paskiem jest wąski pasek ze znakiem Gdańska i jednym zdaniem. Pasek nie zasłania pinezek.
- **Given** nazwa grantu jest pusta, **when** jest ten sam dzień kalendarzowy, **then** oba telefony pokazują to samo hasło z listy powyżej. Następnego dnia jest kolejne hasło.
- **Given** nazwa grantu jest pusta, **when** ktoś czyta stopkę, **then** nie ma zdania o dofinansowaniu ani napisu, że to oficjalna aplikacja miasta.
- **Given** zespół wpisał nazwę grantu, który dostał, **when** ktoś otwiera mapę, **then** zamiast hasła dnia widać zdanie „Dofinansowano ze środków:” i tę nazwę. Znak Gdańska zostaje.
- **Given** nazwa grantu jest pusta po wcześniejszym wpisaniu, **when** ktoś otwiera mapę, **then** wraca hasło dnia.
- **Given** punkt prywatnej gry, **when** mapa go pokazuje, **then** stopka się nie zmienia. Gra nie dostaje własnego herbu ani własnego grantu.

**Poza tą historią:** formularz wniosku, kwota grantu, herb inny niż znak Gdańska, losowe hasło przy każdym otwarciu.

## Wymagania niefunkcjonalne nowej rundy

Obok istniejących NFR-01–NFR-08. Tu są tylko cechy jakości: wydajność, bezpieczeństwo, dostępność i integralność czasu. Progi są wymaganiem tej rundy. Nie są wynikiem pomiaru, którego jeszcze nie było.

| ID | Cecha | Wymaganie | Jak poznać, że jest spełnione |
| --- | --- | --- | --- |
| NFR-09 | Wydajność | Po kompletnej odpowiedzi bazy klient w ciągu 2 sekund rysuje publiczne punkty albo pokazuje błąd. Dotyczy mapy z nowymi kategoriami, wiekiem punktu i rozmiarem pinezki. | Na telefonie testowym zespołu mierzymy od chwili kompletnej odpowiedzi do pinezek albo do komunikatu błędu. Wynik mieści się w 2 sekundach. Czas samej sieci do tego progu nie wchodzi. |
| NFR-10 | Bezpieczeństwo | Punkt gry nie wraca w odczycie bez kodu zaproszenia. Tekst przygotowany do wysyłki na zewnątrz nie zawiera współrzędnych ani identyfikatora instalacji. | Odczyt punktów gry bez kodu jest pusty. W gotowym tekście US-16 nie ma pary współrzędnych ani identyfikatora instalacji. |
| NFR-11 | Dostępność | Utrata sieci nie zostawia samego wskaźnika ładowania. Pad wysyłki zdjęcia nie blokuje zapisu zgłoszenia. | W ciągu 5 sekund od błędu sieci widać komunikat albo ostatnią mapę z informacją, że dane mogą być nieświeże. Przy błędzie magazynu zdjęć zgłoszenie zapisuje się bez pliku i użytkownik dostaje komunikat. |
| NFR-12 | Integralność | Koniec życia publicznego punktu liczy serwer z czasu zgłoszenia oraz z liczby potwierdzeń i odwołań. Klient nie przysyła własnej daty końca. Sufit to 4 godziny od czasu zgłoszenia. | Zapis, w którym klient ustawia datę końca poza tym wzorem, jest odrzucony. Po trzech potwierdzeniach wyliczony koniec nie przekracza 4 godzin od czasu zgłoszenia. |

## Świadomie poza tą rundą

| Temat | Dlaczego nie teraz |
| --- | --- |
| Obietnica „tu jest bezpiecznie” albo alert służb | Zespół na pokazie powiedział, że aplikacja tego nie robi. Nowe historie tego zdania nie odwołują. |
| Stawianie publicznego punktu palcem w dowolnym miejscu mapy | Publiczna obserwacja powstaje tam, gdzie jest telefon. Palec na mapie jest tylko w prywatnej grze, US-15. |
| Konta, profile i znajomi | Zaproszenie do gry jest kodem. Lajk z US-06 działa na instalacji i tylko w promieniu 50 m. |
| Lajk z dowolnego miejsca | Głos bez obecności przy punkcie wyglądałby jak potwierdzenie. Zostaje lajk na miejscu. |
| Automatyczny eksport na Twittera | Fałszywe zgłoszenie wyszłoby samo, a zdjęcie albo punkt gry mogłyby wyjść razem z nim. Zostaje US-16: człowiek ogląda tekst i sam go wysyła. |
| Zgłoszenie usterki do urzędu i numer telefonu właściciela psa | Przeszkoda na ścieżce ostrzega spacerowicza przez 120 minut. Nie otwiera sprawy w urzędzie. Kontakt do właściciela zostaje w rozmowie ludzi, poza aplikacją. |
| Publiczna obserwacja dłuższa niż czas workspace | 24 godziny dotyczą tylko punktu w grze na zaproszenie. Dzik i zgubiony pies na wspólnej mapie dalej żyją 120 minut. |
| Panel, w którym jeden telefon kasuje cudzy punkt | Samo „już nie ma” nie ściera punktu, który ma więcej potwierdzeń. Punkt schodzi z mapy, gdy takich głosów jest co najmniej dwa i więcej niż potwierdzeń. |
| Ranga użytkownika jak w aplikacji drogowej | Głosy są równe. Nie ma punktów zaufania ani nicku przy zgłoszeniu. |
| Rozpoznawanie gatunku z modelu | Zdjęcie ogląda człowiek. Modelu, który mówi „to na pewno dzik”, nie dokładamy. |
| Śledzenie zwierzęcia i propozycja trasy | Kierunek jest jednorazowym wyborem przy zapisie. |
| iOS | Osobny etap, już odłożony przy wydaniu Androida. |
| Cena, umowa i kwota grantu | Rozmowa o wniosku. W aplikacji są liczby z US-13. Stopka z US-17 podaje nazwę grantu dopiero wtedy, gdy zespół ją wpisze. |

## Pytania, na które pokaz nie miał mocnej odpowiedzi

Źródło: `docs/scenariusz-inwestor.md`, slajdy 5 i 7–10 oraz sekcja „Pytania po pokazie”. To nie jest zapis prawdziwej rundy z zajęć. Pytania, które padły na żywo i których w scenariuszu nie ma, zespół dopisuje w pustej tabeli niżej.

| Pytanie | Decyzja | Skutek w backlogu |
| --- | --- | --- |
| Czy aplikacja zapewnia bezpieczeństwo? | Świadomie zostawiamy obecną obietnicę. | US-01. Żadna nowa historia nie dodaje statusu „bezpieczne”. US-06 mówi wprost, że licznik nie jest weryfikacją. |
| Czy działa na fizycznym telefonie? | Sprawdzamy fakt. To test, nie funkcja. | US-04 zostaje. Brak nowego story. |
| Czy film dowodzi jakości końcowego APK? | Sprawdzamy fakt na buildzie, który idzie na telefon. | Poza backlogiem funkcji. |
| Czy są klienci albo przychody? | Hipoteza z pokazu wskazywała zarządcę osiedla. Uwaga z rundy ją zastępuje: finansowanie z grantu miejskiego. Produkt nie dostaje cennika ani formularza wniosku. | US-13 jako Could. Liczy publiczne użycie pod wniosek. |
| Dlaczego nie podajemy kwoty inwestycji? | Świadomie nie robimy z tego funkcji. | Brak story. |
| Co z fałszywymi zgłoszeniami? | Zmieniamy produkt w wąskim zakresie. | US-06, US-07, US-11. Limit 5 na godzinę zostaje. |
| Czy mieszkańcy wracają i czy informacja jest świeża? | Sprawdzamy fakt użycia. W produkcie widać wiek punktu. | US-10. |

### Pytania z prawdziwej rundy, których nie ma w scenariuszu

Ania, 3 grudnia 2026: na rundzie padło pytanie o rozszerzenie, co poza dzikami. Pytanie nie nazwało gatunków. Tego samego dnia zespół dostał uwagę, że finansowanie raczej dałby grant miejski, a nie zarząd osiedla.

| Pytanie albo uwaga | Decyzja | Nowa historia albo powód pominięcia |
| --- | --- | --- |
| Co poza dzikami? | Zmieniamy produkt w dwóch warstwach. Publicznie: zgubiony pies, pies bez smyczy, przeszkoda na ścieżce i inne zagrożenie, nadal 120 minut i miejsce telefonu. Prywatnie: gra na zaproszenie, czas punktu do 24 godzin. | US-05 i US-15. Lis i sarna odpadają jako osobne typy. Sarna albo lis mieści się w „innym zagrożeniu” z jednym zdaniem. Zgłoszenie do urzędu i telefon właściciela zostają poza aplikacją. |
| Finansowanie raczej z grantu miejskiego, nie od zarządu osiedla. | Zmieniamy hipotezę płatnika. Zakup przez zarządcę osiedla odpada. Grantu nie składamy w aplikacji. | US-13 liczy użycie pod wniosek. US-17 daje stopkę: znak Gdańska i hasło dnia, a zdanie o dofinansowaniu dopiero po wpisaniu nazwy grantu, który zespół dostał. |

### Propozycje zespołu

Ania, 3 grudnia 2026, w pracy nad backlogiem: lajki albo automatyczny eksport na Twittera.

| Propozycja | Decyzja | Skutek |
| --- | --- | --- |
| Lajki | Bierzemy jako potwierdzenie na miejscu. Punkt rośnie i dostaje do 30 minut, najwyżej do 4 godzin od zgłoszenia. | US-06, issue #2. |
| Działanie jak Janosik, tylko nie na drodze | Potwierdzenie wzmacnia punkt. „Już tego nie ma” go osłabia i przy przewadze takich głosów zabiera go z mapy. Bez patrolu, rangi i alertu prędkości. | US-06 i US-11. |
| Automatyczny eksport na Twittera | Świadomie pomijamy wysyłkę bez człowieka. Zostaje przygotowanie tekstu, które użytkownik sam zatwierdza. | US-16, issue #12. Bez zdjęcia, bez współrzędnych, bez punktów gry i bez klucza do konta Twittera w aplikacji. |
| Adres przy zgłoszeniu i we wpisie | Bierzemy jako nazwę dzielnicy albo osiedla. Ulicy i numeru nie ma. | US-16. Przykłady: Olszynka, Piecki-Migowo, Morena, Wzgórze Mickiewicza, Chełm. Morena jest osiedlem w Pieckach-Migowie. |
| Stopka z logo miasta i informacją o grancie | Bierzemy. Znak Gdańska jest od razu. Zdanie o grancie wchodzi po wpisaniu nazwy, którą zespół naprawdę dostał. Do tego czasu jest hasło dnia. | US-17, issue #13. |

## Wywiad z prowadzącym w roli klienta

Źródło: notatki z rundy przekazane 3 grudnia 2026. To nie jest pusty wywiad.

| Co powiedział | Potrzeba użytkownika | Trafia do historii | Albo świadomie pomijamy, bo |
| --- | --- | --- | --- |
| Co poza dzikami? | Publiczna mapa ma pomagać na zwykłym spacerze, nie tylko przy jednym gatunku. | US-05 i US-15. | Lis i sarna zeszły z propozycji. |
| Finansowanie raczej z grantu miejskiego, nie od zarządu osiedla. | Zespół potrzebuje hipotezy finansowania zgodnej z uwagą prowadzącego. | US-13 i US-17. | Wniosek, kwota i panel urzędu są poza aplikacją. |
| Działanie jak Janosik, tylko nie na drodze. | Mieszkaniec chce wiedzieć, czy zgłoszenie nadal jest aktualne. | US-06 i US-11. | Nie ma patrolu, rankingu ani alertu prędkości. |
| Adres przy zgłoszeniu i we wpisie ma być nazwą dzielnicy albo osiedla. | Człowiek ma dostać czytelny opis miejsca, bez dokładnego adresu. | US-16. | Ulica i numer nie wchodzą. |

Po wywiadzie priorytet Must wolno ruszyć tylko wtedy, gdy prowadzący nazwie potrzebę ważniejszą niż US-05–US-08. Wtedy jedna historia Must schodzi do Should, a nowa wchodzi na jej miejsce. Czwórka osób nadal ma po jednym Must.

## Uwagi drugiego zespołu

Źródło: pisemny raport o SafeSpot oddany 4 grudnia 2026.

| Uwaga | Której historii dotyczy | Co z nią zrobiliśmy |
| --- | --- | --- |
| Zapis obserwacji powiadomienia nie powinien dać obcemu telefonowi włączyć cudzego watcha. | MVP, obserwacja push. Poza backlogiem historii rundy. | Issue `#17`, poprawka w kodzie na `main`: sekret urządzenia przy zapisie obserwacji. Reguł nie wysłano do Firebase. |
| Użytkownik ma dostać informację, jakie dane zapisuje aplikacja, i możliwość usunięcia obserwacji po wyłączeniu powiadomień. | MVP, ekran startowy i profil. Poza backlogiem historii rundy. | Issue `#21`, poprawka w kodzie na `main`: informacja o danych i usunięcie dokumentu obserwacji po wyłączeniu powiadomień. Reguł nie wysłano do Firebase. |
| Wydanie release ma być zminifikowane, zależności funkcji zablokowane lockiem, a mapa ma pokazywać widoczną atrybucję OpenStreetMap. | MVP, jakość techniczna wydania. Poza backlogiem historii rundy. | Issues `#20` i `#24`, poprawki w kodzie na `main`: minifikacja release, `package-lock.json` i podpis OpenStreetMap. |

## Podział, żeby każdy miał co dodać

| Osoba | Must, własny commit później | Should w tym samym miejscu ekranu |
| --- | --- | --- |
| Oliwia, 83302 | [#1](https://github.com/ABMeritoGdansk/safespot/issues/1) zgubiony pies i inne zagrożenia | [#6](https://github.com/ABMeritoGdansk/safespot/issues/6) wiek przy punkcie |
| Anna, 85508 | [#2](https://github.com/ABMeritoGdansk/safespot/issues/2) potwierdzenie wzmacnia punkt | [#7](https://github.com/ABMeritoGdansk/safespot/issues/7) „Już tego nie ma” |
| Paweł, 84469 | [#3](https://github.com/ABMeritoGdansk/safespot/issues/3) jedno zdjęcie | [#8](https://github.com/ABMeritoGdansk/safespot/issues/8) ciche godziny |
| Michał, 86435 | [#4](https://github.com/ABMeritoGdansk/safespot/issues/4) kierunek i strzałka | [#5](https://github.com/ABMeritoGdansk/safespot/issues/5) notatka do 80 znaków |

US-15 nie ma właściciela. To piąta historia Must: prywatna gra na zaproszenie, do 24 godzin. US-17 jest Should: stopka ze znakiem Gdańska i hasłem dnia. US-13, US-14 i US-16 wchodzą, gdy wywiad albo wolna godzina na zajęciach dadzą im pierwszeństwo przed Should.
