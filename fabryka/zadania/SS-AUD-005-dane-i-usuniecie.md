# SS-AUD-005 – Informacja o danych i usunięcie obserwacji

## Metryka

- ID: SS-AUD-005
- Stan: planowany
- Waga w raporcie: ważny
- Zgłoszenie: https://github.com/ABMeritoGdansk/safespot/issues/21

## Skutek

Ekran startowy i profil mówią, że zgłoszenie niesie lokalizację, a włączone powiadomienie zapisuje w chmurze token, środek obszaru i promień. Wyłączenie powiadomień usuwa dokument `watches` tej instalacji. Reguły na to usunięcie pozwalają. Tekst nie nazywa firmy ani podstawy prawnej, której źródło nie podaje.

## Gotowe, gdy

`./gradlew :app:testDebugUnitTest --tests pl.safespot.data.WatchDeleteRuleTest` z katalogu `safespot/` kończy się kodem 0.
