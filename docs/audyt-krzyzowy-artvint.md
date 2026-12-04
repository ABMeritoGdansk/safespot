# Audyt krzyżowy: ArtVint

Data odczytu: 4 grudnia 2026.

Źródło: [gdx176258DCH/Projektowanie_systemow_informatycznych](https://github.com/gdx176258DCH/Projektowanie_systemow_informatycznych), gałąź `main`, commit `68ae2e6` z 28 listopada 2026. Repozytorium jest publiczne.

ArtVint to strona z katalogiem prac, kontami, czatem i punktami odbioru paczek. Serwer jest w pliku `server.mjs`. Strona, którą otwiera użytkownik, jest w pliku `index.html`. Katalog prac zostaje w przeglądarce i nie jedzie na serwer.

Kodu w repozytorium nie zmieniano.

## Trzy uwagi o większej wadze

### 1. Na konto testowe wchodzi się bez hasła

W aplikacji jest wejście demonstracyjne. Wybiera się Piotrka, Martę albo administratora testowego i jest się w środku. Hasła nie ma.

To wejście jest na tym samym serwerze co prawdziwe konta. Konta testowe siedzą w osobnej, tymczasowej bazie i dostają inne ciasteczko niż zwykły użytkownik. To nie jest wejście na administratora utworzonego z pliku `.env`.

Problem: drzwi są otwarte dla każdego, kto uruchomi serwer. Ekran może wyglądać jak panel administratora. W przeglądarce nie sprawdzono, czy osoba odwiedzająca odróżni to konto od prawdziwego administratora.

Miejsce: `server.mjs`, adres `POST /api/demo/login`. Waga: ważny.

### 2. Aplikacja zbiera dane człowieka i nigdzie tego nie mówi

Przy koncie serwer zapisuje nick, imię, e-mail i skrót hasła. Zapisuje też treść czatu i listę zablokowanych adresów. To ląduje w pliku bazy SQLite.

W trybie, który działa tylko w przeglądarce, skrót hasła zostaje dodatkowo w pamięci tej przeglądarki.

W plikach projektu nie ma zdania, które mówi osobie, co jest zapisywane, po co i jak długo. Zadanie prosi o taką informację przy danych osobowych. Jej tu nie ma.

Miejsce: tabele w `server.mjs` oraz zapis stanu w `index.html`. Waga: ważny.

### 3. Karta pracy wstawia część tekstu prosto do strony

Tytuł pracy jest czyszczony, zanim trafi na ekran. Nick autora i adres zdjęcia nie są. Nick wchodzi do akcji kliknięcia, adres zdjęcia do obrazka.

Jeśli w nicku albo w adresie zdjęcia są znaki, które przeglądarka czyta jako kod strony, wykona ten kod. Katalog zostaje w tej jednej przeglądarce, więc dotyczy to osoby przy tym komputerze, a nie wszystkich kont na serwerze. Czat tego problemu nie ma: treść wiadomości jest czyszczona.

Miejsce: funkcja `renderArtworkCardHTML` w `index.html`. Waga: ważny.

Formularz tego nie pokaże. Nick przy rejestracji może mieć tylko litery, cyfry, kropkę, myślnik i podkreślenie. Zdjęcie wybrane z dysku jest zamieniane na adres obrazka bez cudzysłowu. Żeby zobaczyć błąd, trzeba włożyć nick prosto do katalogu, który strona już trzyma w przeglądarce.

Scenariusz na świeżym oknie przeglądarki:

1. Otwórz `index.html`. Za pierwszym razem widać katalog demonstracyjny.
2. W konsoli przeglądarki wklej:

```javascript
const key = "artvint_demo_clean_artvint_v6_items";
const items = JSON.parse(localStorage.getItem(key));
items[0].author = "test');alert('nick');//";
localStorage.setItem(key, JSON.stringify(items));
location.reload();
```

3. Po odświeżeniu kliknij nick przy pierwszej karcie, „Światło w pracowni”.
4. Teraz pojawia się okienko z napisem `nick`.
5. Po poprawce to samo odświeżenie nie pokazuje okienka. Znaki `test');alert('nick');//` widać jako zwykły nick.

Potem przycisk przywracania przykładowych danych czyści tę próbę.

## Drobniejsze sprawy

- Ciasteczko sesji jest oznaczone „wysyłaj tylko po szyfrowanym połączeniu” dopiero wtedy, gdy w konfiguracji adres strony zaczyna się od `https://`. Przy publikacji bez tej zmiennej oznaczenia nie ma.
- Klucz do punktów DPD jest doklejany do adresu zapytania. W tym pliku adres nie jest wypisywany, ale adres z kluczem może zostać w cudzym zapisie połączenia.
- Plik `script.js` to starsza wersja strony. Serwer go nie wysyła. Łatwo poprawiać nie ten plik, który widzi użytkownik.
- W teście `server.test.mjs` jest hasło administratora testowego. To nie jest hasło z pliku `.env`, ale repozytorium jest publiczne, więc hasło z testu też.
- Testy są w repozytorium, ale nic ich nie uruchamia przy wysłaniu zmiany. Uruchomione ręcznie 4 grudnia 2026: 8 testów, wszystkie przeszły.

## Widok na telefonie

Serwer uruchomiono lokalnie. Widok sprawdzono w oknie 390 × 844 px i 320 × 700 px.

Na obu szerokościach strona nie wychodzi w bok. Karty katalogu stoją jedna pod drugą. Cena, tytuł i „Kup teraz” mieszczą się w karcie. Szczegóły „Światło w pracowni” otwierają się na cały ekran. Opis się zawija. Przyciski „Kup teraz”, „Negocjuj”, „Czat z twórcą” i „Zamów na wymiar” są widoczne i nie urywają się na krawędzi. Napis „Przymierz na ścianie” łamie się na dwie linie wewnątrz przycisku. Przy 320 px plakietka „Zweryfikowane” schodzi do następnej linii i nadal jest w całości.

Pierwszy ekran katalogu zajmują filtry. Pierwsza praca zaczyna się dopiero pod nimi.

## Czego nie znalazłam

Nie ma pliku z hasłami w historii repozytorium. Wzorzec `.env` ma puste miejsca, a prawdziwy `.env` jest wyłączony z zapisu.

Pytania do bazy nie sklejają tekstu użytkownika w treść zapytania.

Hasło prawdziwego konta na serwerze jest skracane, nie leży w bazie otwartym tekstem.

Nie ma wywołania modelu językowego. Napis o przymierzeniu pracy na ścianie jest zwykłym elementem strony.

Biblioteka `fast-xml-parser` jest w wersji 5.12.1 i tego dnia rejestr npm podaje tę samą. `nodemailer` w projekcie to 10.6.0, a rejestr podaje 10.6.3. Przy instalacji `npm` zgłosił 0 znanych podatności w tych pakietach.

## Dokumenty zakresu

Przegląd nie objął dwóch dokumentów o zakresie produktu. `Co dodać.doc` zbiera elementy w zakresie. `Czego celowo nie dodajemy.doc` zbiera elementy świadomie poza zakresem. Ich treści nie czytano, więc uwagi powyżej nie wynikają z tych dokumentów.
