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

## Dlaczego akurat te cztery

Na pokazie inwestorskim zespół sam zostawił luki, które da się zamknąć produktem. Na rundzie padło wprost pytanie o rozszerzenie: co poza dzikami.

1. W produkcie jest tylko dzik, choć ekran już zapowiada kolejne typy. To pytanie zamyka US-05.
2. Fałszywe zgłoszenie odróżnia od prawdziwego tylko limit pięciu zapisów na godzinę.
3. Punkt mówi, gdzie telefon stał, i milczy o tym, w którą stronę zwierzę poszło oraz jak wyglądało.

Czwarta luka z pokazu — czy ktoś tego używa i czy zarządca zapłaci — zostaje pytaniem do sprawdzenia, nie płatnym panelem.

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
| US-05 | Oliwia | Więcej niż jeden typ obserwacji na tym samym formularzu. | „Tylko dzik”. |
| US-06 | Anna | Sąsiad na miejscu może raz potwierdzić cudzy punkt. | „Czy to nie jest zmyślone?”. |
| US-07 | Paweł | Do zgłoszenia można dodać jedno zdjęcie, które żyje tyle, co punkt. | „Jak to wyglądało?”. |
| US-08 | Michał | Zgłaszający podaje kierunek, w którym zwierzę poszło. | „Punkt stoi, zwierzę nie”. |

### US-05 Kolejne typy tej samej obserwacji

**Priorytet:** Must. **Właściciel:** Oliwia.

Jako osoba wychodząca na spacer chcę zgłosić i zobaczyć także inne świeże spotkanie ze zwierzęciem, nie tylko dzika, aby jeden rzut oka mówił, co sąsiad widział.

Nazwy do potwierdzenia na wywiadzie z prowadzącym: **lis** i **sarna**. Obie są tym samym rodzajem zdarzenia co dzik: zwierzę widziane teraz, w miejscu telefonu, informacja szybko się starzeje. Uszkodzony chodnik, latarnia i dziura w jezdni mają inny czas życia i innego odbiorcę. Zostają poza tą rundą.

**Kryteria akceptacji**

- **Given** użytkownik otwiera Dodaj w Gdańsku, **when** wybiera typ, **then** widzi dzika, lisa i sarnę. Dzik zostaje tym, który jest wybrany na starcie.
- **Given** użytkownik wybrał lisa albo sarnę i zatwierdza zapis, **when** zapis się udaje, **then** na mapie jest punkt tego typu, w kolorze własnym dla typu, z obszarem 50 m i czasem zgłoszenia.
- **Given** w Moje typy zgłoszeń lis jest wyłączony, **when** mapa rysuje punkty, **then** zgłoszenia lisa pozostają w bazie i nie są narysowane.
- **Given** ktoś próbuje zapisać typ spoza listy, **when** zapis dochodzi do bazy, **then** baza go odrzuca.
- **Given** nowe typy są włączone, **when** użytkownik czyta ekran startowy albo szczegóły, **then** nadal widzi, że obserwacja jest niepotwierdzona i że pusta mapa nie oznacza bezpiecznego terenu.

**Poza tą historią:** inne miasta, inne czasy wygaśnięcia per typ, ikona z aparatu, rozpoznawanie gatunku.

### US-06 Też to widzę

**Priorytet:** Must. **Właściciel:** Anna.

Jako sąsiad, który jest przy cudzym zgłoszeniu, chcę jednym stuknięciem powiedzieć „też to widzę”, aby kolejna osoba widziała, że punkt ma więcej niż jedno źródło.

Potwierdzenie jest licznikiem telefonów. Nie zmienia zgłoszenia w informację służb i nie przedłuża jego życia.

**Kryteria akceptacji**

