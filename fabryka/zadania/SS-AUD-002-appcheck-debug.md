# SS-AUD-002 – Biblioteka debug App Check tylko w buildzie debug

## Metryka

- ID: SS-AUD-002
- Stan: planowany
- Waga w raporcie: ważny
- Zgłoszenie: https://github.com/ABMeritoGdansk/safespot/issues/18

## Skutek

Zależność `firebase-appcheck-debug` jest `debugImplementation`. Wydanie release się bez niej kompiluje. Na emulatorze z flagą debug dalej włącza się dostawca debug. Poza tym zostaje Play Integrity.

## Gotowe, gdy

`./gradlew :app:compileReleaseKotlin` z katalogu `safespot/` kończy się kodem 0.
