# SS-AUD-004 – Minifikacja wydania release

## Metryka

- ID: SS-AUD-004
- Stan: planowany
- Waga w raporcie: ważny
- Zgłoszenie: https://github.com/ABMeritoGdansk/safespot/issues/20

## Skutek

Wydanie release ma `isMinifyEnabled = true` i plik reguł R8, który zostawia modele Firebase używane przez aplikację. Shrinker kończy pracę na tym buildzie.

## Gotowe, gdy

`./gradlew :app:minifyReleaseWithR8` z katalogu `safespot/` kończy się kodem 0.