- **Given** aktywne zgłoszenie i telefon innej instalacji stoi w promieniu 50 m od punktu, **when** ta osoba otwiera szczegóły, **then** widzi akcję „Też to widzę”.
- **Given** telefon stoi dalej niż 50 m albo zgłoszenie wygasło, **when** otwiera szczegóły, **then** akcji nie ma.
- **Given** instalacja, która dodała zgłoszenie, **when** otwiera własne szczegóły, **then** nie może potwierdzić własnego punktu.
- **Given** instalacja już raz potwierdziła ten punkt, **when** stuka ponownie, **then** licznik się nie zwiększa i widać, że jej głos już jest zapisany.
- **Given** trzy inne instalacje potwierdziły punkt, **when** ktoś otwiera szczegóły, **then** widzi liczbę 3 i zdanie, że są to potwierdzenia innych telefonów, a nie weryfikacja służb.
- **Given** potwierdzenie zostało zapisane, **when** ktoś próbuje je wycofać albo zmienić treść zgłoszenia, **then** aplikacja na to nie pozwala.

**Poza tą historią:** automatyczne ukrywanie punktu poniżej progu, ranga użytkownika, konto, przedłużanie `expiresAt` po potwierdzeniu.

**Granica obecnego MVP:** klient nie edytuje dokumentu zgłoszenia. Potwierdzenie jest osobnym zapisem, nie poprawką cudzego punktu.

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

**Poza tą historią:** śledzenie zwierzęcia, rysowanie trasy, przewidywanie gdzie będzie za dziesięć minut, obowiązkowy kierunek.

## Should — ten sam ekran, druga osoba może to dociągnąć

| ID | Bierze, gdy jej Must stoi | Historia |
| --- | --- | --- |
| US-09 | Michał, razem z formularzem US-08 | Krótka notatka. |
| US-10 | Oliwia, na mapie US-05 | Wiek punktu bez wchodzenia w szczegóły. |
| US-11 | Anna, tym samym gestem co US-06 | Sygnał „to nie wygląda na prawdziwe”. |
| US-12 | Paweł, obok istniejącego przełącznika powiadomień | Ciche godziny. |

### US-09 Jedno zdanie przy zgłoszeniu

**Priorytet:** Should. **Właściciel propozycji:** Michał.

Jako mieszkaniec chcę dodać jedno krótkie zdanie, na przykład „z warchlakami” albo „przebiegł przez jezdnię”, aby sąsiad dostał szczegół, którego nie niesie sam typ i kierunek.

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

### US-11 To nie wygląda na prawdziwe

**Priorytet:** Should. **Właściciel propozycji:** Anna.

Jako osoba przy zgłoszeniu chcę oznaczyć, że punkt nie wygląda na prawdziwą obserwację, aby inni zobaczyli spór, a pojedynczy telefon nie mógł punktu skasować.

**Kryteria akceptacji**

- **Given** aktywne cudze zgłoszenie i telefon w promieniu 50 m, **when** użytkownik wybiera tę akcję, **then** powstaje jeden sygnał z tej instalacji.
- **Given** sygnał zapisany, **when** ta sama instalacja wybiera akcję drugi raz, **then** licznik się nie zmienia.
- **Given** dowolna liczba sygnałów, **when** ktoś ogląda mapę i szczegóły, **then** punkt zostaje widoczny. Liczba sygnałów jest w szczegółach, obok zdania, że nie usuwa to zgłoszenia.
- **Given** autor zgłoszenia, **when** otwiera własny punkt, **then** nie oznacza go jako fałszywego.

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

### US-13 Czy pilotaż w ogóle żyje

**Priorytet:** Could. **Właściciel:** wolne.

Jako zarządczyni osiedla chcę zobaczyć, ile zgłoszeń powstało w ostatnich 7 dniach i w ilu dniach ktoś w ogóle coś dodał, aby ocenić, czy warto namawiać mieszkańców dalej.

**Kryteria akceptacji**

- **Given** baza ma zgłoszenia z ostatnich 7 dni, **when** otwiera podsumowanie, **then** widzi liczbę zgłoszeń i liczbę dni z co najmniej jednym zgłoszeniem.
- **Given** podsumowanie, **when** je czyta, **then** nie ma imion, telefonów, tokenów ani identyfikatorów instalacji.
- **Given** podsumowanie, **when** szuka akcji, **then** nie może stamtąd usuwać zgłoszeń ani pisać do mieszkańców.

To nie jest panel urzędu i nie jest cennikiem. Ceny i umowy zostają poza aplikacją.

### US-14 Czytelniej po zmroku

**Priorytet:** Could. **Właściciel:** wolne.

