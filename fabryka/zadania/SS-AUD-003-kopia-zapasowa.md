# SS-AUD-003 – Kopia zapasowa Androida wyłączona

## Metryka

- ID: SS-AUD-003
- Stan: planowany
- Waga w raporcie: ważny
- Zgłoszenie: https://github.com/ABMeritoGdansk/safespot/issues/19

## Skutek

`android:allowBackup` ma wartość `false`. Identyfikator instalacji i środek obszaru obserwacji nie wchodzą do automatycznej kopii Androida.

## Gotowe, gdy

`./gradlew :app:testDebugUnitTest --tests pl.safespot.data.BackupFlagTest` z katalogu `safespot/` kończy się kodem 0.
