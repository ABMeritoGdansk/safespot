# SafeSpot Gdańsk — wymagania pierwszej wersji

Wersja 0.1, prototyp na przedmiot Projektowanie systemów informatycznych.

Platforma: natywna aplikacja Android, język Kotlin. Obszar zgłoszeń: granica administracyjna Gdańska. Mapa: MapLibre Compose i kafelki OpenFreeMap Liberty, bez klucza Google Maps.

## 1. Cel produktu

Mieszkańcy mogą udostępniać i odczytywać niedawne obserwacje dzików na wspólnej mapie. Zgłoszenia są niezweryfikowanymi obserwacjami społeczności. Aplikacja nie śledzi zwierząt ani nie gwarantuje bezpieczeństwa. Pusta mapa nie oznacza braku dzików.

![Kontekst SafeSpot — mieszkańcy i usługi zewnętrzne](../architektura-safespot/diagramy/SS-Kontekst.png)

Diagram przedstawia odpowiedzialności i zależności. Nie stanowi dowodu działania powiadomień na telefonie.

## 2. Użytkownicy

- Mieszkańcy Gdańska.
- Osoby spacerujące z psami i spędzające czas na zewnątrz.
- Pozostali piesi w mieście.

Charakterystyki odbiorców i hipotezy wartości opisano w [personach SafeSpot](persony.md): P-01 sprawdza okolicę, P-02 dodaje obserwację, P-03 pomaga zaprosić mieszkańców i nie jest płatnikiem, P-04 prowadzi grę na zaproszenie. Są to hipotezy projektowe, nie wyniki badań. Persony opisują też decyzje rundy po inwestorze. Te decyzje nie są częścią wymagań pierwszej wersji poniżej.

Pierwsza wersja nie wymaga rejestracji. Brak konta nie oznacza pełnej anonimowości: zgłoszenia zawierają czas, współrzędne i identyfikator powiązany z instalacją.

## 3. Wymagania funkcjonalne

Wszystkie wymagania FR-01–FR-11 mają priorytet **wymagane**. Kryteria opisują oczekiwane zachowanie, a nie listę zaliczonych testów. Wyniki i ograniczenia sprawdzeń zawiera [weryfikacja prototypu](weryfikacja.md).

### FR-01 — Wyświetlanie mapy

Aplikacja wyświetla mapę OpenFreeMap skupioną na Gdańsku. Granica miasta wyznacza obsługiwany obszar zgłoszeń.

Kryteria odbioru:

- Przy pierwszym uruchomieniu mapa otwiera się po przejściu z ekranu zasad. Kolejne uruchomienia otwierają mapę bezpośrednio.
- Mapę można przesuwać i przybliżać; obsługiwany obszar jest widoczny.
- Błąd ładowania mapy powoduje zrozumiały komunikat.
- Po udzieleniu zgody na lokalizację kamera pokazuje pozycję telefonu. Przycisk „Moja lokalizacja” pozwala do niej wrócić.
- Bez zgody mapa pokazuje Gdańsk. Jej odczyt jest dostępny, ale dodanie zgłoszenia wymaga lokalizacji.

### FR-02 — Wyświetlanie aktywnych zgłoszeń

Mapa pokazuje aktywne zgłoszenia kategorii wybranych w „Moich typach zgłoszeń”.

Kryteria odbioru:

- Dzik jest domyślnie wybraną kategorią. Jej punkt i obszar mają kolor pomarańczowy.
- Wyłączenie kategorii ukrywa jej punkty bez usuwania danych z bazy.
- Każde zgłoszenie ma obszar o promieniu 50 m. Nakładające się obszary tej samej kategorii łączą się bez ciemniejszego wypełnienia na przecięciu.
- Wybór punktu otwiera szczegóły.
- Wygasłe zgłoszenia nie są aktywne. Pusta mapa nie sugeruje bezpieczeństwa.

### FR-03 — Szczegóły zgłoszenia

