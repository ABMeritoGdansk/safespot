# SS-AUD-007 – Wspólny adres mapy i kanał powiadomień

## Metryka

- ID: SS-AUD-007
- Stan: planowany
- Waga w raporcie: drobny
- Zgłoszenie: https://github.com/ABMeritoGdansk/safespot/issues/23

## Skutek

Adres stylu OpenFreeMap jest w jednym miejscu. Kanał powiadomień `sightings` zakłada jedna funkcja, z której korzystają aplikacja i usługa wiadomości.

## Gotowe, gdy

`./gradlew :app:testDebugUnitTest --tests pl.safespot.data.SharedMapAndChannelTest` z katalogu `safespot/` kończy się kodem 0.
