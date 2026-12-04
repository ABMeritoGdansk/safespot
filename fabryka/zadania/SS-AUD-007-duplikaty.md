# SS-AUD-007 – Wspólny adres mapy i kanał powiadomień

## Metryka

- ID: SS-AUD-007
- Stan: zrobione (odebrane przez Anię 4.12.2026)
- Waga w raporcie: drobny
- Zgłoszenie: https://github.com/ABMeritoGdansk/safespot/issues/23

## Skutek

Adres stylu OpenFreeMap jest w jednym miejscu. Kanał powiadomień `sightings` zakłada jedna funkcja, z której korzystają aplikacja i usługa wiadomości.

## Gotowe, gdy

`./gradlew :app:testDebugUnitTest --tests pl.safespot.data.SharedMapAndChannelTest` z katalogu `safespot/` kończy się kodem 0.

## Przebieg

- 4.12.2026: bilet wzięty po odbiorze SS-AUD-006.
- 4.12.2026: [recenzja](SS-AUD-007-recenzja.md). Kodu w tym kroku nie zmieniano.

## Sprawdzenie

4.12.2026, z katalogu `safespot/`, polecenie z warunku „gotowe, gdy”. Kod wyjścia 0.

4.12.2026 Ania odebrała bilet i kazała wziąć następny.
