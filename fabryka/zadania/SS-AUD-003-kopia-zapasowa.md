# SS-AUD-003 – Kopia zapasowa Androida wyłączona

## Metryka

- ID: SS-AUD-003
- Stan: zrobione (odebrane przez Anię 4.12.2026)
- Waga w raporcie: ważny
- Zgłoszenie: https://github.com/ABMeritoGdansk/safespot/issues/19

## Skutek

`android:allowBackup` ma wartość `false`. Identyfikator instalacji i środek obszaru obserwacji nie wchodzą do automatycznej kopii Androida.

## Gotowe, gdy

`./gradlew :app:testDebugUnitTest --tests pl.safespot.data.BackupFlagTest` z katalogu `safespot/` kończy się kodem 0.

## Przebieg

- 4.12.2026: bilet wzięty po odbiorze SS-AUD-002.
- 4.12.2026: [recenzja](SS-AUD-003-recenzja.md). Kodu w tym kroku nie zmieniano.

## Sprawdzenie

4.12.2026, z katalogu `safespot/`, polecenie z warunku „gotowe, gdy”. Kod wyjścia 0. `BUILD SUCCESSFUL`.

4.12.2026 Ania odebrała bilet i kazała wziąć następny.
