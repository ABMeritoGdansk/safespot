# SafeSpot · strategia testów

Zestaw testów rozdziela zachowanie logiki, kontrakt bazy i działanie na telefonie. Testy JVM sprawdzają reguły biznesowe wykonywane przez klienta Androida: klasyfikację zgłoszeń, opis, kierunek, przygotowanie zdjęcia i wyświetlanie punktu do czasu jego wygaśnięcia. To najtańszy poziom dla wielu wariantów wejścia i wartości granicznych. Testy plików sprawdzają obecność ustawień kompilacji, atrybucję oraz treść wybranych reguł Firestore. Test integracyjny z regułami jest właściwym poziomem dla faktycznego odrzucenia zapisu i izolacji odczytu. Przepływ od formularza do bazy, aparat i podgląd zdjęcia, uprawnienia lokalizacji oraz dostarczenie powiadomienia wymagają uruchomienia aplikacji, z testową instancją backendu i z fizycznym telefonem dla Play Integrity. Ocena użyteczności jest osobnym badaniem z użytkownikami.

## Kryteria sprawdzane automatycznie

[PublicSightingAcceptanceTest](../app/src/test/java/pl/safespot/data/PublicSightingAcceptanceTest.kt) wykonuje funkcje używane przez repozytorium zgłoszeń, przygotowanie zdjęcia i mapę. Każdy test wiąże konkretne wejście z wynikiem oczekiwanym dla użytkownika.

| Historia | Wejście | Oczekiwane zachowanie |
| --- | --- | --- |
| US-05 | Cztery podstawowe kategorie i puste pole oraz „Inne zagrożenie” z jednym zdaniem 80 znaków | Cztery podstawowe kategorie przyjmują pusty opis. Piąta przyjmuje poprawny opis po usunięciu otaczających odstępów. |
| US-05 | Pusty albo wielowierszowy opis, 81 lub 10 000 znaków, obca kategoria | Walidator odrzuca wpis. Odrzuca też niepusty opis dla typu, który w tej wersji nie udostępnia pola. |
| US-07 | Zdjęcie o rozmiarze 0, 1, 1 000 000, 1 000 001 bajtów lub bardzo duża wartość | Tylko niepusty JPEG do 1 000 000 bajtów może zostać przyjęty z etapu kompresji. [PhotoSizingTest](../app/src/test/java/pl/safespot/data/PhotoSizingTest.kt) dodatkowo sprawdza skalowanie obrazu. |
| US-08 | Osiem kierunków, „Nie wiem” i „Stoi w miejscu” | Osiem kierunków zachowuje wartość i otrzymuje właściwy kąt. Dwie pozostałe wartości nie generują strzałki. |
| US-08 | Kategoria przeszkody z kierunkiem „N” i kierunek spoza listy dla dzika | Przeszkoda używa wartości „Nie wiem”. Nieprawidłowy kierunek dla dzika jest odrzucony. |

[Workflow CI](../.github/workflows/testy.yml) uruchamia testy Androida na push i pull request oraz sprawdza plik blokady zależności Cloud Functions. Klasa akceptacyjna jest w standardowym katalogu app/src/test i jest wykrywana przez zadanie :app:testDebugUnitTest. Przejście testów jednostkowych potwierdza wyniki asercji logiki. Dowód urządzeniowy i egzekwowanie reguł w backendzie mają osobne granice weryfikacji.

## Sprawdzenie testu przygotowanego z pomocą AI

Pierwszy kandydat do US-05 miał nazwę sugerującą odrzucenie pustego opisu, ale sprawdzał jedynie obecność „Innego zagrożenia” na liście kategorii. W próbie kontrolnej z tymczasowo usuniętym dolnym limitem długości ten test nadal przeszedł. Właściwy test wywołuje walidator z pustym opisem i sprawdza RejectedWriteException. Ten test wykrył celowo wprowadzoną zmianę. Przy przywróconej walidacji przeszedł. Próba kontrolna używała kopii w katalogu tymczasowym.
