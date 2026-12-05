# SafeSpot — raport po rundzie inwestorskiej

Data opisu: 5 grudnia 2026.

Repozytorium jest publiczne: [ABMeritoGdansk/safespot](https://github.com/ABMeritoGdansk/safespot). Odczyt widoczności z 3 grudnia 2026: `PUBLIC`. Nowego odczytu widoczności tego dnia nie było.

Zespół: Oliwia 83302 ([O83302](https://github.com/O83302)), Anna 85508 ([ABMeritoGdansk](https://github.com/ABMeritoGdansk)), Paweł 84469 ([PawelProgramista](https://github.com/PawelProgramista)), Michał 86435 ([MR86435](https://github.com/MR86435)).

Na `main` jest MVP z 28 listopada 2026 oraz kod historii tej rundy: [US-05](https://github.com/ABMeritoGdansk/safespot/pull/15), [US-07](https://github.com/ABMeritoGdansk/safespot/pull/14), [US-08](https://github.com/ABMeritoGdansk/safespot/pull/16), [US-09](https://github.com/ABMeritoGdansk/safespot/pull/26) i [US-12](https://github.com/ABMeritoGdansk/safespot/pull/25). Zgłoszenie publiczne ma pięć kategorii, opcjonalne jedno zdjęcie, kierunek i opcjonalną notatkę. Ciche godziny są w kodzie aplikacji i funkcji push. Czas życia zostaje 120 minut. Konta nie ma. [US-06](https://github.com/ABMeritoGdansk/safespot/issues/2) i [US-15](https://github.com/ABMeritoGdansk/safespot/issues/11) zostają opisem, bez kodu.

Reguły tych historii są w [firebase/firestore.rules](https://github.com/ABMeritoGdansk/safespot/blob/main/firebase/firestore.rules). Plik i funkcje nie zostały wysłane do Firebase. Aplikacji z tym kodem nie uruchamiano na telefonie.

## Stan pięciu zadań

| Zadanie | Materiał i wynik |
| --- | --- |
| 1. Wymagania i backlog | [Backlog](backlog-po-rundzie.md), [persony](persony.md), 17 historii, cztery wymagania niefunkcjonalne, zapis wywiadu i powiązanie trzech uwag drugiego zespołu. |
| 2. Modelowanie i architektura | [Architektura po rundzie](architektura-po-rundzie.md), [cztery diagramy](SafeSpot-diagramy-po-rundzie.drawio), scenariusz zgłoszenia, porównanie danych, analiza 100× i [dwa ADR](adr/). |
| 3. Audyt krzyżowy | [Audyt ArtVint](audyt-krzyzowy-artvint.md) i zgłoszenia [#17–#24](https://github.com/ABMeritoGdansk/safespot/issues?q=is%3Aissue+SS-AUD). Osiem poprawek SafeSpot jest na main. |
| 4. Testy i jakość | [Strategia](strategia-testow.md), [testy US-05, US-07 i US-08](../app/src/test/java/pl/safespot/data/PublicSightingAcceptanceTest.kt), [dziennik AI](dziennik-ai.md) i wcześniejszy przebieg [47428947980](https://github.com/ABMeritoGdansk/safespot/actions/runs/47428947980). Lokalny zestaw JVM zakończył się wynikiem 25/25. |
| 5. Testy użyteczności | Scenariusz sesji i [wydanie Android 0.2.0](https://github.com/ABMeritoGdansk/safespot/releases/tag/android-v0.2.0). Sesja z drugim zespołem się nie odbyła. |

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

Zadanie prosi o 10–15 historii. W backlogu jest 17. Cztery są z MVP. US-05, US-07 i US-08 mają kod na `main`. Dziesięć zostaje opisem. Każda ma formę „Jako … chcę … aby …” i kryteria Given / When / Then w pliku backlogu.

| ID | Priorytet | Stan | Gdzie czytać |
| --- | --- | --- | --- |
| US-01 | Must | Zrobione w MVP. Mapa niedawnych zgłoszeń w Gdańsku. | [Backlog](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/backlog-po-rundzie.md) |
| US-02 | Must | Zrobione w MVP. Zgłoszenie w miejscu telefonu, bez konta. | [Backlog](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/backlog-po-rundzie.md) |
| US-03 | Must | Zrobione w MVP. Zniknięcie po 120 minutach. | [Backlog](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/backlog-po-rundzie.md) |
| US-04 | Must | Zrobione w kodzie. Powiadomienie w wybranym kole. Dostarczenie na fizyczny telefon zespołu nie jest sprawdzone. | [Backlog](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/backlog-po-rundzie.md) |
| US-05 | Must | Kod na `main`, [PR #15](https://github.com/ABMeritoGdansk/safespot/pull/15). Pięć kategorii publicznych. „Inne zagrożenie” wymaga zdania 1–80 znaków. Issue #1 zamknięte, osoba O83302. Na telefonie nie sprawdzone. | [Issue #1](https://github.com/ABMeritoGdansk/safespot/issues/1) |
| US-06 | Must | Opis. Potwierdzenie na miejscu wzmacnia punkt. Issue #2 otwarte, bez osoby. Kodu nie ma. | [Issue #2](https://github.com/ABMeritoGdansk/safespot/issues/2) |
| US-07 | Must | Kod na `main`, [PR #14](https://github.com/ABMeritoGdansk/safespot/pull/14). Jedno opcjonalne zdjęcie. Issue #3 zamknięte, osoba PawelProgramista. Na telefonie nie sprawdzone. | [Issue #3](https://github.com/ABMeritoGdansk/safespot/issues/3) |
| US-08 | Must | Kod na `main`, [PR #16](https://github.com/ABMeritoGdansk/safespot/pull/16). Kierunek przy zgłoszeniu. Issue #4 zamknięte, osoba MR86435. Na telefonie nie sprawdzone. | [Issue #4](https://github.com/ABMeritoGdansk/safespot/issues/4) |
| US-15 | Must | Opis. Prywatna gra na zaproszenie, do 24 godzin. Bez właściciela. | [Issue #11](https://github.com/ABMeritoGdansk/safespot/issues/11) |
| US-09 | Should | Kod na `main`, [PR #26](https://github.com/ABMeritoGdansk/safespot/pull/26). Opcjonalna notatka 0–80 znaków przy kategoriach innych niż „inne zagrożenie”. „Inne zagrożenie” nadal wymaga 1–80 znaków. Reguł nie wysłano do Firebase. | [Issue #5](https://github.com/ABMeritoGdansk/safespot/issues/5) |
| US-10 | Should | Opis. Wiek punktu na mapie. | [Issue #6](https://github.com/ABMeritoGdansk/safespot/issues/6) |
| US-11 | Should | Opis. „Już tego nie ma” osłabia punkt. | [Issue #7](https://github.com/ABMeritoGdansk/safespot/issues/7) |
| US-12 | Should | Kod na `main`, [PR #25](https://github.com/ABMeritoGdansk/safespot/pull/25). Ciche godziny i push dla pięciu kategorii. Reguł i funkcji nie wysłano do Firebase. | [Issue #8](https://github.com/ABMeritoGdansk/safespot/issues/8) |
| US-17 | Should | Opis. Stopka: znak Gdańska, hasło dnia, potem nazwa grantu. | [Issue #13](https://github.com/ABMeritoGdansk/safespot/issues/13) |
| US-13 | Could | Opis. Liczby publicznych zgłoszeń z 7 dni pod wniosek grantowy. | [Issue #9](https://github.com/ABMeritoGdansk/safespot/issues/9) |
| US-14 | Could | Opis. Czytelniejsza mapa po zmroku. | [Issue #10](https://github.com/ABMeritoGdansk/safespot/issues/10) |
| US-16 | Could | Opis. Człowiek sam wysyła przygotowany wpis. Adres to nazwa dzielnicy albo osiedla. | [Issue #12](https://github.com/ABMeritoGdansk/safespot/issues/12) |

Odczyt issues z 4 grudnia 2026: #1, #3 i #4 są zamknięte. #2 i #5–#13 są otwarte i bez przypisanej osoby. Zamknięcie trzech issues jest stanem GitHuba. Nie jest sprawdzeniem na telefonie.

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

Za źródło rozmowy przyjmujemy notatki z rundy zapisane 3 grudnia 2026. To nie jest pusty wywiad.

| Co padło w rozmowie | Potrzeba użytkownika | Trafia do historii | Albo świadomie pomijamy, bo |
| --- | --- | --- | --- |
| Co poza dzikami? | Publiczna mapa ma pomagać na zwykłym spacerze, nie tylko przy jednym gatunku. | US-05 i US-15. Publicznie: zgubiony pies, pies bez smyczy, przeszkoda i inne zagrożenie. Prywatnie: gra na zaproszenie, do 24 godzin. | Lis i sarna zeszły z propozycji. |
| Finansowanie raczej z grantu miejskiego, nie od zarządu osiedla. | Zespół potrzebuje hipotezy finansowania zgodnej z uwagą prowadzącego. | US-13 i US-17. Aplikacja daje liczby do wniosku i stopkę z nazwą grantu dopiero wtedy, gdy grant naprawdę istnieje. | Wniosek, kwota i panel urzędu są poza aplikacją. |
| Działanie jak Janosik, tylko nie na drodze. | Mieszkaniec chce wiedzieć, czy zgłoszenie nadal jest aktualne. | US-06 i US-11. Potwierdzenie na miejscu wzmacnia punkt, a głos „już tego nie ma” go osłabia. | Nie ma patrolu, rankingu ani alertu prędkości. |
| Adres lepiej podawać nazwą dzielnicy albo osiedla. | Człowiek ma dostać czytelny opis miejsca, bez dokładnego adresu. | US-16. Przykłady: Olszynka, Piecki-Migowo, Morena, Wzgórze Mickiewicza, Chełm. | Ulica i numer nie wchodzą. |

Wywiad z tej rozmowy jest już przeniesiony do backlogu. Nie ma osobnego protokołu 15 minut minuta po minucie.

### Uwagi drugiego zespołu

[Backlog](backlog-po-rundzie.md#uwagi-drugiego-zespołu) wiąże trzy pisemne uwagi z ochroną zapisu obserwacji, informacją o danych i jakością wydania. Ślad zmian jest w zgłoszeniach #17, #21, #20 i #24.

## Zadanie 2. Modelowanie i architektura

[Architektura po rundzie](architektura-po-rundzie.md) zawiera główny i alternatywne przebiegi UC-01, porównanie z zapisem Firestore, architekturę docelową i analizę obciążenia 100×. [Plik diagrams.net](SafeSpot-diagramy-po-rundzie.drawio) zawiera przypadki użycia, ERD, kontekst C4 i kontenery C4. Decyzje docelowe obejmują [serwerowe wygaśnięcie zgłoszenia](adr/0001-wygasanie-publicznych-zgloszen.md) oraz [dostęp do prywatnej gry](adr/0002-dostep-do-prywatnych-gier.md).

Punktem odniesienia pozostaje [kontekst MVP](../architektura-safespot/diagramy/SS-Kontekst.png), [widok kontenerów MVP](../architektura-safespot/diagramy/SS-Kontenery.png) i [sześć ADR MVP](../architektura-safespot/decisions/).

## Zadanie 3. Audyt krzyżowy kodu

Audyt cudzej aplikacji jest w [docs/audyt-krzyzowy-artvint.md](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/audyt-krzyzowy-artvint.md). Źródło to publiczne repozytorium [gdx176258DCH/Projektowanie_systemow_informatycznych](https://github.com/gdx176258DCH/Projektowanie_systemow_informatycznych), commit `68ae2e6` z 28 listopada 2026. Kodu tamtego repozytorium nie zmieniano.

Trzy uwagi o wadze „ważny”: wejście demonstracyjne bez hasła, brak informacji o zapisywanych danych oraz wstawianie nicku i adresu zdjęcia prosto do strony. Osobno są drobniejsze sprawy, wynik ośmiu testów uruchomionych ręcznie i widok w oknach 390 px oraz 320 px. Przegląd nie objął `Co dodać.doc` i `Czego celowo nie dodajemy.doc`. Zespół ma dokument audytu dla ArtVint i dokument audytu SafeSpot od drugiego zespołu. W repozytorium SafeSpot nie ma osobnego protokołu 15-minutowej rozmowy po tym audycie.

Raport o SafeSpot przyszedł 4 grudnia 2026 jako plik `Raport_z_audytu_SafeSpot.docx`. Osiem uwag jest issue [#17–#24](https://github.com/ABMeritoGdansk/safespot/issues?q=is%3Aissue+SS-AUD). Kod tych poprawek jest na `main`: sekret przy zapisie obserwacji, App Check debug tylko w wariancie debug, wyłączona kopia zapasowa, minifikacja release, informacja o danych i usunięcie obserwacji, usunięte nieużywane napisy, jeden adres mapy i jedna funkcja kanału, `package-lock.json` oraz widoczny podpis OpenStreetMap. Issues zostają otwarte. Reguł z tego pliku nie wysłano do Firebase. Funkcji chmurowej nie wysłano. Zminifikowanej aplikacji nie instalowano.

## Zadanie 4. Testy i jakość

[Strategia testów](strategia-testow.md) określa poziomy testów i mapuje wybrane kryteria akceptacji trzech historii Must na sprawdzenia automatyczne. [PublicSightingAcceptanceTest](../app/src/test/java/pl/safespot/data/PublicSightingAcceptanceTest.kt) sprawdza pięć kategorii, opcjonalną notatkę, walidację pustych, błędnych i długich opisów, limit rozmiaru zdjęcia oraz kierunek i rysowanie strzałek. Lokalny zestaw 25 testów JVM w 12 klasach przeszedł przez Gradle 5 grudnia 2026. Wynik dotyczy logiki i testów plików.

[Workflow](../.github/workflows/testy.yml) uruchamia testy Androida i sprawdzanie locka. [Zielony przebieg 47428947980](https://github.com/ABMeritoGdansk/safespot/actions/runs/47428947980) jest dowodem dla wcześniejszego commita 6b557f0. [Dziennik AI](dziennik-ai.md#6-sprawdzenie-testu-akceptacyjnego-us-05) dokumentuje test, który przeszedł na wadliwym walidatorze, i jego poprawioną wersję, która wykryła celowo wprowadzony błąd.

## Zadanie 5. Testy użyteczności

Sesji użyteczności z osobami z innego zespołu nie ma. Listy pięciu problemów i dwóch poprawek po obserwacji nie ma.

Decyzja zespołu w tym raporcie: nie wpisujemy sesji jako wykonanej i nie zastępujemy jej samym zbudowaniem APK. Zadanie 5 zostaje otwarte, dopóki taka sesja naprawdę się nie odbędzie.

Stare APK MVP jest w [wydaniu android-v0.1.0](https://github.com/ABMeritoGdansk/safespot/releases/tag/android-v0.1.0). Nowszy kod jest w [wydaniu android-v0.2.0](https://github.com/ABMeritoGdansk/safespot/releases/tag/android-v0.2.0), zbudowanym z `versionName 0.2.0` i `versionCode 2`. Instrukcja: [docs/instalacja-android.md](https://github.com/ABMeritoGdansk/safespot/blob/main/docs/instalacja-android.md). Ten plik nie jest raportem sesji. Działanie na fizycznym telefonie grupy nie jest sprawdzone.

### Co zostaje w zadaniu 5

Sesja startuje na buildzie, na którym da się wykonać zadania. Prowadzący nie podpowiada. Druga osoba notuje zatrzymanie, niezrozumiane słowo, czas i wynik.

Zadania dla uczestnika, bez instrukcji klikania:

1. Sprawdzić, czy w okolicy jest świeże zgłoszenie, i powiedzieć, co oznacza pusta mapa. To da się zrobić na obecnym kodzie.
2. Dodać zgłoszenie „inne zagrożenie” oraz spróbować zapisać je bez zdania. To da się zrobić na obecnym kodzie.
3. Przy cudzym punkcie, stojąc w jego promieniu, potwierdzić, że nadal tam jest. Tego gestu w aplikacji nie ma.
4. Otworzyć grę kodem i zobaczyć punkt, którego nie ma na publicznej mapie. Tej gry w aplikacji nie ma.

Po sesji: pięć najważniejszych problemów jako issues, co najmniej dwie poprawki w kodzie, oraz osobna notatka o kontraście, tekście na telefonie i tym, czy typ da się odczytać bez samego koloru.

## Zasady wspólne

AI wolno używać. Zespół odpowiada za kod, diagram i raport. Przebieg prac i próbę kontrolną testu opisano w [dzienniku AI](dziennik-ai.md).

Commity kodu tej rundy, bez złączeń:

| Osoba | Commit | Konto przy commicie | Historia |
| --- | --- | --- | --- |
| Oliwia, 83302 | `e950cda`, `6aa44db`, `0245104`, autor `O83302` | `scorpiotea` | [US-05, PR #15](https://github.com/ABMeritoGdansk/safespot/pull/15) |
| Paweł, 84469 | `a783bc5`, autor Pawel Janowicz | `PawelProgramista` | [US-07, PR #14](https://github.com/ABMeritoGdansk/safespot/pull/14) |
| Michał, 86435 | `19b0a74`, autor `Mike <mike@192.168.1.9>` | brak | [US-08, PR #16](https://github.com/ABMeritoGdansk/safespot/pull/16), otwarty przez MR86435 |
| Michał, 86435 | `a682f4c`, autor `Mike <mike@192.168.1.9>` | brak | [US-09, PR #26](https://github.com/ABMeritoGdansk/safespot/pull/26) |
| Paweł, 84469 | `a193694`, autor Pawel Janowicz | `PawelProgramista` | [US-12, PR #25](https://github.com/ABMeritoGdansk/safespot/pull/25) |
| Anna, 85508 | commity poprawek audytu, reguł US-09 i pipeline jako ABMeritoGdansk | `ABMeritoGdansk` | Kodu [US-06](https://github.com/ABMeritoGdansk/safespot/issues/2) nie ma |

Podział Should zostaje propozycją. US-09 i US-12 mają kod na `main`. US-10, US-11 i US-17 nie mają kodu. Zdanie przy „innym zagrożeniu” zostaje w US-05, a opcjonalna notatka przy pozostałych kategoriach jest w US-09.

| Osoba | Must | Should przy tym samym ekranie |
| --- | --- | --- |
| Oliwia, 83302 | [US-05, issue #1](https://github.com/ABMeritoGdansk/safespot/issues/1), kod na `main` | [US-10, issue #6](https://github.com/ABMeritoGdansk/safespot/issues/6) |
| Anna, 85508 | [US-06, issue #2](https://github.com/ABMeritoGdansk/safespot/issues/2), bez kodu | [US-11, issue #7](https://github.com/ABMeritoGdansk/safespot/issues/7) |
| Paweł, 84469 | [US-07, issue #3](https://github.com/ABMeritoGdansk/safespot/issues/3), kod na `main` | [US-12, issue #8](https://github.com/ABMeritoGdansk/safespot/issues/8), kod na `main` |
| Michał, 86435 | [US-08, issue #4](https://github.com/ABMeritoGdansk/safespot/issues/4), kod na `main` | [US-09, issue #5](https://github.com/ABMeritoGdansk/safespot/issues/5), kod na `main` |

[US-15, issue #11](https://github.com/ABMeritoGdansk/safespot/issues/11) czeka na właściciela. [US-17, issue #13](https://github.com/ABMeritoGdansk/safespot/issues/13) jest Should bez osoby. Could zostają na później: [US-13](https://github.com/ABMeritoGdansk/safespot/issues/9), [US-14](https://github.com/ABMeritoGdansk/safespot/issues/10), [US-16](https://github.com/ABMeritoGdansk/safespot/issues/12).
