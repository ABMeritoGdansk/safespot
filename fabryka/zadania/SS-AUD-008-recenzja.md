# SS-AUD-008 – recenzja

Data: 4 grudnia 2026. Kod nie był poprawiany w tym kroku.

## Uwagi

1. Test atrybucji czyta pliki. Aplikacji nie otwierano. Przypadek zrzutu przed zmianą i po niej nie obejmuje tego repozytorium studenckiego, więc pary zrzutów nie ma. Na stronie https://maplibre.org/maplibre-compose/controls/ jest zdanie: „Attribution is shown collapsed.” Domyślny przycisk biblioteki zostaje. Obok niego, na dole mapy, jest napis „© OpenStreetMap” z linkiem do strony praw autorskich. Na stronie https://www.openstreetmap.org/copyright jest zdanie: „You are free to copy, distribute, transmit and adapt our data, as long as you credit OpenStreetMap and its contributors.”

2. `package-lock.json` powstał przy Node 25.9.0. `package.json` prosi o Node 22. `npm` wypisał ostrzeżenie o silniku i dokończył zapis. `npm ls` pokazał `firebase-admin@13.10.0` i `firebase-functions@6.6.0`. To samo polecenie zgłosiło 9 umiarkowanych podatności. Tego biletu ich nie rusza. Funkcji nie wysłano do Firebase.

3. Pliku `LICENSE` nie ma. README dalej mówi, że zespół nie wybrał licencji kodu.
