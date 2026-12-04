# SS-AUD-005 – Informacja o danych i usunięcie obserwacji

## Metryka

- ID: SS-AUD-005
- Stan: zrobione (odebrane przez Anię 4.12.2026)
- Waga w raporcie: ważny
- Zgłoszenie: https://github.com/ABMeritoGdansk/safespot/issues/21

## Skutek

Ekran startowy i profil mówią, że zgłoszenie niesie lokalizację, a włączone powiadomienie zapisuje w chmurze token, środek obszaru i promień. Wyłączenie powiadomień usuwa dokument `watches` tej instalacji. Reguły na to usunięcie pozwalają. Tekst nie nazywa firmy ani podstawy prawnej, której źródło nie podaje.

## Gotowe, gdy

`./gradlew :app:testDebugUnitTest --tests pl.safespot.data.WatchDeleteRuleTest` z katalogu `safespot/` kończy się kodem 0.

## Przebieg

- 4.12.2026: bilet wzięty po odbiorze SS-AUD-004.
- 4.12.2026: [recenzja](SS-AUD-005-recenzja.md). Kodu w tym kroku nie zmieniano.

## Sprawdzenie

4.12.2026, z katalogu `safespot/`, polecenie z warunku „gotowe, gdy”. Kod wyjścia 0. Razem z nim przeszedł też `WatchWriteRuleTest`. Reguł nie wysłano do Firebase.

4.12.2026 Ania odebrała bilet i kazała wziąć następny.