Użytkownik może odczytać kategorię, współrzędne i czas zgłoszenia oraz informację o niezweryfikowanym charakterze obserwacji. Model przewiduje opcjonalny opis, lecz w tej wersji pozostaje on pusty. Interfejs nie umożliwia wpisania komentarza. Pokazuje tylko czas zgłoszenia, bez osobnego czasu obserwacji podawanego przez użytkownika.

### FR-04 — Dodanie obserwacji

Użytkownik otwiera „Dodaj” pośrodku dolnego paska, wybiera kategorię „Dzik” i zatwierdza dodanie.

Kryteria odbioru:

- Zapis dotyczy aktualnej lokalizacji urządzenia widocznej na mapie. Przesuwanie mapy nie zmienia punktu zgłoszenia.
- Użytkownik nie ustawia ręcznie punktu ani czasu i nie wpisuje komentarza.
- Zgoda na lokalizację i aktualna pozycja są wymagane przy zapisie.
- Klient akceptuje wyłącznie punkty w wielokącie granicy Gdańska i sprawdza wymagane dane.
- observedAt i reportedAt oznaczają chwilę zgłoszenia.
- Udane zgłoszenie jest zapisane w Firestore i pojawia się na mapie. Niepowodzenie ma czytelny komunikat.

![Przebieg dodania zgłoszenia](../architektura-safespot/diagramy/SS-Zapis.png)

Potwierdzenie dla mieszkańca następuje po zapisie zgłoszenia. Rezerwacja limitu i utworzenie zgłoszenia są osobnymi operacjami. Nieudany zapis może pozostawić rezerwację w limicie; ponowne dodanie nie jest operacją gwarantującą brak duplikatu.

### FR-05 — Wygaśnięcie zgłoszenia

Punkt jest aktywny, dopóki expiresAt leży w przyszłości. Termin powstaje przez dodanie expirationMinutes z konfiguracji obszaru do chwili zgłoszenia. Dla „Dziki w Gdańsku” jest to 120 minut.

Kryteria odbioru:

- Termin jest zapisany przy utworzeniu zgłoszenia i wynika z bieżącej konfiguracji obszaru.
- Zmiana konfiguracji dotyczy nowych punktów. Nie zmienia expiresAt istniejących zgłoszeń.
- Po wygaśnięciu punkt znika z aktywnego widoku, także bez ręcznego odświeżenia.
- Użytkownik nie może podać obserwacji z przeszłości ani przyszłości.
- Czas widoczności można zmienić w konfiguracji bez przebudowy modelu danych.

```mermaid
flowchart TD
    A[Zgłoszenie z bazy] --> B{Wybrana kategoria?}
    B -- Nie --> C[Ukryte przez filtr]
    B -- Tak --> D{expiresAt jest w przyszłości?}
    D -- Tak --> E[Punkt aktywny na mapie]
    D -- Nie --> F[Punkt poza aktywnym widokiem]
    E --> G[Lokalna kontrola czasu]
    G --> D
```

Filtr i wygaśnięcie dotyczą widoczności. Nie oznaczają automatycznego usunięcia dokumentu z bazy. Promień 50 m służy prezentacji okolicy obserwacji, a nie wyznaczeniu bezpiecznego dystansu.

### FR-06 — Odświeżenie danych

Ustawienia, ostatnia pozycja dolnego paska, umożliwiają pobranie aktualnych zgłoszeń z serwera bez restartowania aplikacji. Nowe punkty mogą pojawić się po odświeżeniu. Błąd sieci powoduje komunikat bez awarii aplikacji.

### FR-07 — Kategoria zgłoszenia

Każde zgłoszenie zawiera identyfikator kategorii WILD_BOAR. Użytkownik wybiera „Dzik” przed dodaniem. Znacznik i obszar są pomarańczowe. Przy kategorii i w „Moich typach zgłoszeń” znajduje się zapowiedź kolejnych kategorii i kontakt safe.spot.poland@gmail.com. Zapowiedź nie oznacza wdrożenia tych funkcji. Pole description jest pustym tekstem.

