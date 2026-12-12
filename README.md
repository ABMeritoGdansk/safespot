# SafeSpot Gdańsk

Repozytorium: https://github.com/ABMeritoGdansk/safespot

Materiały: https://github.com/ABMeritoGdansk/safespot/blob/main/materialy/README.md

Aplikacja Android do wymiany informacji o niedawnych obserwacjach dzików. Projekt zespołowy na przedmiot **Projektowanie systemów informatycznych**. Użytkownik odczytuje wspólną mapę albo dodaje punkt z bieżącej lokalizacji telefonu, bez zakładania konta.

Zgłoszenia są niepotwierdzone. Brak punktów nie oznacza bezpiecznego terenu. Aplikacja nie śledzi zwierząt i nie zastępuje zgłoszenia do odpowiednich służb.

## Zespół projektowy

- Oliwia, 83302 — [O83302](https://github.com/O83302)
- Anna, 85508 — [ABMeritoGdansk](https://github.com/ABMeritoGdansk)
- Paweł, 84469 — [PawelProgramista](https://github.com/PawelProgramista)
- Michał, 86435 — [MR86435](https://github.com/MR86435)

## Wydanie do instalacji bez sklepu

Podpisany APK Android jest załącznikiem do wydania w [Releases](https://github.com/ABMeritoGdansk/safespot/releases). Instrukcja: [Instalacja Android](docs/instalacja-android.md). **Samo podpisanie i zbudowanie APK nie potwierdza działania na fizycznym telefonie.** Konfigurację App Check dla instalacji spoza Google Play zatwierdzono i zastosowano 28 listopada 2026 r. Certyfikat APK jest zarejestrowany. Wymagane jest `MEETS_DEVICE_INTEGRITY`, a ochrona Firestore pozostaje `ENFORCED`. Pierwszy odczyt i zapis na fizycznym telefonie grupy nadal wymagają sprawdzenia.

Szkielet klienta iOS (testy z Xcode, darmowe Apple ID, bez push) jest w [`ios/`](ios/) i w [issue #27](https://github.com/ABMeritoGdansk/safespot/issues/27). Instrukcja: [Instalacja iOS](docs/instalacja-ios.md).

## MVP

- Mapa Gdańska i kontrola granicy miasta w kliencie.
- Dodawanie obserwacji kategorii „Dzik”, szczegóły i filtrowanie kategorii.
- Wspólna baza Cloud Firestore, odświeżanie i listener zmian.
- Obszary 50 m, łączenie nakładających się obszarów i wygasanie po czasie workspace (120 minut).
- Podstawowy limit 5 zgłoszeń na instalację na 60 minut.
- Opcjonalne powiadomienia: obserwowane koło 200–5000 m, Cloud Function i FCM.

Poza MVP są iOS, zdjęcia, komentarze, konta, śledzenie zwierząt, wyznaczanie tras, panel moderacji oraz integracje miejskie.

## Uruchomienie

1. Zainstaluj Android Studio z JDK 25 dla demona Gradle i Android SDK Platform 37. Kod aplikacji używa poziomu JVM 17. Projekt zawiera Gradle Wrapper 9.6.0.
2. Otwórz katalog repozytorium jako projekt Android Studio.
3. Skopiuj `local.properties.example` do `local.properties` i ustaw własną ścieżkę `sdk.dir` albo pozwól Android Studio utworzyć plik.
4. Pobierz konfigurację aplikacji `pl.safespot` z **własnego lub udostępnionego projektu Firebase** i zapisz lokalnie jako `app/google-services.json`. Plik nie trafia do repozytorium. `google-services.json.example` jest wyłącznie przykładem i nie łączy z działającą bazą.
5. Dla wspólnego projektu kursowego poproś właścicielkę o dostęp do Firebase i aktualną konfigurację. Domyślny projekt wskazany w `.firebaserc` to `safespot-gdansk`. Nie podmieniaj kont ani projektu w globalnej konfiguracji narzędzi.
6. Emulator wymaga zarejestrowania własnego tokenu App Check debug w konsoli Firebase. Nie wysyłaj go do repozytorium, issue ani czatu. Urządzenie fizyczne używa Play Integrity.
7. Uruchom `app` na emulatorze lub telefonie z Androidem 7.0/API 24 lub nowszym. Dla pełnej obsługi przyznaj lokalizację, a opcjonalnie powiadomienia. W emulatorze ustaw pozycję wewnątrz Gdańska, np. długość 18.65 i szerokość 54.35.

Mapa korzysta z publicznych kafelków OpenFreeMap Liberty. Nie wymaga klucza Google Maps. Pierwszy build i mapa potrzebują sieci. Wspólny projekt Firebase może naliczać koszty zgodnie ze swoim planem. Repozytorium nie wdraża niczego automatycznie.

## Backend we własnym projekcie

- Firestore Native: kolekcje `workspaces`, `sightings`, `installations`, `watches`.
- Utwórz dokument `workspaces/dziki-w-gdansku` z polami z `firebase/seed/workspace.json`. `expirationMinutes` jest liczbą całkowitą. `grantName` zostaje pustym tekstem, dopóki zespół nie dostanie grantu. Wpisana tam nazwa zastępuje w stopce hasło dnia zdaniem „Dofinansowano ze środków:”, a wyczyszczenie pola przywraca hasło.
- Reguły i indeks są w `firebase/`. Używaj ich zamiast otwarcia dostępu do wszystkich zapisów.
- Włącz App Check na Firestore i zarejestruj aplikację oraz emulator.
- Funkcja `onSightingCreated` ma region `europe-central2`. Jej zależności i wymaganie Node 22 opisuje `firebase/functions/package.json`.
- Wdrożenie przez Firebase CLI wykonuje uprawniony operator po wskazaniu właściwego konta i projektu. Przed wdrożeniem sprawdź `.firebaserc` i `firebase.json`. Nie wdrażaj do przypadkowego projektu domyślnego.

## Budowanie i testy

```sh
./gradlew :app:assembleDebug :app:testDebugUnitTest
```

Testy w `app/src/test` sprawdzają granicę wygaśnięcia: przed, dokładnie w i po `expiresAt`. Mapa usuwa wygasłe punkty i ich szczegóły w lokalnym cyklu około jednej sekundy, bez oczekiwania na nowe zdarzenie z Firestore.

Sprawdzenie Android Lint uruchamia `./gradlew :app:lintDebug`. W środowisku autora 28 listopada 2026 r. tryb offline nie miał potrzebnego artefaktu lint-gradle. Tego sprawdzenia nie należy uznawać za wykonane.

Weryfikacja na emulatorze powinna objąć: dodanie, szczegóły, restart, filtr, brak lokalizacji, punkt poza miastem, brak sieci i szóstą próbę w godzinie. Push należy sprawdzać przy użyciu innej instalacji lub kontrolowanego zdarzenia serwerowego, z aplikacją w tle. „Wymuś zatrzymanie” w Androidzie różni się od przejścia do ekranu głównego.

## Struktura

- `app/src/main/java/pl/safespot/ui`: Compose i stan interfejsu.
- `app/src/main/java/pl/safespot/data`: repozytoria, pozycja, granica i model.
- `firebase/firestore.rules`: dostęp i walidacja dokumentów.
- `firebase/functions/index.js`: dobór odbiorców i wysyłka FCM.
- `docs/projekt.md`: problem, projekt, architektura i zakres na zaliczenie.

## Granice bezpieczeństwa

To prototyp kursowy. Pełny wielokąt Gdańska sprawdza klient, a serwer tylko prostokąt współrzędnych. Identyfikator instalacji nie uwierzytelnia właściciela dokumentu. App Check nie zastępuje takiego uwierzytelnienia. Reguły licznika nie chronią przed każdą manipulacją czasu przez zmodyfikowany klient. Nie deklarujemy gotowości do publicznego wdrożenia.

Zgłoszenia nie zawierają imienia, e-maila ani telefonu. Zawierają współrzędne, czas i identyfikator powiązany z instalacją. Obserwacje zawierają token FCM i środek koła. Nie jest to gwarancja pełnej anonimowości.

Nie commituj konfiguracji Firebase, tokenów App Check, kluczy kont usługowych, plików `.env`, magazynów kluczy, danych emulatora ani wygenerowanych katalogów `build` i `.gradle`.

## Atrybucja

Mapa: [OpenFreeMap](https://openfreemap.org/), OpenMapTiles i [OpenStreetMap contributors](https://www.openstreetmap.org/copyright). Źródło konturu Gdańska jest opisane w `app/src/main/assets/gdansk-boundary.json`: OpenStreetMap, relacja 1553098, pozyskana przez Nominatim. Dane OpenStreetMap podlegają ODbL. Projekt nie nadaje osobnej licencji na kod zespołu bez jego decyzji.

## Komplet materiałów do zaliczenia

[Dokumenty, analiza, prezentacje i film](https://github.com/ABMeritoGdansk/safespot/blob/main/materialy/README.md). [Architektura Structurizr z ADR i diagramami](architektura-safespot/podglad.md).

[Persony i propozycja wartości](docs/persony.md) — hipotezy odbiorców, mapowanie potrzeb i plan walidacji.
