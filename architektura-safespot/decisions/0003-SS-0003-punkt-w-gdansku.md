# 3. SS-0003 · Punkt w miejscu urządzenia

Date: 2026-11-28

## Status

Accepted

## Context

- Element: Dodanie obserwacji i granica Gdańska
- Źródło: przyjęty zakres produktu SafeSpot 0.1 oraz kod i dowody z 28 listopada 2026 r.; [mapa źródeł]({workspace}/documentation/SafeSpot#8).
- Rekomendacja: utrzymać kierunek istniejącego zakresu pierwszej użytecznej wersji produktu (MVP) w opisanych granicach.
- Decyzja: Zgłoszenie używa bieżącej lokalizacji urządzenia. Mieszkaniec nie przesuwa punktu, a aplikacja odrzuca pozycję poza wielokątem Gdańska.

Status Accepted i data zostały zachowane z wcześniejszego rekordu. Oznaczają utrwalenie przyjętego kierunku produktu, nie nowy osobny odbiór tego ADR ani potwierdzenie gotowości produkcyjnej. Prowadzący zatwierdził temat; źródła nie dokumentują osobnej akceptacji każdego ADR.

## 1. Potrzeba biznesowa

Obserwacja ma wskazywać bieżące miejsce urządzenia w Gdańsku. Nie ma służyć do oznaczania dowolnych miejsc lub zdarzeń z wcześniejszych spacerów.

## 2. Stan obecny, stan docelowy i luka

- Stan obecny: Klient pobiera świeżą pozycję i sprawdza wielokąt miasta. Reguły bazy sprawdzają jedynie prostokąt współrzędnych.
- Stan docelowy: W zwykłej ścieżce zapisywać pozycję urządzenia wewnątrz granicy miasta. Przesunięcie kamery nie zmienia punktu.
- Luka: Backend nie potwierdza źródła współrzędnych ani przynależności do pełnego wielokąta. Zmodyfikowany klient może próbować ominąć lokalną kontrolę.

## 3. Funkcjonalności

1. Uzyskać zgodę i świeżą pozycję przy dodaniu.
2. Oddzielić pozycję zgłoszenia od przesuwania mapy.
3. Odrzucić punkt poza obsługiwanym miastem.

### 3.1. Kto sprawdza i odrzuca

| Funkcjonalność | Aplikacja | Baza lub usługa | Mieszkaniec |
|---|---|---|---|
| Pozycja | Sprawdza zgodę i świeżość lokalizacji | Nie poświadcza rzeczywistego miejsca telefonu | Udziela zgody lub otrzymuje komunikat |
| Widok mapy | Nie używa środka kamery jako zgłoszenia | Przechowuje przesłane współrzędne | Nie przesuwa punktu palcem |
| Granica | Sprawdza wielokąt miasta | Sprawdza prostokąt współrzędnych | Otrzymuje odmowę poza obszarem |

### 3.2. Skutki podziału

Pełna granica jest kontrolą klienta. Serwerowa kontrola prostokąta stanowi dodatkowy, słabszy warunek. Zespół utrzymuje oba mechanizmy i jawnie opisuje różnicę zamiast uznawać je za równoważne.

## 4. Rozważane opcje

1. Pozycja urządzenia i lokalna granica miasta
2. Punkt wybierany ręcznie na mapie

## 5. Opis opcji

Pierwsza opcja jest przyjęta w zakresie MVP. Ręczne wskazywanie punktu jest z niego wyłączone. Kontrola wybranego ręcznie punktu byłaby technicznie możliwa, lecz zmieniałaby znaczenie zgłoszenia i nie została przyjęta. Żadna z opcji sama nie uwierzytelnia miejsca zwierzęcia.


### Pozycja urządzenia

- Zgoda i świeżość: tak, kontrolowane przed zapisem.
- Brak przesuwania punktu: tak, kamera nie wybiera miejsca zgłoszenia.
- Granica: wielokąt w kliencie i prostokąt w bazie, z jawną różnicą.

### Ręcznie wybrany punkt

- Zgoda i świeżość: punkt nie musiałby pochodzić z urządzenia; nie spełnia przyjętego warunku.
- Brak przesuwania punktu: nie, wariant zakłada ręczny wybór.
- Granica: można ją sprawdzać także dla wskazanego punktu, ale wariant jest poza zakresem.

## 6. Koszt opcji

Kosztu żadnej opcji nie oszacowano. Szacunek podają zespoły.

## 7. Rekomendacja

Zachować bieżącą pozycję i zakaz ręcznego przesuwania. Ułatwia to rozumienie źródła punktu, ale wymaga dostępu do lokalizacji i nie zastępuje weryfikacji prawdziwości obserwacji.

## 8. Decyzja

**Zgłoszenie używa bieżącej lokalizacji urządzenia. Mieszkaniec nie przesuwa punktu, a aplikacja odrzuca pozycję poza wielokątem Gdańska.**

- Kto zdecydował: brak danych o odrębnym zatwierdzeniu tego ADR; kierunek wynika z przyjętego zakresu MVP.
- Kiedy: data przyjęcia zakresu nie jest podana w specyfikacji; data tego rekordu to 28 listopada 2026 r.
- Dlaczego: Obserwacja ma wskazywać bieżące miejsce urządzenia w Gdańsku. Nie ma służyć do oznaczania dowolnych miejsc lub zdarzeń z wcześniejszych spacerów.
- Kogo pytano, a kto nie decydował: prowadzący zatwierdził temat. Nie udokumentowano osobnego odbioru tego rekordu przez niego ani przez Anię.

Skutki: Zespół zachowuje kontrolę zgody, świeżości i wielokąta przed wysyłką. Nie przedstawia prostokąta bazy jako pełnej granicy miasta. Brak lokalizacji zatrzymuje dodanie zamiast użycia dowolnej starej pozycji.

## 9. Niezmienniki chronione przez decyzję

Przesunięcie mapy nie zmienia punktu, brak zgody blokuje zapis, a lokalna kontrola odrzuca punkt poza miastem. Sprawdziany obejmują te przypadki oddzielnie. Dokładność odczytu urządzenia nie jest gwarancją rzeczywistego miejsca dzika.

## 10. Kiedy zmiana wymaga nowej decyzji

Ręczne ustawianie punktu, inny obszar zgłaszania lub pełna serwerowa walidacja granicy wymagają decyzji Ani. Wdrożenie dodatkowej ochrony nie wynika z samej redakcji modelu.

## 11. Związek z innymi elementami

Dalszy zapis określa [decyzja o wspólnej bazie]({workspace}/decisions/SafeSpot#5).
