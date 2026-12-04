# Audyt krzyżowy: ArtVint

Data odczytu: 4 grudnia 2026.

Źródło: [gdx176258DCH/Projektowanie_systemow_informatycznych](https://github.com/gdx176258DCH/Projektowanie_systemow_informatycznych), gałąź `main`, commit `68ae2e6b2ad4be4fc57a66e4995dc899509dcfe5` z 28 listopada 2026, 09:08. Repozytorium jest publiczne. W historii jest sześć commitów. Autorzy zapisów: `gdx176258DCH` i `SebastianDz-WSB`.

Produkt w README to ArtVint: strona katalogu prac, konta, czat i punkty odbioru. Backend to `server.mjs` (Node.js, SQLite). Widok to `index.html`. Katalog i zamówienia w opisie README zostają w przeglądarce.

Tego kodu nie zmieniano. Aplikacji nie uruchamiano i testów nie odpalano. Poniżej nie ma werdyktu zaliczenia.

## Co sprawdzono i nie dało zgłoszenia

- Plik `.env` jest w `.gitignore`. W historii commitów nie ma `.env`. W `.env.example` są puste miejsca na hasło administratora, hasło poczty i klucz DPD. W drzewie nie znaleziono wklejonego klucza chmury ani tokenu.
- Zapytania SQL, które biorą dane z żądania, używają znaku `?` w `server.mjs`. Nie znaleziono składania takiego zapytania przez doklejenie tekstu użytkownika.
- Hasło konta na serwerze jest skracane przez `scrypt` z solą. Porównanie przy logowaniu używa `timingSafeEqual`.
- Ciasteczko sesji ma `HttpOnly` i `SameSite=Lax`.
- Wiadomość czatu w `index.html` przechodzi przez `escapeHTML` przed wstawieniem do strony.
- Nie ma wywołania modelu językowego. Napis o przymierzeniu pracy na ścianie jest elementem widoku. Klucz `artvint_ai_items` występuje w `script.js`, którego serwer nie wydaje.
- `fast-xml-parser` w `package-lock.json` to 5.12.1, licencja MIT. Tego dnia rejestr npm podaje tę samą wersję. `nodemailer` w locku to 10.6.0, licencja MIT-0. Rejestr npm tego dnia podaje 10.6.3. Biuletynu podatności dla tej różnicy nie sprawdzano.

## Uwagi

| Waga | Miejsce | Co jest nie tak | Skutek |
| --- | --- | --- | --- |
| Ważny | `server.mjs`, obsługa `POST /api/demo/login` | Wejście na konto demonstracyjne, w tym `@admin`, nie wymaga hasła. README opisuje to jako wybór konta testowego. | Kto dotrze do uruchomionego serwera, dostaje sesję administratora testowego. Baza tej sesji jest osobna i trzymana w pamięci, a ciasteczko ma inną nazwę niż sesja zwykła. Nie sprawdzono w przeglądarce, czy widok da się pomylić z kontem administratora z `.env`. |
| Ważny | `server.mjs` (tabele kont, czatu i blokad) oraz zapis stanu w `index.html` | Zbierane są nick, imię, e-mail, skrót hasła, treść czatu i blokady adresów. Katalog trybu lokalnego trzyma skrót hasła w `localStorage`. W plikach nie ma informacji dla osoby ani opisanej podstawy przetwarzania. | Dane konta wychodzą poza sam ekran: do pliku SQLite na serwerze i do pamięci przeglądarki. Osoba zakładająca konto nie dostaje z kodu informacji, po co te dane są trzymane i jak długo. |
| Ważny | `index.html`, funkcja `renderArtworkCardHTML` | `item.author` trafia do atrybutu `onclick`, a `item.image` do `src`, bez `escapeHTML`. Sąsiedni tekst tytułu i opisu przez tę funkcję przechodzi. | Treść zapisana w katalogu tej przeglądarki może zostać odczytana jako kod strony. README mówi, że katalog nie idzie na serwer, więc ten skutek dotyczy przeglądarki, w której treść została zapisana, a nie cudzego konta na serwerze. |
| Drobny | `server.mjs`, składanie ciasteczka | Flaga `Secure` dochodzi tylko wtedy, gdy `ART_VINT_ORIGIN` zaczyna się od `https:`. | Przy publikacji za proxy, bez tej zmiennej, ciasteczko sesji schodzi bez `Secure`. |
| Drobny | `server.mjs`, `refreshDpdCatalogue` | Klucz DPD jest dokładany do adresu zapytania do MyPudo. | Adres z kluczem może zostać w zapisie pośrednika. W tym pliku sam adres nie jest wypisywany do logu. |
| Drobny | `script.js` | Serwer w mapie plików statycznych nie wydaje `script.js`. Plik ma własne wstawianie HTML. | To jest wcześniejszy skrypt, obok bieżącego widoku w `index.html`. Łatwo poprawiać nie ten plik, który otwiera użytkownik. |
| Drobny | `server.test.mjs` | Hasło konta testowego administratora jest w publicznym teście. | To nie jest hasło z `.env`. Stoi w repozytorium, które każdy może czytać. |
| Drobny | brak katalogu `.github/workflows` | Testy są w `server.test.mjs` i `demo-data.test.mjs`. Nie ma pliku, który uruchamia je przy pushu. | Zmiana może wejść na `main` bez odpalenia tych testów. Tego przeglądu testów nie uruchamiano, więc nie wiadomo, czy dziś przechodzą. |

Krytycznego zgłoszenia, w sensie klucza w repozytorium albo zapytania SQL złożonego z tekstu użytkownika, ten odczyt nie dał.

## Czego ten audyt nie obejmuje

Nie uruchamiano `npm test` ani serwera. Nie otwierano aplikacji w przeglądarce. Nie czytano treści plików `Co dodać.doc` i `Czego celowo nie dodajemy.doc` poza typem pliku. Nie sprawdzano biuletynu podatności dla `nodemailer` 10.6.0.
