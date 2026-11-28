# 6. SS-0006 · Powiadomienie po zapisie zgłoszenia

Date: 2026-11-28

## Status

Accepted

## Context

- Element: Funkcja powiadomień i obserwowany obszar
- Źródło: przyjęty zakres produktu SafeSpot 0.1 oraz kod i dowody z 28 listopada 2026 r.; [mapa źródeł]({workspace}/documentation/SafeSpot#8).
- Rekomendacja: utrzymać kierunek istniejącego zakresu pierwszej użytecznej wersji produktu (MVP) w opisanych granicach.
- Decyzja: Po utworzeniu zgłoszenia funkcja wybiera włączone obserwacje obejmujące punkt i zleca wiadomość, pomijając instalację autora. Potwierdzenie zgłoszenia nie czeka na wysyłkę.

Status Accepted i data zostały zachowane z wcześniejszego rekordu. Oznaczają utrwalenie przyjętego kierunku produktu, nie nowy osobny odbiór tego ADR ani potwierdzenie gotowości produkcyjnej. Prowadzący zatwierdził temat; źródła nie dokumentują osobnej akceptacji każdego ADR.

## 1. Potrzeba biznesowa

Osoba niepatrząca na mapę chce otrzymać informację o nowym zgłoszeniu w wybranej okolicy. Dodanie obserwacji przez jednego mieszkańca nie powinno zależeć od dostępności dostawcy powiadomień.

## 2. Stan obecny, stan docelowy i luka

- Stan obecny: Kod funkcji po utworzeniu zgłoszenia wybiera włączone koła obejmujące punkt, pomija instalację autora i zleca wiadomość. Klient odtwarza własne ustawienia z pamięci lokalnej.
- Stan docelowy: Powiadamiać inną uprawnioną instalację o zgłoszeniu w kole, także przy aplikacji w tle; nie wysyłać autorowi jego własnego powiadomienia.
- Luka: Nie potwierdzono uruchomienia tej ścieżki i dostarczenia na fizyczny telefon. Przyjęcie zlecenia wysyłki nie gwarantuje dotarcia wiadomości. Ochrona własności dokumentu ustawień pozostaje ograniczona.

## 3. Funkcjonalności

1. Dobrowolnie zapisać obszar obserwacji.
2. Wybrać odbiorców według koła i wykluczyć autora.
3. Oddzielić zapis zgłoszenia od zlecenia wiadomości.

### 3.1. Kto sprawdza i odrzuca

| Funkcjonalność | Aplikacja | Baza lub usługa | Mieszkaniec |
|---|---|---|---|
| Ustawienia | Prosi o zgody i zapisuje koło pod identyfikatorem instalacji | Reguły blokują odczyt kolekcji z klienta | Włącza obserwację i wybiera promień |
| Wybór odbiorców | Odbiera wiadomość zgodnie z uprawnieniami telefonu | Funkcja administracyjnie czyta aktywne koła i filtruje odbiorców | Dostarczenie wymaga osobnego sprawdzenia |
| Niezależność zapisu | Potwierdza dodanie po zapisie dokumentu | Wyzwalacz funkcji następuje po utworzeniu zgłoszenia | Może odczytać punkt również bez wiadomości |

### 3.2. Skutki podziału

Klient nie odczytuje z bazy nawet własnego dokumentu ustawień. Lokalny zapis służy ekranowi, a funkcja ma administracyjny odczyt kolekcji. Reguły nie uwierzytelniają właściciela identyfikatora. Zespół musi oddzielnie obsłużyć błędy zapisu ustawień, wyboru odbiorców i dostarczenia.

## 4. Rozważane opcje

1. Funkcja po zapisie i usługa powiadomień
2. Odpytywanie bazy wyłącznie przy otwartej aplikacji

## 5. Opis opcji

Pierwsza opcja jest wskazana w zakresie produktu i zaimplementowana. Druga jest analizą prostszego wariantu, nie osobną decyzją. Umożliwiałaby sprawdzanie po otwarciu aplikacji, ale nie realizuje wymagania powiadomienia osoby w tle. Nie porównano jej kosztów liczbowo.


### Funkcja po zapisie

- Obszar obserwacji: ustawienia są w bazie, a ich lokalna kopia służy ekranowi.
- Wybór odbiorców: zaimplementowany w funkcji; dostarczenie jest niezweryfikowane.
- Niezależny zapis: tak, powiadomienie następuje po utworzeniu dokumentu.

### Odpytywanie przy otwartej aplikacji

- Obszar obserwacji: mógłby być przechowywany lokalnie.
- Wybór odbiorców: można filtrować dane na otwartym kliencie, lecz nie spełnia to celu powiadomienia w tle.
- Niezależny zapis: tak, odczyt punktów nie musi blokować ich utworzenia; wariant nie realizuje całego FR-11.

## 6. Koszt opcji

Kosztu żadnej opcji nie oszacowano. Szacunek podają zespoły.

## 7. Rekomendacja

Zachować zlecenie wysyłki po zapisie jako kierunek MVP. Umożliwia realizację wymaganego celu w tle, ale wymaga testów na urządzeniach i nadzoru nad błędami; sam kod nie potwierdza dostarczenia.

## 8. Decyzja

**Po utworzeniu zgłoszenia funkcja wybiera włączone obserwacje obejmujące punkt i zleca wiadomość, pomijając instalację autora. Potwierdzenie zgłoszenia nie czeka na wysyłkę.**

- Kto zdecydował: brak danych o odrębnym zatwierdzeniu tego ADR; kierunek wynika z przyjętego zakresu MVP.
- Kiedy: data przyjęcia zakresu nie jest podana w specyfikacji; data tego rekordu to 28 listopada 2026 r.
- Dlaczego: Osoba niepatrząca na mapę chce otrzymać informację o nowym zgłoszeniu w wybranej okolicy. Dodanie obserwacji przez jednego mieszkańca nie powinno zależeć od dostępności dostawcy powiadomień.
- Kogo pytano, a kto nie decydował: prowadzący zatwierdził temat. Nie udokumentowano osobnego odbioru tego rekordu przez niego ani przez Anię.

Skutki: Zespół zachowuje oddzielenie zapisu i wysyłki oraz brak odczytu obserwacji z klienta. Testuje inną instalację, koło, wyłączenie i działanie w tle przed uznaniem powiadomień za odebrane. Nie obiecuje dostarczenia dokładnie raz ani gwarantowanego terminu.

## 9. Niezmienniki chronione przez decyzję

Obserwacja początkowo jest wyłączona, a promień mieści się między 200 m a 5 km. Środek zmienia się na polecenie użytkownika. Autor jest pomijany przez kod wyboru. Odczyt kolekcji z klienta pozostaje zamknięty. Sprawdzian wymaga faktycznego odbioru na innej instalacji, również w tle; dotąd go nie wykonano.

## 10. Kiedy zmiana wymaga nowej decyzji

Oczekiwanie na wysyłkę przed potwierdzeniem zapisu, pokazywanie cudzych kół, zmiana zakresu obserwacji lub gwarancji dostarczenia wymaga decyzji Ani. Pełna ochrona własności dokumentu jest osobnym zakresem.

## 11. Związek z innymi elementami

Moment utworzenia zgłoszenia określa [decyzja o wspólnym zapisie]({workspace}/decisions/SafeSpot#5).