### FR-08 — Podstawowa ochrona przed nadużyciami

Klient bez konta może odczytać zgłoszenia i utworzyć poprawny dokument. Nie może aktualizować ani usuwać zgłoszeń ani zapisywać konfiguracji obszaru.

Reguły Firestore sprawdzają strukturę SightingReport, obszar „Dziki w Gdańsku”, kategorię WILD_BOAR i dozwolone pola. Dokument nie zawiera imienia, adresu e-mail ani telefonu.

Kryteria odbioru:

- Poprawne zgłoszenie jest przyjmowane, a dokument o niepoprawnej strukturze odrzucany.
- Szósta próba tej samej instalacji w ciągu 60 minut jest odrzucana z czytelnym komunikatem.
- Klient nie może edytować ani usuwać istniejącego zgłoszenia.

Identyfikator instalacji jest generowany na urządzeniu i używany do limitu. Nie jest kontem ani uwierzytelnioną tożsamością i nie pojawia się w szczegółach punktu. App Check jest wymuszony dla Firestore, ale nie zastępuje uwierzytelnienia właściciela instalacji. Reguły nie używają request.app, którego nie ma w języku reguł Firestore.

Ograniczenia prototypu: pełny wielokąt miasta sprawdza klient, a backend prostokąt współrzędnych. Licznik i identyfikator instalacji nie zapewniają odporności na wszystkie manipulacje zmodyfikowanego klienta. Limit nie jest gwarancją ochrony przed świadomymi nadużyciami.

### FR-09 — Dolny pasek nawigacji

Kolejność pozycji: Profil, Moje typy zgłoszeń, Dodaj, Info, Ustawienia.

- Profil informuje o braku konta i braku imienia, e-maila oraz telefonu w zgłoszeniu. Pokazuje obszar „Dziki w Gdańsku” i ustawienia obserwacji z FR-11.
- Moje typy zgłoszeń, po lewej stronie Dodaj, określają kategorie widoczne na mapie.
- Dodaj ma postać środkowego okręgu z plusem i otwiera formularz FR-04.
- Info, po prawej stronie Dodaj, ponownie otwiera zasady bez zmiany zapamiętanego stanu pierwszego uruchomienia.
- Ustawienia zawierają odświeżenie z FR-06.

### FR-10 — Ekran pierwszego uruchomienia

Ekran zasad pojawia się tylko przy pierwszym otwarciu aplikacji. Później mapa otwiera się bezpośrednio, a zasady są dostępne z Info.

Kryteria odbioru:

- Ekran zawiera pomarańczową twarz dzika z uszami, oczami, ryjem i kłami, w kolorze znaczników kategorii.
- Pod nazwą widnieje „Zgłoś obecność dzików w Gdańsku”.
- Treść wyjaśnia wzajemne ostrzeganie, prosi o rozsądne użycie i zgłaszanie rzeczywistych obserwacji.
- Wyjaśnia pozycję urządzenia, obszar 50 m i widoczność przez dwie godziny.
- Informuje o niezweryfikowanych zgłoszeniach i o tym, że pusta mapa nie potwierdza bezpieczeństwa.
- Przejście do mapy jest zapamiętane. Wizyta przez Info nie resetuje tej decyzji.

### FR-11 — Powiadomienia dla obserwowanego obszaru

Profil zawiera domyślnie wyłączony przełącznik obserwacji. Po włączeniu użytkownik widzi mapę i suwak promienia 200–5000 m. Środek koła pochodzi z pozycji telefonu w Gdańsku i pozostaje stały, dopóki użytkownik nie przeniesie go przyciskiem do aktualnej lokalizacji.

Kryteria odbioru:

