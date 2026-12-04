# SS-AUD-002 – Biblioteka debug App Check tylko w buildzie debug

## Metryka

- ID: SS-AUD-002
- Stan: zrobione (odebrane przez Anię 4.12.2026)
- Waga w raporcie: ważny
- Zgłoszenie: https://github.com/ABMeritoGdansk/safespot/issues/18

## Skutek

Zależność `firebase-appcheck-debug` jest `debugImplementation`. Wydanie release się bez niej kompiluje. Na emulatorze z flagą debug dalej włącza się dostawca debug. Poza tym zostaje Play Integrity.

## Gotowe, gdy

`./gradlew :app:compileReleaseKotlin` z katalogu `safespot/` kończy się kodem 0.

## Przebieg

- 4.12.2026: bilet wzięty po odbiorze SS-AUD-001.
- 4.12.2026: [recenzja](SS-AUD-002-recenzja.md). Kodu w tym kroku nie zmieniano.

## Sprawdzenie

4.12.2026, z katalogu `safespot/`, `./gradlew :app:compileReleaseKotlin`. Kod wyjścia 0. Dodatkowo `compileDebugKotlin` też zakończył się kodem 0. Warunek biletu dotyczy wydania release. Emulatora nie uruchamiałam.

4.12.2026 Ania odebrała bilet i kazała wziąć następny.
