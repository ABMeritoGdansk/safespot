# SS-AUD-006 – Nieużywane napisy i stała opisu

## Metryka

- ID: SS-AUD-006
- Stan: planowany
- Waga w raporcie: drobny
- Zgłoszenie: https://github.com/ABMeritoGdansk/safespot/issues/22

## Skutek

Z kodu schodzą napisy i stała, których żaden plik aplikacji nie czyta: `MAX_DESCRIPTION_LENGTH`, `pick_place`, `description_hint`, `description_too_long`, `send`, `cancel`, o ile przy tym bilecie dalej nie mają odniesienia. Pole `description` w zapisie zgłoszenia zostaje puste, tak jak dziś.

## Gotowe, gdy

`./gradlew :app:testDebugUnitTest --tests pl.safespot.data.UnusedCopyTest` z katalogu `safespot/` kończy się kodem 0.
