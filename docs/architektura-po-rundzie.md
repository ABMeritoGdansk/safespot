# SafeSpot · architektura po rundzie inwestorskiej

Model docelowy realizuje [backlog po rundzie](backlog-po-rundzie.md). Punktem odniesienia jest [architektura MVP](../architektura-safespot/podglad.md) oraz kod klienta i reguły Firestore dostępne na commicie aa01540. Kod na tym commicie obsługuje pięć kategorii, zdjęcie i kierunek. API głosów, prywatne gry i docelowy sposób liczenia wygaśnięcia są projektem tej rundy.

[Plik diagrams.net z czterema widokami](SafeSpot-diagramy-po-rundzie.drawio) zawiera zakładki „Przypadki użycia”, „Model danych ERD”, „C4 · Kontekst” i „C4 · Kontenery”.

## Przypadek użycia UC-01 · zgłoszenie publiczne

**Aktor:** osoba zgłaszająca obserwację z bieżącej lokalizacji telefonu. **Wyzwalacz:** wybór „Dodaj”. **Warunki wstępne:** aplikacja działa, instalacja jest rozpoznana, a dostęp do lokalizacji i sieci jest możliwy. Konto użytkownika jest zbędne. **Dane wejściowe:** kategoria, bieżące współrzędne, opis zależny od kategorii, opcjonalny kierunek i pojedyncze zdjęcie. **Wynik:** jedno publiczne zgłoszenie otrzymuje datę utworzenia, termin wygaśnięcia i identyfikator.

1. Zgłaszający otwiera formularz. Domyślna kategoria to „Dzik”. Następnie wybiera jeden z pięciu typów.
2. Przy „Innym zagrożeniu” wpisuje jedno zdanie od 1 do 80 znaków. Dla dostępnych kategorii może podać kierunek. Przy przeszkodzie jego wartość to „Nie wiem”. Zdjęcie jest opcjonalne.
3. Po zatwierdzeniu klient pobiera położenie telefonu i sprawdza granicę Gdańska. Walidacja położenia jest obowiązkową częścią dodania punktu (include).
4. W rozwiązaniu docelowym API ponownie waliduje zakres danych i obrys, weryfikuje identyfikator operacji oraz limit 5 zgłoszeń na instalację w 60 minut. Serwer ustala czas i początkową datę wygaśnięcia +120 minut.
5. Baza zapisuje zgłoszenie. Mapa innych telefonów odczytuje aktywny punkt. Opcjonalne zdjęcie jest przypisywane do już zapisanego zgłoszenia (extend).
6. Aplikacja wyświetla potwierdzenie zapisu. Powtórzenie tej samej operacji zwraca ten sam wynik w projekcie docelowym.

| Wariant | Zachowanie | Stan danych |
| --- | --- | --- |
| A1. Brak opisu albo 81 znaków przy „Innym zagrożeniu” | Wyświetla się komunikat o jednym zdaniu do 80 znaków. Formularz zachowuje dane do korekty. | Zgłoszenie nie powstaje. |
| A2. Bieżące położenie poza Gdańskiem lub brak lokalizacji | Widać komunikat o granicy Gdańska albo braku lokalizacji. | Zgłoszenie nie powstaje. |
| A3. Limit lub błąd zapisu | Aplikacja podaje przyczynę możliwą do obsłużenia. Identyfikator operacji pozwala wznowić niejednoznaczny zapis bez duplikatu w projekcie docelowym. | Brak nowego punktu ponad limit. |
| A4. Zdjęcie przekracza limit lub wysyłka kończy się błędem | Aplikacja informuje o braku zdjęcia. Zapis obserwacji jest niezależny od załącznika. | Zgłoszenie pozostaje aktywne bez zdjęcia. |

Odczyt szczegółów może zostać rozszerzony o głos dla cudzego aktywnego punktu w promieniu 50 m (US-06/US-11). Prywatną grę uruchamia organizator. Zaproszony uczestnik wymienia kod na dostęp i widzi punkty gry (US-15).

## ERD i zapis danych

