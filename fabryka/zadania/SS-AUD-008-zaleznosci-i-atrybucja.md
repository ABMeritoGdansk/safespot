# SS-AUD-008 – package-lock funkcji i atrybucja mapy

## Metryka

- ID: SS-AUD-008
- Stan: planowany
- Waga w raporcie: drobny
- Zgłoszenie: https://github.com/ABMeritoGdansk/safespot/issues/24

## Skutek

W `firebase/functions/` jest `package-lock.json` zgodny z `package.json`. Na mapie widać atrybucję OpenStreetMap. Pliku `LICENSE` nie dodaję: README mówi, że zespół nie wybrał licencji kodu.

## Gotowe, gdy

`npm ls --package-lock-only` w `firebase/functions/` kończy się kodem 0, a test `pl.safespot.data.MapAttributionTest` też.
