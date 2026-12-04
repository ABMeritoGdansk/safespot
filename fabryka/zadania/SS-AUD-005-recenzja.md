# SS-AUD-005 – recenzja

Data: 4 grudnia 2026. Kod nie był poprawiany w tym kroku.

## Uwagi

1. Miejsce: `firebase/firestore.rules`, `allow delete` przy `watches`. Usunąć dokument może każdy, kto zna identyfikator instalacji. Zapisać nowy token bez sekretu z telefonu nadal nie może. Skutek dla warunku: nazwane sprawdzenie przeszło. Reguły nie są w chmurze.

2. Miejsce: `WatchDeleteRuleTest`. Test czyta pliki. Nie wyłącza powiadomień na telefonie.
