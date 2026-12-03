# Persony SafeSpot i propozycja wartości

## Status i podstawa

To **proto-persony — hipotezy projektowe**, a nie wyniki wywiadów. Profile wynikają z problemu zgłoszonego przez zespół, zakresu produktu i decyzji rundy zapisanych w [backlogu](backlog-po-rundzie.md). Nie mamy danych potwierdzających częstość tych zachowań, reprezentatywność segmentów ani przyznany grant. Nazwy opisują sytuacje, nie prawdziwe osoby. Nie przypisujemy personom wieku, dochodów ani fikcyjnych wypowiedzi.

P-01 i P-02 opisują mieszkańców. Część ich zadań jest w zbudowanym MVP. Zadania z numerami US są decyzją tej rundy i nie są jeszcze kodem. P-03 pomaga zaprosić mieszkańców i nie jest płatnikiem. P-04 prowadzi grę widoczną tylko na zaproszenie.

Opracowanie autorskie inspirowane [Persona Canvas BMI](https://businessmodelsinc.com/inspiration/tools/canvases/persona-canvas) i [Value Proposition Canvas BMI](https://businessmodelsinc.com/inspiration/tools/canvases/value-proposition-canvas). Druga metoda została opracowana przez Alexandra Osterwaldera i Strategyzer. Dokument adaptuje podejście do projektu; nie jest kopią oryginalnych plansz.

## P-01 Mieszkanka sprawdzająca okolicę przed spacerem

**Rola:** użytkowniczka odczytująca mapę. **Status:** hipoteza. Persona pierwszoplanowa dla odczytu.

- **Kontekst:** przygotowuje się do wieczornego spaceru z psem. Potrzebuje informacji o najbliższej okolicy, zanim wyjdzie.
- **Zadanie i cel:** sprawdzić, czy ktoś niedawno zgłosił dzika, zgubionego psa, psa bez smyczy, przeszkodę na ścieżce albo inne zagrożenie, i samodzielnie zdecydować o spacerze.
- **Obecny sposób działania:** hipotetycznie polega na własnych obserwacjach i rozmowach z sąsiadami. Wymaga sprawdzenia w wywiadzie.
- **Trudność:** zasłyszana informacja może nie zawierać miejsca albo czasu. Nie wiadomo, czy nadal jest użyteczna.
- **Oczekiwana korzyść:** szybki odczyt niedawnej obserwacji bez zakładania konta.
- **Obawy i bariery:** fałszywe zgłoszenie, stary punkt, niezrozumiały symbol, odczytanie pustej mapy jako bezpieczeństwa oraz odczytanie potwierdzenia sąsiada jako werdyktu służb.
- **Scenariusz:** otwiera mapę, wybiera punkt i czyta typ oraz czas. Traktuje to jako informację pomocniczą, nie jako potwierdzenie, że zwierzę nadal tam jest. W zbudowanym MVP szczegóły pokazują współrzędne. W tej rundzie linia adresu ma być nazwą dzielnicy albo osiedla, na przykład Olszynka, Piecki-Migowo, Morena, Wzgórze Mickiewicza albo Chełm. Ulicy i numeru domu nie dostaje. Pinezka zostaje w miejscu telefonu zapisanym przy zgłoszeniu. Nazwa dzielnicy jest w US-16 i nie jest jeszcze w kodzie.
- **Konsekwencja dla produktu:** widoczny czas, wygaśnięcie po 120 minutach, podpis słowny typu i jasne zastrzeżenie. Potwierdzenie złożone na miejscu powiększa punkt i przedłuża go według reguły US-06. To nie jest weryfikacja. Powiązane wymagania: FR-01, FR-02, FR-03, FR-05, FR-10 oraz US-05, US-06, US-10, US-16.

**Sprawdzenie hipotezy:** zapytać o ostatni spacer, podczas którego informacja o okolicy miała znaczenie, oraz o faktyczny sposób jej zdobycia. W zadaniu z testowym punktem obserwować, czy uczestniczka samodzielnie odczyta czas i wyjaśni, że pusta mapa nie oznacza bezpieczeństwa oraz że potwierdzenie sąsiada nie jest werdyktem służb. Hipotezę podważa brak takiej potrzeby albo niezrozumienie informacji mimo poprawnego odczytu.

## P-02 Mieszkaniec przekazujący własną obserwację

**Rola:** użytkownik dodający punkt; ta sama osoba może występować również jako P-01. **Status:** hipoteza. Persona pierwszoplanowa dla zgłaszania.

- **Kontekst:** podczas przejścia przez okolicę widzi dzika albo inne świeże zagrożenie. Chce przekazać sąsiadom krótką informację.
- **Zadanie i cel:** zapisać obserwację w miejscu telefonu, bez konta. Typ wybiera z listy: dzik, zgubiony pies, pies bez smyczy, przeszkoda na ścieżce albo inne zagrożenie. Dzik jest wybrany na starcie. Przy „innym zagrożeniu” dopisuje jedno zdanie do 80 znaków. Przy pozostałych typach zdanie nie jest wymagane. Adresu nie wpisuje.
- **Obecny sposób działania:** hipotetycznie pisze do sąsiadów albo nie przekazuje informacji dalej. Nie potwierdzono tego badaniem.
- **Trudność:** wpisywanie długiego opisu może zniechęcać. Odbiorcom trudno odtworzyć miejsce z samej ulicy, a aplikacja i tak nie przyjmuje ulicy.
- **Oczekiwana korzyść:** krótki formularz, bieżąca pozycja i jednoznaczny wynik zapisu.
- **Obawy i bariery:** udostępnienie lokalizacji, brak zgody na GPS, brak sieci, niepewność, czy punkt już powstał.
- **Scenariusz:** wybiera Dodaj, typ i zatwierdza zgłoszenie. Przy „innym zagrożeniu” bez zdania zapis nie wychodzi. Przy błędzie odczytuje komunikat. Nie zgłasza obserwacji z innego miejsca ani z innego czasu. Jedno zdjęcie i kierunek ruchu są w US-07 i US-08. Zgłoszenie ma się dać skończyć bez zdjęcia. Tych dwóch historii nie ma jeszcze w kodzie.
- **Konsekwencja dla produktu:** aktualna pozycja, walidacja granicy Gdańska, obowiązkowe zdanie tylko przy „innym zagrożeniu” i widoczny komunikat powodzenia albo odmowy. Powiązane wymagania: FR-04, FR-07, FR-08, NFR-03, NFR-04, NFR-06 oraz US-05, US-07, US-08, US-09.

**Sprawdzenie hipotezy:** zapytać o ostatnią rzeczywistą obserwację i komu uczestnik ją przekazał. Na danych testowych sprawdzić samodzielne dodanie, odrzucenie pustego „innego zagrożenia” i rozpoznanie odmowy. Hipotezę podważa odmowa użycia lokalizacji, brak motywacji do zgłaszania albo częsta potrzeba zgłoszenia dopiero po odejściu. Publiczna mapa tego ostatniego nie obsługuje.

## P-03 Osoba z osiedla pomagająca zaprosić mieszkańców

**Rola:** partnerka rekrutacji do jednej społeczności. **Status:** hipoteza. Nie jest płatnikiem i nie dostaje panelu administracyjnego.

- **Kontekst:** może pomóc zaprosić mieszkańców jednego osiedla. Nie zatwierdza zakupu i nie składa wniosku o grant.
- **Zadanie i cel:** ustalić, czy da się zaprosić ludzi i czy aplikacja nie będzie odebrana jako oficjalny system bezpieczeństwa miasta.
- **Obecny sposób działania:** sposób zbierania sygnałów od mieszkańców i istniejące kanały komunikacji wymagają ustalenia w rozmowie.
- **Trudność:** nieznane zainteresowanie oraz ryzyko, że znak Gdańska w stopce zostanie odczytany jako komunikat służb.
- **Oczekiwana korzyść:** ograniczona próba z uzgodnionymi zasadami. Mieszkańcy korzystają bez konta.
- **Obawy i bariery:** fałszywe punkty, odpowiedzialność za treść, brak moderacji i niewystarczająca aktywność mieszkańców.
- **Scenariusz:** pomaga przekazać zaproszenie do instalacji. Nie dostaje cennika, formularza wniosku ani panelu do kasowania cudzych punktów. Liczby publicznych zgłoszeń z 7 dni, bez danych osób i bez punktów gry, są w US-13 i służą wnioskowi pisanemu poza aplikacją. Stopka pokazuje znak Gdańska i hasło dnia. Zdanie o dofinansowaniu pojawia się dopiero po wpisaniu nazwy grantu, który zespół naprawdę dostał.
- **Konsekwencja dla projektu:** hipoteza finansowania to grant miejski. Zakup przez zarząd osiedla odpada. Grantu w aplikacji nie składamy. US-13 i US-17 nie są jeszcze kodem.

**Sprawdzenie hipotezy:** zapytać, czy ta osoba może konkretnie pomóc w zaproszeniu mieszkańców i jakim kanałem. Deklaracja sympatii do pomysłu nie dowodzi rekrutacji. Przyznanego grantu nie ma. Brak nazwy grantu zostawia w stopce hasło dnia.

## P-04 Prowadzący grę na zaproszenie

**Rola:** osoba rozstawiająca punkty widoczne tylko dla zaproszonych, na przykład drużynowy harcerzy. **Status:** hipoteza. Nie jest osobą z publicznej mapy.

- **Kontekst:** grupa potrzebuje własnych punktów na jeden dzień. Mogą to być zadania gry albo dłuższe szukanie psa, którego publiczne zgłoszenie znika po 120 minutach.
- **Zadanie i cel:** założyć grę kodem zaproszenia, postawić punkty wewnątrz Gdańska i ustawić każdemu czas, najwyżej 24 godziny.
- **Obecny sposób działania:** hipotetycznie grupa umawia się poza aplikacją. Nie potwierdzono tego badaniem.
- **Trudność:** publiczna mapa nie trzyma punktu dłużej niż czas workspace i nie pozwala postawić go palcem.
- **Oczekiwana korzyść:** do 30 punktów widocznych tylko dla osób z kodem, z napisem „gra”. Autor usuwa własny punkt.
- **Obawy i bariery:** punkt gry wychodzi na publiczną mapę, dostaje powiadomienie push albo wchodzi do liczb pod grant.
- **Scenariusz:** podaje kod, wskazuje miejsce na mapie wewnątrz Gdańska i ustawia czas do 24 godzin. Punkt poza granicą miasta nie wchodzi. Osoba bez kodu tych punktów nie widzi. Potwierdzenia z publicznej mapy przy punkcie gry nie ma.
- **Konsekwencja dla produktu:** US-15. Publiczne zgłoszenie dalej powstaje tylko w miejscu telefonu i żyje 120 minut. Tej historii nie ma jeszcze w kodzie.

**Sprawdzenie hipotezy:** zapytać, czy grupa naprawdę rozstawia punkty na jeden dzień i czy ma zostać niewidoczna dla reszty miasta. Hipotezę podważa brak takiej grupy albo potrzeba, żeby te punkty były publiczne.

## Mapa potrzeb i oferty

Kolejność jest robocza: najpierw odczyt i zgłoszenie, potem gra na zaproszenie. Nie jest rankingiem ustalonym w badaniu.

| Persona i zadanie | Trudność lub oczekiwany rezultat | Oferta | Granica |
| --- | --- | --- | --- |
| P-01: sprawdzić okolicę | Zasłyszana informacja bez miejsca i czasu | Mapa, typ i czas. W MVP także współrzędne. W tej rundzie adres jako dzielnica albo osiedle | Obserwacja nie jest weryfikowana. Pusta mapa nie oznacza bezpieczeństwa. Nazwy dzielnicy nie ma jeszcze w kodzie. |
| P-01: odczytać niedawne punkty | Nieaktualna obserwacja | Publiczny punkt żyje 120 minut. Potwierdzenie na miejscu może go przedłużyć, najwyżej do 4 godzin od zgłoszenia | Dzik mógł już pójść dalej. Potwierdzenie nie jest werdyktem służb. Przedłużenia nie ma jeszcze w kodzie. |
| P-02: ostrzec sąsiadów | Długi opis miejsca | Zgłoszenie z miejsca telefonu, bez konta. Pięć typów. Zdanie do 80 znaków tylko przy „innym zagrożeniu” | Nie działa jako zgłoszenie z innego miejsca albo z innego czasu. Pięciu typów nie ma jeszcze w kodzie. |
| P-02: poznać wynik zapisu | Niepewność po błędzie | Potwierdzenie zapisu albo komunikat odmowy | Utrata odpowiedzi może zostawić niepewny wynik. Ponowienie może utworzyć duplikat. |
| P-03: pomóc zaprosić mieszkańców | Aplikacja odebrana jako komunikat miasta | Instalacja bez konta. Stopka ze znakiem Gdańska i hasłem dnia, dopóki nie ma nazwy grantu | Nie jest płatnikiem. Wniosek i kwota zostają poza aplikacją. |
| P-04: rozstawić punkty grupy | Publiczny punkt znika po 120 minutach i nie da się go postawić palcem | Gra na kod, do 30 punktów, każdy do 24 godzin, tylko wewnątrz Gdańska | Punkty gry nie idą na publiczną mapę, do powiadomień ani do liczb pod grant. US-15 nie jest jeszcze kodem. |

Powiadomienia są zaprojektowane jako opcjonalna obserwacja obszaru 200–5000 m (FR-11). Ich dostarczenie na fizycznym telefonie pozostaje niezweryfikowane. Nie obejmują punktów gry. Nie są podstawą obietnicy skutecznego ostrzeżenia.

## Niewiadome

Należy ustalić, czy mieszkańcy wracają do aplikacji, czy pojawia się dość rzeczywistych zgłoszeń i jak rozumieją ich aktualność. Hipoteza finansowania to grant miejski. Przyznanego grantu nie ma. Osoba z osiedla może pomóc w rekrutacji i nie jest kupującym. Nie zmierzono redukcji incydentów ani wpływu aplikacji na bezpieczeństwo. Wyniki rozmów i obserwacji powinny aktualizować profile z datą i źródłem.

## Powiązania

- [Wymagania](wymagania.md)
- [Backlog po rundzie](backlog-po-rundzie.md)
- [Projekt rozwiązania](projekt.md)
- [Weryfikacja prototypu](weryfikacja.md)
