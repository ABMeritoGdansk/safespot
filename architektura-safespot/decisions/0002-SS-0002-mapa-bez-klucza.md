# 2. SS-0002 · Mapa bez klucza

Date: 2026-11-28

## Status

Accepted

## Context

- Element: Aplikacja Android i OpenFreeMap
- Źródło: przyjęty zakres produktu SafeSpot 0.1 oraz kod i dowody z 28 listopada 2026 r.; [mapa źródeł]({workspace}/documentation/SafeSpot#8).
- Rekomendacja: utrzymać kierunek istniejącego zakresu pierwszej użytecznej wersji produktu (MVP) w opisanych granicach.
- Decyzja: Mapa korzysta z publicznych kafelków OpenFreeMap. Aplikacja nie wymaga klucza mapy.

Status Accepted i data zostały zachowane z wcześniejszego rekordu. Oznaczają utrwalenie przyjętego kierunku produktu, nie nowy osobny odbiór tego ADR ani potwierdzenie gotowości produkcyjnej. Prowadzący zatwierdził temat; źródła nie dokumentują osobnej akceptacji każdego ADR.

## 1. Potrzeba biznesowa

Mieszkaniec potrzebuje mapy okolicy z miejscem obserwacji. Uruchomienie prototypu nie powinno wymagać konfigurowania klucza dostawcy mapy.

## 2. Stan obecny, stan docelowy i luka

- Stan obecny: Prototyp korzysta z MapLibre i publicznego stylu Liberty usługi OpenFreeMap, bez klucza Google Maps.
- Stan docelowy: Zachować przesuwanie, przybliżanie, granicę miasta i odróżnienie niedostępnego podkładu od braku obserwacji.
- Luka: Dostępność podkładu zależy od zewnętrznej usługi i sieci. Osobnego testu błędu pierwszego pobrania stylu jeszcze nie wykonano.

## 3. Funkcjonalności

1. Przedstawić mapę Gdańska i pozycje obserwacji.
2. Pokazać obsługiwany obszar na podstawie lokalnej granicy.
3. Poinformować o problemie mapy bez sugerowania, że w okolicy nie ma dzików.

### 3.1. Kto sprawdza i odrzuca

| Funkcjonalność | Aplikacja | Baza lub usługa | Mieszkaniec |
|---|---|---|---|
| Podkład | Pobiera i wyświetla styl oraz kafelki | Usługa mapy zwraca dane lub błąd | Może przesuwać i przybliżać widok |
| Obserwacje | Łączy punkty z danymi bazy | Baza dostarcza zgłoszenia niezależnie od kafelków | Widzi niezweryfikowane obserwacje |
| Awaria mapy | Obsługuje zdarzenia błędu ładowania | Dostawca nie potwierdza bezpieczeństwa okolicy | Ma rozpoznać brak podkładu |

### 3.2. Skutki podziału

Źródło podkładu jest oddzielone od zgłoszeń. Zespół utrzymuje obsługę błędów i oznaczenia pochodzenia mapy. Publiczny dostęp nie stanowi gwarancji dostępności ani zerowych kosztów całej aplikacji.

## 4. Rozważane opcje

1. Publiczne kafelki OpenFreeMap bez klucza
2. Dostawca mapy wymagający klucza

## 5. Opis opcji

Pierwsza opcja jest przyjęta w specyfikacji i kodzie. Druga jest porównaniem analitycznym, nie zatwierdzonym projektem zamiany. Jej warunki, funkcje i rozliczenia należałoby sprawdzić. Obie wymagają obsługi awarii i oddzielnego przechowywania obserwacji.


### Publiczne kafelki bez klucza

- Mapa miasta: tak, działa przez publiczny styl i kafelki.
- Granica i obserwacje: tak, pochodzą z aplikacji i bazy, nie z dostawcy kafelków.
- Obsługa awarii: wymagana w kliencie; osobny test pierwszego błędu pozostaje otwarty.

### Dostawca wymagający klucza

- Mapa miasta: zależy od wybranej oferty i konfiguracji, nie przyjęto takiego wariantu.
- Granica i obserwacje: nadal mogą być nakładane przez aplikację.
- Obsługa awarii: nadal jest potrzebna; klucz nie usuwa zależności od sieci.

## 6. Koszt opcji

Kosztu żadnej opcji nie oszacowano. Szacunek podają zespoły.

## 7. Rekomendacja

Pozostać przy obecnym podkładzie w MVP. Zespół nie zarządza kluczem mapy, ale nadal zależy od sieci i warunków zewnętrznej usługi.

## 8. Decyzja

**Mapa korzysta z publicznych kafelków OpenFreeMap. Aplikacja nie wymaga klucza mapy.**

- Kto zdecydował: brak danych o odrębnym zatwierdzeniu tego ADR; kierunek wynika z przyjętego zakresu MVP.
- Kiedy: data przyjęcia zakresu nie jest podana w specyfikacji; data tego rekordu to 28 listopada 2026 r.
- Dlaczego: Mieszkaniec potrzebuje mapy okolicy z miejscem obserwacji. Uruchomienie prototypu nie powinno wymagać konfigurowania klucza dostawcy mapy.
- Kogo pytano, a kto nie decydował: prowadzący zatwierdził temat. Nie udokumentowano osobnego odbioru tego rekordu przez niego ani przez Anię.

Skutki: Zespół zachowuje MapLibre, konfigurację stylu i atrybucję OpenFreeMap oraz OpenStreetMap. Osobno sprawdza błąd podkładu i błąd bazy. Nie deklaruje umowy o dostępności, której nie udokumentowano.

## 9. Niezmienniki chronione przez decyzję

Mapa nie wymaga klucza dostawcy; punkty pochodzą z bazy zgłoszeń. Sprawdzianem jest uruchomienie z właściwą konfiguracją Firebase i bez klucza mapy. Zmiana stylu nie może ukrywać zastrzeżeń ani pochodzenia danych.

## 10. Kiedy zmiana wymaga nowej decyzji

Zmiana dostawcy, warunków użycia, wymaganie klucza lub dodatkowych gwarancji dostępności wymaga decyzji Ani. Taka decyzja powinna uwzględnić rzeczywiste warunki i koszty.

## 11. Związek z innymi elementami

Granica zgłaszania pozostaje w [decyzji o lokalizacji]({workspace}/decisions/SafeSpot#3).
