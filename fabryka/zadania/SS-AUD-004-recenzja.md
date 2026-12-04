# SS-AUD-004 – recenzja

Data: 4 grudnia 2026. Kod nie był poprawiany w tym kroku.

## Uwagi

1. Miejsce: sprawdzenie `minifyReleaseWithR8`. R8 skończył pracę i nie wypisał brakującej klasy. Zminifikowanej aplikacji nikt nie otworzył, więc nie widać, czy mapa i zapis zgłoszenia po skróceniu dalej działają. Skutek dla warunku: nazwane sprawdzenie przeszło. Działania na telefonie nie potwierdza.

2. Miejsce: `app/proguard-rules.pro`. Zostawione są `Sighting` i `GeoPoint`. Zapis do Firestore idzie mapą pól, nie przez te klasy jako modele biblioteki. Reguła i tak je zostawia, tak jak bilet każe.
