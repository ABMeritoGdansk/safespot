# SS-AUD-008 – package-lock funkcji i atrybucja mapy

## Metryka

- ID: SS-AUD-008
- Stan: zrobione (odebrane przez Anię 4.12.2026)
- Waga w raporcie: drobny
- Zgłoszenie: https://github.com/ABMeritoGdansk/safespot/issues/24

## Skutek

W `firebase/functions/` jest `package-lock.json` zgodny z `package.json`. Na mapie widać atrybucję OpenStreetMap. Pliku `LICENSE` nie dodaję: README mówi, że zespół nie wybrał licencji kodu.

## Gotowe, gdy

`npm ls --package-lock-only` w `firebase/functions/` kończy się kodem 0, a test `pl.safespot.data.MapAttributionTest` też.

## Przebieg

- 4.12.2026: bilet wzięty po odbiorze SS-AUD-007.
- 4.12.2026: [recenzja](SS-AUD-008-recenzja.md). Kodu w tym kroku nie zmieniano.

## Sprawdzenie

4.12.2026, w `firebase/functions/`, `npm ls --package-lock-only` zakończyło się kodem 0. Z katalogu `safespot/` test `pl.safespot.data.MapAttributionTest` też zakończył się kodem 0.

4.12.2026 Ania odebrała bilet. Kolejka z raportu jest pusta.