- Włączenie prosi o brakujące uprawnienie lokalizacji i o powiadomienia na Androidzie 13 lub nowszym.
- Mapa pokazuje koło; suwak zmienia wyłącznie promień.
- Przy wyłączonej obserwacji zgłoszenie nie powoduje wysyłki do tej instalacji.
- Przy włączonej obserwacji nowe zgłoszenie wewnątrz koła uruchamia wysyłkę. Punkt poza kołem nie powoduje wysyłki.
- Autor nie otrzymuje powiadomienia o własnym zgłoszeniu.
- Oczekiwane jest dostarczenie powiadomienia także przy zamkniętej aplikacji.

![Dobór odbiorców i wysyłka powiadomienia](../architektura-safespot/diagramy/SS-Powiadomienie.png)

Obserwacja jest zapisana w watches, po jednym dokumencie na instalację. Klienci nie odczytują tych dokumentów. Funkcja onSightingCreated w europe-central2 odczytuje włączone obserwacje przez Admin SDK i zleca wysyłkę przez Firebase Cloud Messaging. Zlecenie wysyłki nie jest potwierdzeniem odbioru. Dostarczenie na fizyczny telefon, w tym pracę w tle, trzeba jeszcze sprawdzić.

## 4. Wymagania jakościowe

| ID | Wymaganie |
| --- | --- |
| NFR-01 | Natywna aplikacja Android w Kotlinie. |
| NFR-02 | Prosty i zrozumiały interfejs. |
| NFR-03 | Podstawowa walidacja danych wejściowych. |
| NFR-04 | Obsługa błędów sieci bez awarii aplikacji. |
| NFR-05 | Brak obowiązkowego konta. |
| NFR-06 | Mapa centruje się na pozycji po zgodzie użytkownika. Dodanie wymaga uprawnienia i aktualnej pozycji. |
| NFR-07 | Zgłoszenia w Cloud Firestore, po jednym dokumencie; odczyt i tworzenie poprawnych dokumentów bez konta. |
| NFR-08 | Reguły Firestore, App Check i podstawowy limit 5 zgłoszeń na instalację w 60 minut. |

![Komponenty realizujące wymagania](../architektura-safespot/diagramy/SS-Kontenery.png)

Aplikacja realizuje interfejs, lokalną walidację i odczyt danych. Firestore przechowuje wspólne zgłoszenia i egzekwuje reguły dostępu. Funkcja powiadomień dobiera odbiorców. Szczegóły odpowiedzialności i decyzje znajdują się w [dokumentacji architektury](../architektura-safespot/docs/01-kontekst.md).

## 5. Minimalny model danych

| Encja | Pole | Typ | Wymagane |
| --- | --- | --- | --- |
| Workspace | id | String | Tak |
| Workspace | name | String | Tak |
| Workspace | expirationMinutes | Integer | Tak |
| SightingReport | id | String | Tak |
| SightingReport | workspaceId | String | Tak |
| SightingReport | category | String | Tak |
| SightingReport | latitude, longitude | Double | Tak |
| SightingReport | observedAt, reportedAt, expiresAt | Timestamp | Tak |
| SightingReport | description | String | Nie; w MVP pusty tekst |

```mermaid
erDiagram
    WORKSPACE ||--o{ SIGHTING_REPORT : zawiera
    WORKSPACE {
        string id PK
        string name
        int expirationMinutes
    }
    SIGHTING_REPORT {
        string id PK
        string workspaceId FK
        string category
        double latitude
        double longitude
        timestamp observedAt
        timestamp reportedAt
        timestamp expiresAt
        string description
    }
```

Relacja jest logiczna: workspaceId wskazuje dokument obszaru, a nie klucz obcy egzekwowany przez relacyjną bazę. Pierwszy obszar ma identyfikator dziki-w-gdansku i nazwę „Dziki w Gdańsku”. Identyfikator dokumentu zgłoszenia jest równy jego polu id. Odczyt aktywnych zgłoszeń uwzględnia obszar i przyszły expiresAt.

Kolekcja installations zawiera listy ids i ats dla limitu. Kolekcja watches zawiera enabled, token FCM, latitude, longitude, radiusMeters i updatedAt. Token i współrzędne wymagają ochrony.

