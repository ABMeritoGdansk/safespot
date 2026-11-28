# 4. SS-0004 · Czas ważności z obszaru

Date: 2026-11-28

## Status

Accepted

## Context

- Element: Konfiguracja obszaru i widoczność zgłoszeń
- Źródło: przyjęty zakres produktu SafeSpot 0.1 oraz kod i dowody z 28 listopada 2026 r.; [mapa źródeł]({workspace}/documentation/SafeSpot#8).
- Rekomendacja: utrzymać kierunek istniejącego zakresu pierwszej użytecznej wersji produktu (MVP) w opisanych granicach.
- Decyzja: Czas widoczności pochodzi z konfiguracji obszaru i jest zapisywany przy zgłoszeniu. Zmiana konfiguracji nie przelicza wygaśnięcia istniejących zgłoszeń.

Status Accepted i data zostały zachowane z wcześniejszego rekordu. Oznaczają utrwalenie przyjętego kierunku produktu, nie nowy osobny odbiór tego ADR ani potwierdzenie gotowości produkcyjnej. Prowadzący zatwierdził temat; źródła nie dokumentują osobnej akceptacji każdego ADR.

## 1. Potrzeba biznesowa

Mieszkaniec powinien odróżniać niedawną obserwację od starej informacji. Czas widoczności ma dać się dostosować bez publikowania nowej wersji aplikacji.

## 2. Stan obecny, stan docelowy i luka

- Stan obecny: Konfiguracja obszaru Dziki w Gdańsku określa 120 minut. Klient przy dodaniu odczytuje tę wartość i zapisuje własny czas wygaśnięcia zgłoszenia.
- Stan docelowy: Pokazywać punkt wyłącznie przed zapisanym wygaśnięciem. Późniejsza zmiana konfiguracji ma dotyczyć nowych zgłoszeń.
- Luka: Nie ma ekranu edycji obszaru. Operator zmienia dokument poza aplikacją. Wygaśnięcie nie oznacza usunięcia danych z bazy ani potwierdzenia, że zwierzę odeszło.

## 3. Funkcjonalności

1. Zapisać wygaśnięcie przy utworzeniu zgłoszenia.
2. Odczytać długość widoczności z konfiguracji.
3. Zachować wcześniejsze wygaśnięcie istniejących punktów.

### 3.1. Kto sprawdza i odrzuca

| Funkcjonalność | Aplikacja | Baza lub usługa | Mieszkaniec |
|---|---|---|---|
| Obliczenie | Łączy chwilę dodania z czasem konfiguracji | Reguły porównują wynik z konfiguracją | Nie wpisuje osobnej daty obserwacji |
| Konfiguracja | Przerywa dodanie bez poprawnej konfiguracji | Blokuje jej zmianę z klienta | Nie edytuje obszaru |
| Widoczność | Lokalnie usuwa wygasłe punkty i szczegóły | Dokument pozostaje, a edycja klienta jest zablokowana | Nie widzi punktu jako aktywnego |

### 3.2. Skutki podziału

Zespół utrzymuje obliczenie w kliencie i kontrolę reguł bazy. Zmiana konfiguracji wpływa na nowe dokumenty, a cykl lokalny usuwa wygasłe punkty niezależnie od nowych zdarzeń sieciowych.

## 4. Rozważane opcje

1. Czas z konfiguracji obszaru
2. Czas stały w kodzie aplikacji

## 5. Opis opcji

Pierwsza opcja odpowiada specyfikacji. Stała w kodzie wymagałaby wydania aplikacji do zmiany czasu i nie spełnia przyjętego warunku konfigurowalności. Sam wybór stałej nie oznacza automatycznego przeliczania starych dokumentów; takie przeliczanie byłoby osobną zmianą.


### Czas z konfiguracji

- Wygaśnięcie w dokumencie: tak, wyliczane przy dodaniu.
- Zmienny czas obszaru: tak, odczytywany dla nowego zgłoszenia.
- Stare wygaśnięcia: zachowane, bez ponownego przeliczania.

### Stała w kodzie

- Wygaśnięcie w dokumencie: możliwe, lecz obliczane ze stałej.
- Zmienny czas obszaru: nie, zmiana wymagałaby wydania klienta.
- Stare wygaśnięcia: można zachować; ich przeliczenie nie jest konieczną cechą tego wariantu.

## 6. Koszt opcji

Kosztu żadnej opcji nie oszacowano. Szacunek podają zespoły.

## 7. Rekomendacja

Zachować czas z konfiguracji. Operator może zmienić go dla nowych zgłoszeń, a zespół musi sprawdzić zgodność obliczeń, reguł i lokalnego usuwania wygasłych punktów.

## 8. Decyzja

**Czas widoczności pochodzi z konfiguracji obszaru i jest zapisywany przy zgłoszeniu. Zmiana konfiguracji nie przelicza wygaśnięcia istniejących zgłoszeń.**

- Kto zdecydował: brak danych o odrębnym zatwierdzeniu tego ADR; kierunek wynika z przyjętego zakresu MVP.
- Kiedy: data przyjęcia zakresu nie jest podana w specyfikacji; data tego rekordu to 28 listopada 2026 r.
- Dlaczego: Mieszkaniec powinien odróżniać niedawną obserwację od starej informacji. Czas widoczności ma dać się dostosować bez publikowania nowej wersji aplikacji.
- Kogo pytano, a kto nie decydował: prowadzący zatwierdził temat. Nie udokumentowano osobnego odbioru tego rekordu przez niego ani przez Anię.

Skutki: Zespół nie wpisuje czasu jako stałej w dodawaniu. Operator utrzymuje konfigurację. Klient usuwa wygasły punkt z widoku i zamyka szczegóły, bez kasowania dokumentu.

## 9. Niezmienniki chronione przez decyzję

Chwila obserwacji równa się chwili zgłoszenia. Każdy dokument zachowuje swoje wygaśnięcie. Dokładnie w chwili wygaśnięcia punkt przestaje być aktywny. Sprawdziany obejmują granicę czasu i zachowanie interfejs bez odświeżenia; test z administracyjnym czasem nie dowodzi walidacji zwykłego zapisu.

## 10. Kiedy zmiana wymaga nowej decyzji

Zmiana czasu dla istniejących zgłoszeń, osobny czas obserwacji lub czas zależny od kategorii i pory dnia wymaga decyzji Ani. Samo dostosowanie wartości dla nowych punktów mieści się w obecnym rozwiązaniu.

## 11. Związek z innymi elementami

Utworzenie dokumentu określa [decyzja o zapisie]({workspace}/decisions/SafeSpot#5).