Jako osoba na wieczornym spacerze chcę większych punktów i czytelnego czasu, aby odczytać mapę na zewnątrz, przy słabym świetle.

**Kryteria akceptacji**

- **Given** włączony tryb po zmroku w Ustawieniach, **when** mapa rysuje punkt, **then** punkt i napis wieku są większe niż w trybie zwykłym.
- **Given** tryb po zmroku, **when** użytkownik czyta szczegóły, **then** tekst kategorii i czasu da się odczytać bez zgadywania koloru ikony.
- **Given** wyłączony tryb, **when** mapa się rysuje, **then** zostaje dotychczasowy wygląd.

## Wymagania niefunkcjonalne nowej rundy

Obok istniejących NFR-01–NFR-08.

| ID | Wymaganie | Jak poznać, że jest spełnione |
| --- | --- | --- |
| NFR-09 | Nadal nie ma konta. Nowe dane nie zawierają imienia, e-maila ani telefonu. | Zapis kategorii, kierunku, notatki, potwierdzenia, sygnału i zdjęcia przechodzi bez tych pól. Reguły odrzucają dokument, który je zawiera. |
| NFR-10 | Klient nie edytuje i nie usuwa cudzego zgłoszenia. Nowe akcje dokładają własne zapisy. | Próba zmiany kierunku, notatki, zdjęcia albo licznika na dokumencie zgłoszenia kończy się odmową bazy. |
| NFR-11 | Zdjęcie jest dodatkiem. Pad magazynu zdjęć nie blokuje samej obserwacji. | Przy błędzie wysyłki pliku użytkownik kończy zgłoszenie bez zdjęcia i dostaje komunikat. Na mapie zostaje punkt. |
| NFR-12 | Odświeżenie mapy kończy się wynikiem. | Po utracie sieci użytkownik widzi komunikat albo ostatnią znaną mapę z informacją, że może być nieświeża. Wskaźnik ładowania nie zostaje jedynym stanem ekranu. |
| NFR-13 | Typu i czasu nie niesie sam kolor. | Przy lisie, sarnie i dziku jest podpis słowny. Wiek punktu albo czas w szczegółach da się przeczytać w trybie po zmroku, jeśli US-14 wejdzie. |

## Świadomie poza tą rundą

| Temat | Dlaczego nie teraz |
| --- | --- |
| Obietnica „tu jest bezpiecznie” albo alert służb | Zespół na pokazie powiedział, że aplikacja tego nie robi. Nowe historie tego zdania nie odwołują. |
| Stawianie punktu palcem w dowolnym miejscu mapy | Łatwiej wtedy zgłosić zwierzę, którego się nie widzi. Osoba, która odeszła od miejsca, zostaje przy dzisiejszej zasadzie: punkt powstaje tam, gdzie jest telefon. |
| Konta, profile, lajki, znajomi | Potwierdzenie i sygnał działają na instalacji, bez rejestracji. |
| Uszkodzona infrastruktura i zgłoszenia do urzędu | Inny czas życia informacji i inny odbiorca niż spacerowicz. Osobny produkt. |
| Panel moderacji, który kasuje punkty | Jeden telefon nie może zetrzeć cudzej obserwacji. US-11 tylko liczy sygnały. |
| Rozpoznawanie gatunku z modelu | Zdjęcie ogląda człowiek. Modelu, który mówi „to na pewno dzik”, nie dokładamy. |
| Śledzenie zwierzęcia i propozycja trasy | Kierunek jest jednorazowym wyborem przy zapisie. |
| iOS | Osobny etap, już odłożony przy wydaniu Androida. |
| Cena, umowa i kwota inwestycji | Rozmowa o pilotażu. W aplikacji jest co najwyżej licznik z US-13. |

## Pytania, na które pokaz nie miał mocnej odpowiedzi

Źródło: `docs/scenariusz-inwestor.md`, slajdy 5 i 7–10 oraz sekcja „Pytania po pokazie”. To nie jest zapis prawdziwej rundy z zajęć. Pytania, które padły na żywo i których w scenariuszu nie ma, zespół dopisuje w pustej tabeli niżej.

