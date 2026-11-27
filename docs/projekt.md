# SafeSpot Gdańsk
## Aplikacja do wzajemnego ostrzegania o zaobserwowanych dzikach

### 1. Problem i odbiorcy
Mieszkańcy Gdańska, osoby spacerujące z psami i piesi potrzebują informacji o niedawnych obserwacjach dzików w swojej okolicy. Przykładowy użytkownik wychodzi wieczorem z psem i chce przed wyjściem sprawdzić, czy ktoś zgłosił obecność dzika w pobliżu. Zgłoszenie w rozmowie sąsiedzkiej może nie zawierać dokładnego miejsca ani czasu i nie daje wspólnego widoku aktualnych obserwacji.

Problemem przyjętym do projektu jest brak prostego sposobu udostępnienia innym mieszkańcom punktu i czasu własnej obserwacji. SafeSpot nie rozwiązuje problemu populacji dzików ani nie zastępuje interwencji odpowiednich służb. Dostarcza dodatkową informację przy podejmowaniu decyzji o spacerze.

Realność zjawiska potwierdza odpowiedź Prezydenta Miasta Gdańska z 4 czerwca 2025 r. na interpelację 358/25: dokument opisuje obecność dzików w mieście, zagrożenia zgłaszane przez mieszkańców oraz działania interwencyjne. To potwierdza problem lokalny. Nie stanowi badania popytu na aplikację ani dowodu jej skuteczności.
Źródło: [Urząd Miejski w Gdańsku, odpowiedź na interpelację 358/25](https://download.cloudgdansk.pl/bip-pl/download/rmg_i/2025/6151057_odp_01.pdf?2453=).

Temat SafeSpot ma zatwierdzenie prowadzącego zapisane w instrukcji projektu `AGENTS.md`. Zadanie wymagało uzyskania zgody w pierwszych 15 minutach zajęć. Projekt nie zawiera protokołu z godziną tej zgody.

### 2. Rozwiązanie i wartość
SafeSpot to natywna aplikacja Android w Kotlinie. Mieszkaniec otwiera mapę, sprawdza aktywne obserwacje, a po zobaczeniu dzika wybiera „Dodaj” i kategorię „Dzik”. Aplikacja zapisuje bieżącą lokalizację telefonu. Inni użytkownicy odczytują wspólne zgłoszenia z Cloud Firestore. Przesunięcie mapy nie zmienia punktu zgłoszenia.

Każdy punkt ma czas zgłoszenia, pomarańczowy znacznik i obszar o promieniu 50 m. Obszary tej samej kategorii łączą się. Promień jest sposobem przedstawienia sąsiedztwa obserwacji, a nie zmierzonym zasięgiem ruchu zwierzęcia. Zgłoszenie znika z aktywnego widoku po czasie określonym w konfiguracji obszaru. Dla „Dziki w Gdańsku” czas wynosi 120 minut.

Aplikacja wyraźnie wskazuje, że zgłoszenia pochodzą od społeczności i nie są zweryfikowane. Brak punktów nie potwierdza bezpieczeństwa terenu. Produkt nie oblicza bezpiecznej trasy.

### 3. Użytkownicy i przypadki użycia
| Użytkownik | Potrzeba | Przypadek użycia |
|---|---|---|
| Mieszkaniec / pieszy | Sprawdzić niedawne obserwacje | Otwiera mapę i szczegóły punktu |
| Osoba spacerująca z psem | Ostrzec sąsiadów | Dodaje punkt we własnej lokalizacji |
| Osoba zainteresowana okolicą | Otrzymać informację bez otwierania mapy | Włącza obserwację obszaru i ustawia promień |

W MVP role nie wymagają konta i nie mają odmiennych uprawnień. Obsługa konfiguracji Firebase jest czynnością operatora, bez panelu administracyjnego w aplikacji.

### 4. Wymagania i granice pierwszej wersji
| Obszar | Zachowanie i kryterium odbioru |
|---|---|
| Mapa | Gdańsk, przesuwanie i przybliżanie, widoczna granica miasta, powrót do lokalizacji telefonu |
| Odczyt | Aktywne zgłoszenia wybranej kategorii, szczegóły z czasem i współrzędnymi |
| Dodanie | Wybór „Dzik”, aktualna pozycja urządzenia, uprawnienie lokalizacji, punkt wewnątrz granicy miasta |
| Trwałość | Zapis w Firestore i odczyt po ponownym uruchomieniu |
| Aktualność | `expiresAt` wyliczony z konfiguracji; lokalne usuwanie wygasłych punktów bez ręcznego odświeżania |
| Nawigacja | Profil, Typy, Dodaj, Info i Ustawienia; ekran zasad przy pierwszym uruchomieniu |
| Odświeżenie | Pobranie z serwera w Ustawieniach; czytelny błąd sieci |
| Nadużycia | Limit zwykłego klienta 5 zgłoszeń w 60 minut, reguły tworzenia dokumentów, brak edycji i usuwania przez klienta |
| Powiadomienia | Dobrowolna obserwacja koła 200–5000 m, funkcja filtrująca nowe zgłoszenia i wysyłka FCM |
| Technologia | Kotlin, Android 7.0/API 24 lub nowszy, brak obowiązkowego konta |

Szczegółowy kontrakt i identyfikatory FR-01–FR-11 oraz NFR-01–NFR-08 opisuje `wymagania.md`. Wyniki wykonanych sprawdzeń i ich granice opisuje `weryfikacja.md`.

Poza MVP pozostają: iOS, konta użytkowników, zdjęcia i filmy w zgłoszeniu, komentarze tekstowe, inne kategorie zagrożeń, ręczne ustawienie punktu lub czasu obserwacji, śledzenie dzików, wyznaczanie tras, AI, panel moderacji, analityka publiczna oraz integracja z systemami miejskimi. Kolejne kategorie z zapowiedzi w interfejsie nie są zbudowanymi funkcjami.

### 5. Architektura
```mermaid
flowchart LR
    U[Mieszkaniec] --> A[Android: Jetpack Compose]
    A --> V[MapViewModel]
    V --> L[Uprawnienia i lokalizacja Androida]
    A --> M[MapLibre i OpenFreeMap]
    V --> R[Repozytoria danych]
    R --> F[Cloud Firestore]
    F --> C[Cloud Function: onSightingCreated]
    C --> P[Firebase Cloud Messaging]
    P --> A
```

`MapScreen` prezentuje stan i przekazuje działania do `MapViewModel`. Repozytorium zgłoszeń czyta konfigurację workspace, rezerwuje miejsce w limicie instalacji i zapisuje dokument zgłoszenia. Listener Firestore dostarcza zmiany do interfejsu. Lokalny zegar widoku usuwa wygasłe rekordy i zamyka ich szczegóły. `DeviceLocation` pobiera pozycję, kontroluje uprawnienie i odrzuca lokalizację starszą niż 30 sekund.

MapLibre Compose wyświetla kafelki OpenFreeMap Liberty. Aplikacja nie wymaga klucza Google Maps. Kontur miasta jest zasobem JSON, a klient sprawdza przynależność punktu do wielokąta. JTS łączy obszary o promieniu 50 m.

Firebase App Check używa dostawcy debug na emulatorze w wersji debug, a Play Integrity na urządzeniu. Token debug rejestruje operator w konsoli i nie umieszcza go w repozytorium.

### 6. Dane i przepływ zgłoszenia
| Kolekcja | Zawartość i rola |
|---|---|
| `workspaces` | `name`, `expirationMinutes`; konfiguracja obszaru `dziki-w-gdansku`, odczyt klienta |
| `sightings` | `id`, `workspaceId`, `category`, `latitude`, `longitude`, `observedAt`, `reportedAt`, `expiresAt`, `description` |
| `installations` | Listy `ids` i `ats` używane przez limit zgłoszeń |
| `watches` | `enabled`, token FCM, środek koła, `radiusMeters`, `updatedAt`; odczyt przez funkcję serwerową |

Czas obserwacji i zgłoszenia to jedna chwila. Użytkownik nie wprowadza daty ani tekstu, a `description` jest pustym ciągiem. Zmiana `expirationMinutes` wpływa na nowe rekordy. Istniejące zachowują wcześniejsze `expiresAt`. Zniknięcie z mapy oznacza wykluczenie z aktywnego widoku, nie automatyczne usunięcie z bazy.

Identyfikator instalacji jest losowy, lecz nie jest kontem ani uwierzytelnioną tożsamością. Zgłoszenie nie zawiera imienia, e-maila lub numeru telefonu. Współrzędne, czas, identyfikator instalacji zakodowany w ID oraz token FCM wymagają ochrony. Produkt nie deklaruje pełnej anonimowości ani braku danych mogących identyfikować urządzenie.

### 7. Zabezpieczenia i ograniczenia prototypu
Reguły Firestore blokują edycję i usuwanie zgłoszeń przez klienta oraz zapis konfiguracji workspace. Walidują pola, kategorię, czas i powiązanie z limitem. App Check stanowi kontrolę pochodzenia żądania. Nie uwierzytelnia właściciela dokumentu instalacji.

Pełna granica miasta jest kontrolowana w aplikacji. Backend kontroluje prostokąt współrzędnych obejmujący Gdańsk. Zmodyfikowany klient może próbować ominąć kontrolę wielokąta. Dokumenty `watches` i `installations` nie mają powiązania z uwierzytelnioną tożsamością, a licznik nie chroni przed wszystkimi manipulacjami timestampami. Limit jest podstawowym zabezpieczeniem prototypu. Nie stanowi gwarancji odporności na świadome nadużycie.

Wersja do publicznego wdrożenia wymaga osobnego zakresu: wiązania instalacji z uprawnieniami, walidacji granicy po stronie serwera, polityki retencji, obsługi nadużyć i eksploatacji. Te czynności nie są warunkiem przedstawienia działającego prototypu na zajęciach.

### 8. Propozycja dla klienta
Potencjalnym partnerem jest lokalna rada dzielnicy, zarządca osiedla albo społeczność mieszkańców. Proponujemy ograniczony pilotaż w jednej społeczności, podczas gdy aplikacja obsługuje punkty w całym Gdańsku. Partner pomaga dotrzeć do mieszkańców i zebrać uwagi. To propozycja współpracy, bez deklaracji zawartej umowy, finansowania lub potwierdzonej gotowości mieszkańców do płacenia.

W pilotażu należy zmierzyć udział osób, które potrafią samodzielnie odczytać i dodać zgłoszenie, liczbę rzeczywistych obserwacji, powroty do aplikacji oraz ocenę przydatności informacji przed spacerem. Pierwszym kryterium jest poprawne wykonanie zadania bez pomocy. Dopiero wyniki pozwalają ustalić dalszy zakres i model finansowania. Projekt nie przedstawia fikcyjnych wskaźników redukcji incydentów ani przychodów.

### 9. Powiązanie z poleceniem
| Punkt zadania | Rezultat |
|---|---|
| 1. Znaleźć problem | Rozdział 1: konkretny problem mieszkańców Gdańska i przykład użycia |
| 2. Zaprojektować rozwiązanie | Rozdziały 2–7 oraz szczegółowy kontrakt `wymagania.md` |
| 3. Zbudować MVP | Kod `safespot/`, instrukcja uruchomienia i wyniki `weryfikacja.md` |
| 4. Sprzedać aplikację | Prezentacja sprzedażowa, film i scenariusz wystąpienia |

Prezentację na zajęciach wygłasza zespół. Materiały do wystąpienia nie stanowią dowodu, że wystąpienie już się odbyło.
