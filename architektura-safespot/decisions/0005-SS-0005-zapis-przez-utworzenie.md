# 5. SS-0005 · Wspólny zapis bez edycji zgłoszenia

Date: 2026-11-28

## Status

Accepted

## Context

- Element: Zapis zgłoszeń i baza wspólna
- Źródło: przyjęty zakres produktu SafeSpot 0.1 oraz kod i dowody z 28 listopada 2026 r.; [mapa źródeł]({workspace}/documentation/SafeSpot#8).
- Rekomendacja: utrzymać kierunek istniejącego zakresu pierwszej użytecznej wersji produktu (MVP) w opisanych granicach.
- Decyzja: Zgłoszenie powstaje we wspólnej bazie jako nowy dokument. Klient go nie edytuje i nie usuwa; zwykłą instalację obowiązuje podstawowy limit pięciu zgłoszeń na godzinę, a usługę bazy kontrola App Check.

Status Accepted i data zostały zachowane z wcześniejszego rekordu. Oznaczają utrwalenie przyjętego kierunku produktu, nie nowy osobny odbiór tego ADR ani potwierdzenie gotowości produkcyjnej. Prowadzący zatwierdził temat; źródła nie dokumentują osobnej akceptacji każdego ADR.

## 1. Potrzeba biznesowa

Obserwacja ma być dostępna innym mieszkańcom i po ponownym uruchomieniu. Zwykły klient nie ma zmieniać ani usuwać wspólnych zgłoszeń i powinien mieć podstawowy limit ruchu.

## 2. Stan obecny, stan docelowy i luka

- Stan obecny: Repozytorium rezerwuje miejsce w liczniku w transakcji, a następnie osobno tworzy zgłoszenie. Reguły ograniczają pola i operacje klienta. App Check jest wymuszony na Firestore.
- Stan docelowy: Zachować wspólne zgłoszenia tylko do tworzenia, podstawowy limit pięciu na godzinę i kontrolę żądań aplikacji.
- Luka: Oba zapisy nie są jedną transakcją. Po nieudanym utworzeniu rezerwacja może pozostać. Identyfikator instalacji i czasy licznika nie zapewniają pełnej odporności na zmodyfikowanego klienta.

## 3. Funkcjonalności

1. Udostępnić zapis w jednej współdzielonej bazie.
2. Zablokować edycję i usunięcie z klienta.
3. Ograniczyć zwykłą instalację do pięciu zgłoszeń w godzinie i kontrolować żądanie do usługi.

### 3.1. Kto sprawdza i odrzuca

| Funkcjonalność | Aplikacja | Baza lub usługa | Mieszkaniec |
|---|---|---|---|
| Wspólny zapis | Odczytuje konfigurację, rezerwuje limit, tworzy dokument | Potwierdza osobne operacje | Dostaje sukces po utworzeniu zgłoszenia |
| Zmiana dokumentu | Nie oferuje edycji ani kasowania | Reguły odrzucają te operacje klienta | Nie sprostuje punktu w MVP |
| Limit i pochodzenie | Liczy ruch instalacji i uzyskuje token kontroli | Reguły sprawdzają licznik; usługa wymusza App Check | Dostaje komunikat odmowy zwykłej szóstej próby |

### 3.2. Skutki podziału

Zespół utrzymuje wczesną kontrolę klienta, reguły dokumentów i konfigurację usługi jako odrębne warstwy. App Check kontroluje żądanie, ale nie potwierdza właściciela instalacji. Reinstalacja lub modyfikacja klienta nie są traktowane jak uwierzytelniona tożsamość.

## 4. Rozważane opcje

1. Wspólna baza i tworzenie bez edycji klienta
2. Zgłoszenia przechowywane tylko na urządzeniu

## 5. Opis opcji

Pierwsza opcja jest przyjęta w zakresie produktu. Pamięć tylko lokalna nie udostępnia obserwacji innym sesjom. To porównanie wynikające z wymagania współdzielenia, a nie udokumentowana osobna propozycja właścicielki. Zapis tylko lokalny nie realizowałby tego celu.


### Wspólna baza bez edycji klienta

- Współdzielenie: tak, wiele sesji odczytuje tę samą bazę.
- Zakaz edycji i kasowania: egzekwują go reguły klienta.
- Limit i kontrola żądania: obecne jako podstawowe zabezpieczenia z opisanymi lukami.

### Dane tylko na urządzeniu

- Współdzielenie: nie, inna instalacja nie ma wspólnego zapisu.
- Zakaz edycji i kasowania wspólnego dokumentu: nie dotyczy, bo wspólny dokument nie powstaje.
- Limit i kontrola żądania do wspólnej usługi: nie realizuje celu; lokalny limit byłby odrębną, słabszą kontrolą.

## 6. Koszt opcji

Kosztu żadnej opcji nie oszacowano. Szacunek podają zespoły.

## 7. Rekomendacja

Zachować wspólny zapis i zablokowane zmiany klienta. Umożliwia to wspólne odczytanie mapy, ale komplikuje sprostowanie pomyłki i obsługę przerwanego dodania.

## 8. Decyzja

**Zgłoszenie powstaje we wspólnej bazie jako nowy dokument. Klient go nie edytuje i nie usuwa; zwykłą instalację obowiązuje podstawowy limit pięciu zgłoszeń na godzinę, a usługę bazy kontrola App Check.**

- Kto zdecydował: brak danych o odrębnym zatwierdzeniu tego ADR; kierunek wynika z przyjętego zakresu MVP.
- Kiedy: data przyjęcia zakresu nie jest podana w specyfikacji; data tego rekordu to 28 listopada 2026 r.
- Dlaczego: Obserwacja ma być dostępna innym mieszkańcom i po ponownym uruchomieniu. Zwykły klient nie ma zmieniać ani usuwać wspólnych zgłoszeń i powinien mieć podstawowy limit ruchu.
- Kogo pytano, a kto nie decydował: prowadzący zatwierdził temat. Nie udokumentowano osobnego odbioru tego rekordu przez niego ani przez Anię.

Skutki: Zespół zachowuje reguły tworzenia i obsługuje odmowy bez fałszywego sukcesu. Potwierdza zgłoszenie po jego zapisie. Nie deklaruje jednej transakcji obu zapisów, bezpiecznych dowolnych ponowień ani uwierzytelnionej własności identyfikatora.

## 9. Niezmienniki chronione przez decyzję

Klient nie edytuje i nie usuwa dokumentów. Zwykła szósta próba jest odrzucana. Rezerwacja limitu i dokument zgłoszenia pozostają rozróżnione. Sprawdziany klienta nie zastępują pełnych testów reguł i nadużyć. Instalacja jest powiązana także z identyfikatorem raportu, choć interfejs go nie pokazuje.

## 10. Kiedy zmiana wymaga nowej decyzji

Edycja, wycofanie zgłoszenia, nowy mechanizm tożsamości, pełna ochrona limitu lub atomowe połączenie obu zapisów wymagają decyzji Ani. Pusty opis klienta i dopuszczenie 280 znaków w regułach pozostają rozbieżnością do rozstrzygnięcia.

## 11. Związek z innymi elementami

Brak konta określa [SS-0001]({workspace}/decisions/SafeSpot#1), czas widoczności [SS-0004]({workspace}/decisions/SafeSpot#4).