Obszar obejmuje wszystkie 35 dzielnic według [podziału administracyjnego Gdańska](https://www.gdansk.pl/urzad-miejski/podzial-administracyjny-gdanska,a,647), stan na 31 grudnia 2023 r.:

Aniołki, Brętowo, Brzeźno, Chełm, Jasień, Kokoszki, Krakowiec-Górki Zachodnie, Letnica, Matarnia, Młyniska, Nowy Port, Oliwa, Olszynka, Orunia Górna-Gdańsk Południe, Orunia-Św. Wojciech-Lipce, Osowa, Piecki-Migowo, Przeróbka, Przymorze Małe, Przymorze Wielkie, Rudniki, Siedlce, Stogi, Strzyża, Suchanino, Śródmieście, Ujeścisko-Łostowice, VII Dwór, Wrzeszcz Dolny, Wrzeszcz Górny, Wyspa Sobieszewska, Wzgórze Mickiewicza, Zaspa Młyniec, Zaspa Rozstaje, Żabianka-Wejhera-Jelitkowo-Tysiąclecia.

## 6. Funkcje poza pierwszą wersją

- Konta i profile społecznościowe.
- Przesyłanie zdjęć i filmów oraz komentarze tekstowe.
- Wyznaczanie tras i rozpoznawanie zwierząt przez AI.
- Śledzenie przemieszczania się zwierząt.
- Integracje z systemami administracji miejskiej.
- Publiczna analityka i panel moderacji.
- Zarządzanie obszarami w interfejsie aplikacji.
- Ręczne podawanie czasu obserwacji.
- Obsługa iOS.

## 7. Kryteria powodzenia MVP

1. Uruchomienie na Androidzie lub emulatorze.
2. Przeglądanie mapy Gdańska.
3. Dodanie poprawnej obserwacji dzika.
4. Trwały zapis i odczyt w innej sesji aplikacji.
5. Odczyt szczegółów zgłoszenia.
6. Wykluczanie wygasłych punktów z aktywnego widoku.
7. Obsługa błędnych danych i braku sieci bez awarii.
8. Odrzucenie szóstej próby w ciągu 60 minut bez awarii.

Lista określa warunki odbioru. Stan ich sprawdzenia i osobne ograniczenia push opisuje [weryfikacja](weryfikacja.md).

## 8. Ryzyka i założenia

| Ryzyko | Ograniczenie w prototypie |
| --- | --- |
| Fałszywe zgłoszenia | Podstawowy limit, App Check i reguły tworzenia; brak gwarancji odporności na zmodyfikowanego klienta. |
| Nieaktualna obserwacja | Ograniczona czasowo widoczność. |
| Fałszywe poczucie bezpieczeństwa | Informacja o braku weryfikacji i znaczeniu pustej mapy. |
| Mała aktywność społeczności | Wąski zakres pilotażu; przydatność i powroty wymagają pomiaru. |
| Zależność od mapy | MapLibre i publiczne kafelki OpenFreeMap bez klucza API. |
| Ograniczony czas realizacji | Stały zakres MVP, rozwój opisany osobno. |

## 9. Kierunki dalszego rozwoju

Poza obecnym zakresem rozważane są dodatkowe kategorie, zdjęcia, potwierdzanie obserwacji i moderacja. Kolejnym możliwym etapem są opcjonalne konta, zagregowane trendy i integracje miejskie. Nie są to zbudowane funkcje ani zobowiązanie do ich realizacji. Filtr kategorii opisany w FR-02 i FR-09 jest już częścią MVP.

## 10. Decyzje produktowe

Zakres wersji 0.1 opisano powyżej. [Rejestr ADR](../architektura-safespot/docs/07-decyzje.md) zawiera uzasadnienia i statusy decyzji architektonicznych. Kryteria wymagań nie zastępują dowodów testów ani zatwierdzenia gotowości do publicznego wdrożenia.
