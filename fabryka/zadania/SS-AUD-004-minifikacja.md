# SS-AUD-004 – Minifikacja wydania release

## Metryka

- ID: SS-AUD-004
- Stan: zrobione (odebrane przez Anię 4.12.2026)
- Waga w raporcie: ważny
- Zgłoszenie: https://github.com/ABMeritoGdansk/safespot/issues/20

## Skutek

Wydanie release ma `isMinifyEnabled = true` i plik reguł R8, który zostawia modele Firebase używane przez aplikację. Shrinker kończy pracę na tym buildzie.

## Gotowe, gdy

`./gradlew :app:minifyReleaseWithR8` z katalogu `safespot/` kończy się kodem 0.

## Przebieg

- 4.12.2026: bilet wzięty po odbiorze SS-AUD-003.
- 4.12.2026: [recenzja](SS-AUD-004-recenzja.md). Kodu w tym kroku nie zmieniano.

## Sprawdzenie

4.12.2026, z katalogu `safespot/`, `./gradlew :app:minifyReleaseWithR8`. Kod wyjścia 0. `BUILD SUCCESSFUL` w 1 min 16 s. Zadanie `:app:minifyReleaseWithR8` wykonało się. Zminifikowanej aplikacji nie instalowałam.

4.12.2026 Ania odebrała bilet.