| Obszar | Zapis w repozytorium | Model docelowy |
| --- | --- | --- |
| Workspace | workspaces/{workspaceId} zawiera expirationMinutes = 120. | Workspace przypisuje zgłoszenia publiczne i gry do miasta. Zawiera konfigurację stopki (US-17). |
| Kategoria, opis i kierunek | W MVP był dzik i pusty opis. Kod po rundzie obsługuje pięć kategorii, opis „Innego zagrożenia” i direction. Współrzędne są w sightings. | Jeden dokument zgłoszenia zawiera kategorię, opis, kierunek, współrzędne i wyliczoną nazwę dzielnicy/osiedla. US-09 pozwala na krótką notatkę dla pozostałych typów. |
| Czas i głosy | Klient przesyła observedAt, reportedAt i expiresAt. Reguły sprawdzają zgodność z czasem workspace. | Zapis czasu i agregatu należy do API. Głos ma klucz zgłoszenie + instalacja. Zgłoszenie ma liczniki i stan widoczności. Powiązanie z autorem ma część niepubliczną. |
| Zdjęcie | Klient zapisuje JPEG jako Blob w sightingPhotos/{sightingId}; zdjęcie ma ten sam identyfikator co zgłoszenie. | Relacja 1 do 0..1. Dostęp do zdjęcia zależy od widoczności rodzica, a termin porządkowania danych uwzględnia maksymalną ważność rodzica. |
| Gra | Kod MVP korzysta tylko z publicznych zgłoszeń. | Jedna gra może mieć do 30 aktywnych punktów. Punkt ma autora, położenie i czas końca do 24 h. Metadane dostępu i dane gry są prywatne. |
| Instalacja i push | installations utrzymuje limit. watchProofs potwierdza instalację przy zapisie watches. Funkcja powiadomień czyta aktywne obserwacje. | Instalacja pozostaje jednostką limitu, głosu i własności punktu. Subskrypcja zawiera ustawienia cichych godzin z US-12. |

## C4 · kontekst i kontenery

Mieszkaniec odczytuje mapę, zgłasza zagrożenie i głosuje przy cudzym punkcie. Organizator tworzy grę, a zaproszony uczestnik dołącza kodem. Zespół projektu odczytuje publiczne statystyki z siedmiu dni do wniosku. OpenFreeMap zapewnia warstwę mapy, FCM obsługuje powiadomienia, a systemowe udostępnianie Androida przekazuje wybrany tekst po decyzji użytkownika. Treść zawiera kategorię, obszar, czas i informację o charakterze obserwacji. Pomija dane identyfikujące i dokładne współrzędne.

Klient Android (Kotlin, Compose, MapLibre) obsługuje mapę, formularz, zdjęcia, profil i gry. Publiczny widok i zdjęcia czyta przez Firebase SDK, z kontrolą widoczności zdjęcia po stronie reguł. Docelowe API HTTPS w Cloud Functions waliduje zgłoszenia, zapisuje głosy, obsługuje dostęp do gier i zwraca statystyki publiczne. Firestore przechowuje dokumenty publiczne i prywatne. Funkcja push reaguje na utworzenie publicznego zgłoszenia i korzysta z FCM. App Check z Play Integrity wspiera atestację klienta. Dane gier są dostępne wyłącznie przez API.

## Decyzje

- [ADR-01 · Serwer oblicza widoczność publicznego zgłoszenia](adr/0001-wygasanie-publicznych-zgloszen.md)
- [ADR-02 · Prywatne punkty gry są dostępne po zaproszeniu](adr/0002-dostep-do-prywatnych-gier.md)

## Skala 100×

W normalnym ruchu z aktywnymi powiadomieniami pierwszym przewidywanym wąskim gardłem jest [funkcja powiadomień](../firebase/functions/index.js). Dla każdego kwalifikującego się zgłoszenia dzika w Gdańsku pobiera wszystkie aktywne watches, po czym dopiero w pamięci sprawdza promień. Liczba odczytów rośnie z iloczynem liczby kwalifikujących się zgłoszeń i aktywnych subskrypcji. Przy czterech zdarzeniach na godzinę i 20 subskrypcjach otrzymujemy 80 odczytów na godzinę. Jeśli obie wartości wzrosną 100×, do 400 i 2 000, funkcja odczyta 800 000 dokumentów na godzinę. To przykład obliczeniowy, bez prób obciążeniowych oraz bez odczytów pomocniczych, ponowień i wysyłki FCM.

Drugim ryzykiem są równoczesne odczyty mapy. [SightingRepository](../app/src/main/java/pl/safespot/data/SightingRepository.kt) subskrybuje aktywne punkty całego workspace. Jeżeli wiele telefonów otworzy mapę naraz, startowe snapshoty mogą obciążyć bazę przed ścieżką push. Zdjęcia są osobnymi dokumentami i są pobierane przy otwarciu szczegółów. Dokładność granicy miasta jest osobną cechą walidacji.

Kierunek ograniczenia kosztu to indeks przestrzenny kandydatów do powiadomienia i końcowy filtr dokładnej odległości. Indeks musi uwzględnić zasięg wszystkich obserwowanych obszarów, także wokół krawędzi komórek. Dla mapy zakres zapytania ogranicza się do widoku lub obszaru użytkownika. Porównanie 1×, 10× i 100× obejmuje liczbę odczytów na alert, czas p95 funkcji, czas dostarczenia push i wielkość pierwszego snapshotu mapy. Czas rysowania mapy mierzy się po pełnej odpowiedzi bazy zgodnie z NFR-09 (do 2 s), osobno od czasu sieci.

Źródła techniczne: [odczyty w czasie rzeczywistym](https://firebase.google.com/docs/firestore/real-time_queries_at_scale), [rozliczanie listenerów](https://firebase.google.com/docs/firestore/pricing), [zapytania geograficzne](https://firebase.google.com/docs/firestore/solutions/geoqueries).
