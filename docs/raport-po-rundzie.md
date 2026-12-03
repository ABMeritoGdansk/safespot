# SafeSpot — raport po rundzie inwestorskiej

Data opisu: 3 grudnia 2026.

Repozytorium jest publiczne: [ABMeritoGdansk/safespot](https://github.com/ABMeritoGdansk/safespot). Odczyt widoczności z tego dnia: `PUBLIC`.

Zespół: Oliwia 83302 ([O83302](https://github.com/O83302)), Anna 85508 ([ABMeritoGdansk](https://github.com/ABMeritoGdansk)), Paweł 84469 ([PawelProgramista](https://github.com/PawelProgramista)), Michał 86435 ([MR86435](https://github.com/MR86435)).

Backlog i issues opisują decyzje tej rundy. Kodu tych decyzji na `main` nie ma. Zbudowane MVP zostaje wersją z 28 listopada 2026: Android, Kotlin, Firestore, mapa Gdańska, kategoria Dzik, 120 minut, bez konta.

## Stan pięciu zadań

| Zadanie | Co jest w repozytorium | Czego nie ma |
| --- | --- | --- |
| 1. Wymagania i backlog | [Backlog](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/backlog-po-rundzie.md) i [issues #1–#13](https://github.com/ABMeritoGdansk/safespot/issues), bez przypisanych osób | Wywiadu z prowadzącym. Co najmniej trzech uwag drugiego zespołu. Backlog nie jest poprawiony po tych uwagach. |
| 2. Modelowanie i architektura | Diagramy i ADR wersji MVP w [architektura-safespot](https://github.com/ABMeritoGdansk/safespot/tree/main/architektura-safespot) | Diagramów i dwóch ADR tej rundy. Folder `docs/adr` nie jest założony. |
| 3. Audyt krzyżowy | Kod MVP, który da się czytać | Raportu z audytu cudzej aplikacji. Zgłoszeń z takiego audytu. Poprawek krytycznych po audycie. |
| 4. Testy i jakość | Jeden test JVM MVP: [SightingVisibilityTest.kt](https://github.com/ABMeritoGdansk/safespot/blob/main/app/src/test/java/pl/safespot/data/SightingVisibilityTest.kt) | Strategii testów tej rundy. Testów nowych historii. Konfiguracji CI. Zielonego buildu w CI. |
| 5. Testy użyteczności | Działający prototyp MVP, [wydanie APK](https://github.com/ABMeritoGdansk/safespot/releases/tag/android-v0.1.0) | Sesji z osobami z innego zespołu. Listy problemów z obserwacji. Poprawek po tej sesji. |

## Zadanie 1. Wymagania i backlog

Cel zajęć: pytania i wątpliwości po rundzie stają się wymaganiami. Źródło treści: [docs/backlog-po-rundzie.md](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/backlog-po-rundzie.md). Tablica to tabela w tym pliku oraz issues z etykietami `must`, `should` i `could`. Tablicy GitHub Projects nie ma.

### Pytania i decyzje

Pytania ze scenariusza pokazu nie są zapisem rundy na żywo. Stoją w sekcji „Pytania, na które pokaz nie miał mocnej odpowiedzi”.

| Pytanie ze scenariusza | Decyzja | Skutek |
| --- | --- | --- |
| Czy aplikacja zapewnia bezpieczeństwo? | Świadomie zostawiamy obecną obietnicę. | Żadna historia nie dodaje statusu „bezpieczne”. |
| Czy działa na fizycznym telefonie? | Sprawdzamy fakt. To test, nie funkcja. | [US-04](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/backlog-po-rundzie.md) zostaje. Brak nowego issue. |
| Czy film dowodzi jakości końcowego APK? | Sprawdzamy fakt na buildzie, który idzie na telefon. | Poza backlogiem funkcji. |
| Czy są klienci albo przychody? | Hipoteza płatnika z pokazu, czyli zarządca osiedla, jest zastąpiona. | [US-13](https://github.com/ABMeritoGdansk/safespot/issues/9). |
| Dlaczego nie podajemy kwoty inwestycji? | Świadomie nie robimy z tego funkcji. | Brak story. |
| Co z fałszywymi zgłoszeniami? | Zmieniamy produkt w wąskim zakresie. | [US-06](https://github.com/ABMeritoGdansk/safespot/issues/2), [US-07](https://github.com/ABMeritoGdansk/safespot/issues/3), [US-11](https://github.com/ABMeritoGdansk/safespot/issues/7). Limit 5 zgłoszeń na godzinę zostaje. |
| Czy mieszkańcy wracają i czy informacja jest świeża? | Sprawdzamy fakt użycia. W produkcie widać wiek punktu. | [US-10](https://github.com/ABMeritoGdansk/safespot/issues/6). |

Pytania i uwagi przekazane 3 grudnia 2026 jako te z rundy:

| Pytanie albo uwaga | Decyzja | Skutek |
| --- | --- | --- |
| Co poza dzikami? | Zmieniamy produkt. Publicznie: zgubiony pies, pies bez smyczy, przeszkoda na ścieżce i inne zagrożenie, 120 minut, miejsce telefonu. Prywatnie: gra na zaproszenie, czas punktu do 24 godzin. | [US-05](https://github.com/ABMeritoGdansk/safespot/issues/1), [US-15](https://github.com/ABMeritoGdansk/safespot/issues/11). |
| Finansowanie raczej z grantu miejskiego, nie od zarządu osiedla. | Zmieniamy hipotezę płatnika. Grantu nie składamy w aplikacji. | [US-13](https://github.com/ABMeritoGdansk/safespot/issues/9), [US-17](https://github.com/ABMeritoGdansk/safespot/issues/13). |

Decyzje zespołu z pracy nad backlogiem, nie z cytatu inwestora:

| Propozycja | Decyzja | Skutek |
| --- | --- | --- |
| Lajki i działanie jak w aplikacji drogowej, tylko nie na drodze | Potwierdzenie na miejscu wzmacnia punkt. „Już tego nie ma” go osłabia. | [US-06](https://github.com/ABMeritoGdansk/safespot/issues/2), [US-11](https://github.com/ABMeritoGdansk/safespot/issues/7). |
| Automatyczny eksport na Twittera | Świadomie pomijamy wysyłkę bez człowieka. | [US-16](https://github.com/ABMeritoGdansk/safespot/issues/12). |
| Adres przy zgłoszeniu | Nazwa dzielnicy albo osiedla. Ulicy i numeru nie ma. | [US-16](https://github.com/ABMeritoGdansk/safespot/issues/12). Przykłady: Olszynka, Piecki-Migowo, Morena, Wzgórze Mickiewicza, Chełm. |
| Stopka z logo miasta i informacją o grancie | Znak Gdańska jest od razu. Zdanie o grancie wchodzi po wpisaniu nazwy, którą zespół dostał. Do tego czasu jest hasło dnia. | [US-17](https://github.com/ABMeritoGdansk/safespot/issues/13). |

### Historie

Zadanie prosi o 10–15 historii. W backlogu jest 17: cztery zrobione w MVP i trzynaście opisanych, jeszcze bez kodu. Każda ma formę „Jako … chcę … aby …” i kryteria Given / When / Then w pliku backlogu.

| ID | Priorytet | Stan | Gdzie czytać |
| --- | --- | --- | --- |
| US-01 | Must | Zrobione w MVP. Mapa niedawnych zgłoszeń w Gdańsku. | [Backlog](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/backlog-po-rundzie.md) |
| US-02 | Must | Zrobione w MVP. Zgłoszenie w miejscu telefonu, bez konta. | [Backlog](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/backlog-po-rundzie.md) |
| US-03 | Must | Zrobione w MVP. Zniknięcie po 120 minutach. | [Backlog](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/backlog-po-rundzie.md) |
| US-04 | Must | Zrobione w kodzie. Powiadomienie w wybranym kole. Dostarczenie na fizyczny telefon zespołu nie jest sprawdzone. | [Backlog](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/backlog-po-rundzie.md) |
| US-05 | Must | Opis. Zgubiony pies i inne zagrożenia na spacerze. | [Issue #1](https://github.com/ABMeritoGdansk/safespot/issues/1) |
| US-06 | Must | Opis. Potwierdzenie na miejscu wzmacnia punkt. | [Issue #2](https://github.com/ABMeritoGdansk/safespot/issues/2) |
| US-07 | Must | Opis. Jedno zdjęcie obok punktu. Zgłoszenie da się skończyć bez pliku. | [Issue #3](https://github.com/ABMeritoGdansk/safespot/issues/3) |
| US-08 | Must | Opis. Kierunek, w którym zwierzę poszło. | [Issue #4](https://github.com/ABMeritoGdansk/safespot/issues/4) |
| US-15 | Must | Opis. Prywatna gra na zaproszenie, do 24 godzin. Bez właściciela. | [Issue #11](https://github.com/ABMeritoGdansk/safespot/issues/11) |
| US-09 | Should | Opis. Jedno zdanie przy zgłoszeniu. Przy „innym zagrożeniu” zdanie jest wymagane i ma do 80 znaków. | [Issue #5](https://github.com/ABMeritoGdansk/safespot/issues/5) |
| US-10 | Should | Opis. Wiek punktu na mapie. | [Issue #6](https://github.com/ABMeritoGdansk/safespot/issues/6) |
| US-11 | Should | Opis. „Już tego nie ma” osłabia punkt. | [Issue #7](https://github.com/ABMeritoGdansk/safespot/issues/7) |
| US-12 | Should | Opis. Ciche godziny powiadomień. | [Issue #8](https://github.com/ABMeritoGdansk/safespot/issues/8) |
| US-17 | Should | Opis. Stopka: znak Gdańska, hasło dnia, potem nazwa grantu. | [Issue #13](https://github.com/ABMeritoGdansk/safespot/issues/13) |
| US-13 | Could | Opis. Liczby publicznych zgłoszeń z 7 dni pod wniosek grantowy. | [Issue #9](https://github.com/ABMeritoGdansk/safespot/issues/9) |
| US-14 | Could | Opis. Czytelniejsza mapa po zmroku. | [Issue #10](https://github.com/ABMeritoGdansk/safespot/issues/10) |
| US-16 | Could | Opis. Człowiek sam wysyła przygotowany wpis. Adres to nazwa dzielnicy albo osiedla. | [Issue #12](https://github.com/ABMeritoGdansk/safespot/issues/12) |

Propozycja, kto bierze którą historię, stoi na końcu backlogu. Issues są wolne. Przypisanie powstaje, gdy osoba sama je wybierze.

Hipotezy odbiorców, bez wieku, dochodu i wymyślonych wypowiedzi: [docs/persony.md](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/persony.md). To nie jest zapis wywiadu.

### Wymagania niefunkcjonalne

W MVP są [NFR-01–NFR-08](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/wymagania.md). Ta runda dopisuje cztery cechy jakości. Progi są wymaganiem. Pomiaru jeszcze nie było, więc nie są wynikiem testu.

| ID | Cecha | Próg |
| --- | --- | --- |
| NFR-09 | Wydajność | Po kompletnej odpowiedzi bazy klient w ciągu 2 sekund rysuje publiczne punkty albo pokazuje błąd. Czas sieci do progu nie wchodzi. |
| NFR-10 | Bezpieczeństwo | Punkt gry nie wraca w odczycie bez kodu. Tekst przygotowany do wysyłki nie zawiera współrzędnych ani identyfikatora instalacji. |
| NFR-11 | Dostępność | W ciągu 5 sekund od błędu sieci widać komunikat albo ostatnią mapę z informacją, że dane mogą być nieświeże. Pad wysyłki zdjęcia nie blokuje zapisu zgłoszenia. |
| NFR-12 | Integralność | Koniec życia publicznego punktu liczy serwer z czasu zgłoszenia oraz z liczby potwierdzeń i odwołań. Klient nie przysyła własnej daty końca. Sufit to 4 godziny od czasu zgłoszenia. |

### Wywiad z prowadzącym

15 minut w roli klienta. Nie odbył się. Tabela w backlogu jest pusta. Wierszy nie wypełniamy z domysłu.

### Uwagi drugiego zespołu

Wymiany backlogu nie było. Trzech uwag na piśmie nie ma. Backlog nie jest poprawiony po uwagach drugiego zespołu. Rezultat zadania 1 w brzmieniu zajęć jest przez to otwarty.

### Plan domknięcia zadania 1

1. Przeprowadzić 15-minutowy wywiad z prowadzącym i wpisać do pustej tabeli tylko to, co powie.
2. Wymienić backlog z innym zespołem i wpisać co najmniej trzy uwagi wraz z tym, co zespół z nimi zrobił.
3. Po tych dwóch rozmowach ruszyć priorytet Must tylko wtedy, gdy padnie potrzeba ważniejsza niż US-05, US-06, US-07 i US-08.

## Zadanie 2. Modelowanie i architektura

W repozytorium jest architektura MVP, nie model tej rundy.

| Element MVP | Adres |
| --- | --- |
| Kontekst | [docs/01-kontekst.md](https://github.com/ABMeritoGdansk/safespot/blob/main/architektura-safespot/docs/01-kontekst.md), [SS-Kontekst.png](https://github.com/ABMeritoGdansk/safespot/blob/main/architektura-safespot/diagramy/SS-Kontekst.png) |
| Kontenery | [docs/02-kontenery.md](https://github.com/ABMeritoGdansk/safespot/blob/main/architektura-safespot/docs/02-kontenery.md), [SS-Kontenery.png](https://github.com/ABMeritoGdansk/safespot/blob/main/architektura-safespot/diagramy/SS-Kontenery.png) |
| Sześć ADR zakresu MVP | [architektura-safespot/decisions](https://github.com/ABMeritoGdansk/safespot/tree/main/architektura-safespot/decisions) |

Tych plików nie liczymy jako oddania zadania 2. Opisują dzika, punkt w miejscu telefonu i 120 minut. Nie opisują pięciu typów, potwierdzenia, gry na zaproszenie ani stopki.

### Plan

1. Diagram przypadków użycia: mieszkanka czytająca mapę, mieszkaniec dodający zgłoszenie, sąsiad potwierdzający na miejscu, prowadzący grę. Zarząd osiedla nie jest aktorem płatności.
2. Pełny scenariusz jednego przypadku, główny i alternatywny: dodanie publicznego zgłoszenia. Alternatywa: „inne zagrożenie” bez zdania oraz pozycja poza Gdańskiem.
3. ERD danych tej rundy, zestawiony z dokumentami Firestore, które MVP już zapisuje. Różnice do wypisania: typ inny niż Dzik, liczniki potwierdzeń i odwołań, punkt gry, plik zdjęcia, nazwa dzielnicy albo osiedla.
4. C4 na dwóch poziomach, kontekst i kontenery, dla wersji z backlogu. Osobno od diagramów MVP.
5. Dwa ADR w `docs/adr`. Jeden o zmianie względem MVP: czas publicznego punktu liczy serwer z czasu zgłoszenia i głosów, z sufitem 4 godzin. Drugi: punkty gry są osobnym odczytem, dostępnym tylko z kodem, i nie wchodzą do liczb US-13.
6. Odpowiedź na pytanie, co pęknie pierwsze przy stukrotnie większej liczbie użytkowników. Materiałem wejściowym jest znany limit MVP: pełny wielokąt Gdańska sprawdza klient, a reguły bazy sprawdzają prostokąt współrzędnych. Samej odpowiedzi w tym raporcie nie ma, bo diagramów tej rundy jeszcze nie ma.

## Zadanie 3. Audyt krzyżowy kodu

Audyt cudzej aplikacji nie został wykonany. Raportu, 15-minutowego omówienia i zgłoszeń po audycie nie ma.

Kod własny, który audyt może później dostać, to MVP na `main` oraz zmiany z issue, gdy wejdą w ciągu najbliższego tygodnia. Samo dopisanie funkcji nie jest raportem audytu.

### Plan

1. Wziąć repozytorium innego zespołu i przez 90 minut przejść checklistę zajęć: sekrety w kodzie i historii, walidacja wejścia, zależności i licencje, dane osobowe, funkcje AI, czytelność i obsługa błędów.
2. Każdy problem opisać: gdzie, co, dlaczego to problem, waga krytyczny / ważny / drobny.
3. Oddać raport autorom i omówić go przez 15 minut.
4. Problemy wskazane w SafeSpot dodać jako issues. Krytyczne naprawić na zajęciach, na których audyt się odbędzie.
5. Do tego czasu nie wpisywać tu znalezionych podatności, bo przegląd nie był zrobiony.

## Zadanie 4. Testy i jakość

Jest jeden test jednostkowy MVP, [SightingVisibilityTest.kt](https://github.com/ABMeritoGdansk/safespot/blob/main/app/src/test/java/pl/safespot/data/SightingVisibilityTest.kt). Katalogu `.github/workflows` nie ma. CI przy pushu nie jest skonfigurowane. Strategii testów tej rundy nie ma. Testów US-05, US-06 i US-15 nie ma, bo nie ma ich kodu.

### Plan

1. Napisać strategię na pół strony: co jest testem jednostkowym, co testem kryterium akceptacji, a czego na telefonie ten automat nie pokrywa.
2. Zamienić kryteria trzech historii Must na testy automatyczne: US-05, US-06 i US-15.
3. Dopisać testy brzegowe logiki czasu: zero potwierdzeń, głos autora odrzucony, trzy potwierdzenia przy suficie 4 godzin, puste zdanie przy „innym zagrożeniu”.
4. Dodać GitHub Actions, które uruchamiają te testy przy każdym pushu. Zielony build jest warunkiem uznania zadania za oddane.
5. Test napisany z pomocą AI przejrzy człowiek, zanim wejdzie do repozytorium. Jeśli jeden taki test nic nie sprawdzi, opis braku trafi do dziennika AI.

## Zadanie 5. Testy użyteczności

Sesji z osobami z innego zespołu nie było. Listy pięciu problemów i dwóch poprawek po obserwacji nie ma. Podstaw dostępności na nowym kodzie nie sprawdzano, bo nowego kodu nie ma.

APK MVP jest w [wydaniu android-v0.1.0](https://github.com/ABMeritoGdansk/safespot/releases/tag/android-v0.1.0). Instrukcja: [docs/instalacja-android.md](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/instalacja-android.md). Ten plik nie jest raportem sesji użyteczności. Działanie na fizycznym telefonie grupy nadal nie jest sprawdzone.

### Plan

Sesja startuje, gdy na telefonie da się wykonać nowe zadania. Prowadzący nie podpowiada. Druga osoba notuje zatrzymanie, niezrozumiane słowo, czas i wynik.

Zadania dla uczestnika, bez instrukcji klikania:

1. Sprawdzić, czy w okolicy jest świeże zgłoszenie, i powiedzieć, co oznacza pusta mapa.
2. Dodać zgłoszenie „inne zagrożenie” oraz spróbować zapisać je bez zdania.
3. Przy cudzym punkcie, stojąc w jego promieniu, potwierdzić, że nadal tam jest.
4. Otworzyć grę kodem i zobaczyć punkt, którego nie ma na publicznej mapie.

Po sesji: pięć najważniejszych problemów jako issues, co najmniej dwie poprawki w kodzie, oraz osobna notatka o kontraście, tekście na telefonie i tym, czy typ da się odczytać bez samego koloru.

## Zasady wspólne

AI wolno używać. Zespół odpowiada za kod, diagram i ten raport. Dziennika AI w repozytorium jeszcze nie ma. Przy pierwszym commicie kodu tej rundy powstanie `docs/dziennik-ai.md`: do czego AI było użyte, co zostało odrzucone albo poprawione i dlaczego.

Każda osoba commituje w zadaniu, w którym powstaje kod. Taki commit tej rundy jeszcze nie powstał. Podział zaproponowany w backlogu:

| Osoba | Must do wzięcia | Should przy tym samym ekranie |
| --- | --- | --- |
| Oliwia, 83302 | [US-05, issue #1](https://github.com/ABMeritoGdansk/safespot/issues/1) | [US-10, issue #6](https://github.com/ABMeritoGdansk/safespot/issues/6) |
| Anna, 85508 | [US-06, issue #2](https://github.com/ABMeritoGdansk/safespot/issues/2) | [US-11, issue #7](https://github.com/ABMeritoGdansk/safespot/issues/7) |
| Paweł, 84469 | [US-07, issue #3](https://github.com/ABMeritoGdansk/safespot/issues/3) | [US-12, issue #8](https://github.com/ABMeritoGdansk/safespot/issues/8) |
| Michał, 86435 | [US-08, issue #4](https://github.com/ABMeritoGdansk/safespot/issues/4) | [US-09, issue #5](https://github.com/ABMeritoGdansk/safespot/issues/5) |

[US-15, issue #11](https://github.com/ABMeritoGdansk/safespot/issues/11) czeka na właściciela. [US-17, issue #13](https://github.com/ABMeritoGdansk/safespot/issues/13) jest Should bez osoby. Could zostają na później: [US-13](https://github.com/ABMeritoGdansk/safespot/issues/9), [US-14](https://github.com/ABMeritoGdansk/safespot/issues/10), [US-16](https://github.com/ABMeritoGdansk/safespot/issues/12).

## Plan najbliższego tygodnia

1. Każda osoba przypisuje sobie swoje issue i commituje kod Must. US-15 dostaje właściciela, zanim ktoś zacznie grę.
2. Przed uznaniem historii za gotową powstają diagram tej rundy i dwa ADR. Inaczej kod wyprzedzi model, którego zadanie 2 wymaga wcześniej.
3. Audyt krzyżowy wykonuje się na zajęciach, na repozytorium drugiego zespołu. Wyników nie dopisujemy z góry.
4. Po pierwszym kodzie wchodzą testy trzech historii Must i GitHub Actions.
5. Sesja użyteczności czeka na build, na którym da się wykonać cztery zadania z zadania 5.
6. Wywiad z prowadzącym i trzy uwagi drugiego zespołu dopisujemy do backlogu w dniu, w którym te rozmowy się odbędą.
