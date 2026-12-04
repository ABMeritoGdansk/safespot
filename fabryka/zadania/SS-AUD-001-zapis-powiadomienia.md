# SS-AUD-001 – Zapis powiadomienia wymaga sekretu z telefonu

## Metryka

- ID: SS-AUD-001
- Stan: zrobione (odebrane przez Anię 4.12.2026)
- Waga w raporcie: krytyczny
- Zgłoszenie: https://github.com/ABMeritoGdansk/safespot/issues/17
- Źródło: raport z 4 grudnia 2026, sekcja o kolekcji `watches`

## Cel

Osoba, która widzi publiczne zgłoszenie, nie może podmienić cudzego tokenu powiadomień ani obszaru obserwacji. Aplikacja nie dostaje konta.

## Skutek

1. Telefon trzyma sekret obok identyfikatora instalacji.
2. Przed zapisem obserwacji aplikacja zakłada `watchProofs/{installId}` z tym sekretem, jeśli dokumentu jeszcze nie ma.
3. Reguły puszczają utworzenie i zmianę `watches` tylko wtedy, gdy pole `proof` jest równe sekretowi z `watchProofs`. Odczyt, zmiana i usunięcie `watchProofs` są zabronione.
4. W regułach zapisu `watches` nie ma `request.auth`.

## Poza zakresem

Usunięcie dokumentu po wyłączeniu powiadomień. Tekst o danych. Wysłanie reguł do Firebase.

## Gotowe, gdy

Z katalogu `safespot/` polecenie

```sh
./gradlew :app:testDebugUnitTest --tests pl.safespot.data.WatchWriteRuleTest
```

kończy się kodem 0.

## Przebieg

- 4.12.2026: bilet wzięty jako pierwszy z tablicy.
- 4.12.2026: skutek zapisany w aplikacji i w regułach. Reguł nie wysłano do Firebase.
- 4.12.2026: [recenzja](SS-AUD-001-recenzja.md). Trzy uwagi o granicy sprawdzenia. Kodu w tym kroku nie zmieniano.

## Sprawdzenie

4.12.2026, z katalogu `safespot/`, polecenie z warunku „gotowe, gdy”. Kod wyjścia 0. `BUILD SUCCESSFUL`. Test `WatchWriteRuleTest` wszedł w `:app:testDebugUnitTest`.

Nazwane sprawdzenie przeszło. Żywej bazy to nie rusza i nie mówię, że usługa w chmurze już tak działa.

4.12.2026 Ania odebrała bilet i kazała wziąć następny.
