# 1. SS-0001 · Zgłoszenie bez konta

Date: 2026-11-28

## Status

Accepted

## Context

- Element: Aplikacja Android
- Źródło: przyjęty zakres produktu SafeSpot 0.1 oraz kod i dowody z 28 listopada 2026 r.; [mapa źródeł]({workspace}/documentation/SafeSpot#8).
- Rekomendacja: utrzymać kierunek istniejącego zakresu pierwszej użytecznej wersji produktu (MVP) w opisanych granicach.
- Decyzja: Aplikacja nie wymaga konta. Zgłoszenie nie zawiera imienia, adresu poczty ani numeru telefonu.

Status Accepted i data zostały zachowane z wcześniejszego rekordu. Oznaczają utrwalenie przyjętego kierunku produktu, nie nowy osobny odbiór tego ADR ani potwierdzenie gotowości produkcyjnej. Prowadzący zatwierdził temat; źródła nie dokumentują osobnej akceptacji każdego ADR.

## 1. Potrzeba biznesowa

Mieszkaniec powinien szybko przekazać obserwację i sprawdzić okolicę bez rejestracji. Pierwsza wersja nie potrzebuje profilu osoby ani obsługi haseł.

## 2. Stan obecny, stan docelowy i luka

- Stan obecny: Prototyp umożliwia odczyt i dodanie bez konta. Zgłoszenie nie zawiera imienia, adresu poczty ani numeru telefonu.
- Stan docelowy: Zachować brak obowiązkowego logowania i nie pokazywać tożsamości osoby w szczegółach obserwacji.
- Luka: Współrzędne, czas oraz identyfikator powiązany z instalacją nadal mogą umożliwiać powiązanie aktywności. Brak konta nie jest pełną anonimowością.

## 3. Funkcjonalności

1. Otworzyć mapę i dodać obserwację bez rejestracji.
2. Ograniczyć dane zgłoszenia do informacji potrzebnych do obserwacji.
3. Ograniczać zwykły ruch instalacji bez prezentowania jej identyfikatora na mapie.

### 3.1. Kto sprawdza i odrzuca

| Funkcjonalność | Aplikacja | Baza lub usługa | Mieszkaniec |
|---|---|---|---|
| Wejście bez konta | Nie wymaga logowania | Nie wymaga konta mieszkańca | Otwiera mapę bez rejestracji |
| Dane zgłoszenia | Nie wysyła danych kontaktowych | Reguły odrzucają dodatkowe pola | Nie wpisuje danych osoby |
| Identyfikator instalacji | Nie pokazuje go w szczegółach | Przechowuje powiązanie także w identyfikatorze zgłoszenia | Nie otrzymuje gwarancji anonimowości |

### 3.2. Skutki podziału

Zespół utrzymuje listę dozwolonych pól po obu stronach. Ogranicza to przypadkowe ujawnienie danych kontaktowych, lecz nie usuwa danych lokalizacji ani możliwości powiązania zgłoszeń.

## 4. Rozważane opcje

1. Zgłaszanie bez konta
2. Wprowadzenie kont mieszkańców w kolejnej wersji

## 5. Opis opcji

Pierwsza opcja odpowiada przyjętemu zakresowi i głównej ścieżce prototypu. Konta są wyłączone z MVP; ich ewentualne wprowadzenie wymaga zaprojektowania dostępu, ochrony danych i odzyskiwania dostępu. Samo konto nie przesądza o ujawnianiu danych na mapie. Nie jest to opis przeprowadzonego porównania kosztowego.


### Zgłaszanie bez konta

- Wejście bez rejestracji: tak, w przyjętej ścieżce produktu.
- Ograniczenie danych: tak, zgłoszenie nie zawiera danych kontaktowych.
- Podstawowy limit: tak, oparty na instalacji, z opisanymi ograniczeniami.

### Konta w kolejnej wersji

- Wejście bez rejestracji: nie, jeśli konto stanie się obowiązkowe.
- Ograniczenie danych: możliwe, lecz trzeba osobno ustalić zakres danych konta i widoczność na mapie.
- Podstawowy limit: możliwy według konta lub instalacji, ale nie został zaprojektowany w MVP.

## 6. Koszt opcji

Kosztu żadnej opcji nie oszacowano. Szacunek podają zespoły.

## 7. Rekomendacja

Zachować zgłaszanie bez konta w MVP. Użytkownik unika rejestracji, a zespół nie utrzymuje obsługi kont. Trudniejsza pozostaje identyfikacja autora nadużycia.

## 8. Decyzja

**Aplikacja nie wymaga konta. Zgłoszenie nie zawiera imienia, adresu poczty ani numeru telefonu.**

- Kto zdecydował: brak danych o odrębnym zatwierdzeniu tego ADR; kierunek wynika z przyjętego zakresu MVP.
- Kiedy: data przyjęcia zakresu nie jest podana w specyfikacji; data tego rekordu to 28 listopada 2026 r.
- Dlaczego: Mieszkaniec powinien szybko przekazać obserwację i sprawdzić okolicę bez rejestracji. Pierwsza wersja nie potrzebuje profilu osoby ani obsługi haseł.
- Kogo pytano, a kto nie decydował: prowadzący zatwierdził temat. Nie udokumentowano osobnego odbioru tego rekordu przez niego ani przez Anię.

Skutki: Zespół nie dodaje logowania ani danych kontaktowych do zgłoszenia. Zachowuje informację, że pozycja, czas i identyfikator instalacji nie zapewniają pełnej anonimowości.

## 9. Niezmienniki chronione przez decyzję

Odczyt i dodanie nie wymagają rejestracji; szczegóły nie ujawniają imienia ani danych kontaktowych. Sprawdzianem jest świeża sesja bez konta i kontrola pól dokumentu. Wygląd profilu można zmieniać bez naruszania tego warunku.

## 10. Kiedy zmiana wymaga nowej decyzji

Obowiązkowe logowanie, identyfikacja autora, odzyskiwanie dostępu lub wycofywanie zgłoszenia przez autora wymagają nowej decyzji Ani o zakresie i uprawnieniach.

## 11. Związek z innymi elementami

Limit i zakaz edycji określa [decyzja o wspólnym zapisie]({workspace}/decisions/SafeSpot#5).