| Pytanie | Decyzja | Skutek w backlogu |
| --- | --- | --- |
| Czy aplikacja zapewnia bezpieczeństwo? | Świadomie zostawiamy obecną obietnicę. | US-01. Żadna nowa historia nie dodaje statusu „bezpieczne”. US-06 mówi wprost, że licznik nie jest weryfikacją. |
| Czy działa na fizycznym telefonie? | Sprawdzamy fakt. To test, nie funkcja. | US-04 zostaje. Brak nowego story. |
| Czy film dowodzi jakości końcowego APK? | Sprawdzamy fakt na buildzie, który idzie na telefon. | Poza backlogiem funkcji. |
| Czy są klienci albo przychody? | Sprawdzamy w rozmowie z zarządcą. Produkt nie dostaje cennika. | US-13 jako Could. |
| Dlaczego nie podajemy kwoty inwestycji? | Świadomie nie robimy z tego funkcji. | Brak story. |
| Co z fałszywymi zgłoszeniami? | Zmieniamy produkt w wąskim zakresie. | US-06, US-07, US-11. Limit 5 na godzinę zostaje. |
| Czy mieszkańcy wracają i czy informacja jest świeża? | Sprawdzamy fakt użycia. W produkcie widać wiek punktu. | US-10. |

### Pytania z prawdziwej rundy, których nie ma w scenariuszu

Ania, 3 grudnia 2026: na rundzie padło pytanie o rozszerzenie, co poza dzikami. Pytanie nie nazwało gatunków.

| Pytanie, które padło | Decyzja | Nowa historia albo powód pominięcia |
| --- | --- | --- |
| Co poza dzikami? | Zmieniamy produkt. Zostaje ten sam rodzaj zdarzenia: świeże spotkanie ze zwierzęciem na spacerze w Gdańsku, miejsce telefonu i czas życia 120 minut. | US-05. Lis i sarna są propozycją nazw do potwierdzenia na wywiadzie. Usterki miasta zostają poza tą rundą, bo żyją dłużej niż zwierzę na spacerze i mają innego odbiorcę. |

## Wywiad z prowadzącym w roli klienta

15 minut. Jeszcze się nie odbył. Wierszy nie wolno wypełniać z domysłu.

| Co powiedział | Potrzeba użytkownika | Trafia do historii | Albo świadomie pomijamy, bo |
| --- | --- | --- | --- |
| | | | |

Po wywiadzie priorytet Must wolno ruszyć tylko wtedy, gdy prowadzący nazwie potrzebę ważniejszą niż US-05–US-08. Wtedy jedna historia Must schodzi do Should, a nowa wchodzi na jej miejsce. Czwórka osób nadal ma po jednym Must.

## Uwagi drugiego zespołu

Wymiana na zajęciach. Pusto, dopóki drugi zespół nie odda co najmniej trzech uwag na piśmie.

| Uwaga | Której historii dotyczy | Co z nią zrobiliśmy |
| --- | --- | --- |
| | | |
| | | |
| | | |

## Podział, żeby każdy miał co dodać

| Osoba | Must, własny commit później | Should w tym samym miejscu ekranu |
| --- | --- | --- |
| Oliwia, 83302 | [#1](https://github.com/ABMeritoGdansk/safespot/issues/1) typy lisa i sarny | [#6](https://github.com/ABMeritoGdansk/safespot/issues/6) wiek przy punkcie |
| Anna, 85508 | [#2](https://github.com/ABMeritoGdansk/safespot/issues/2) „Też to widzę” | [#7](https://github.com/ABMeritoGdansk/safespot/issues/7) sygnał, że punkt nie wygląda na prawdziwy |
| Paweł, 84469 | [#3](https://github.com/ABMeritoGdansk/safespot/issues/3) jedno zdjęcie | [#8](https://github.com/ABMeritoGdansk/safespot/issues/8) ciche godziny |
| Michał, 86435 | [#4](https://github.com/ABMeritoGdansk/safespot/issues/4) kierunek i strzałka | [#5](https://github.com/ABMeritoGdansk/safespot/issues/5) notatka do 80 znaków |

US-13 i US-14 nie mają właściciela. Wchodzą, gdy wywiad albo wolna godzina na zajęciach dadzą im pierwszeństwo przed Should.
