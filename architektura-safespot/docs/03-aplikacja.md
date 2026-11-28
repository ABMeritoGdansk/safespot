## Gdzie zmieniają się zasady zgłoszenia

Mieszkaniec ma dodać obserwację tam, gdzie znajduje się urządzenie, i odczytać aktualne punkty. Widok rozdziela logiczne odpowiedzialności aplikacji, a nie jej pełną listę klas. Pomaga ustalić, które części trzeba zmienić i sprawdzić przy zmianie zasad.

![Odpowiedzialności aplikacji Android](embed:SS-Komponenty)

Strzałki pokazują działania użytkownika i wywołania w aplikacji. Relacja od zapisu do widoczności jawnie oznacza przekazanie odczytanych danych do oceny aktualności. Repozytorium zgłoszeń odpowiada za odczyt bazy; lokalna reguła widoczności nie wykonuje osobnego połączenia sieciowego.

Dodanie kontroluje uprawnienie lokalizacji, jej świeżość, kategorię i granicę miasta. Kod pobiera pozycję przed wysyłką, odrzuca lokalizację starszą niż 30 sekund i nie używa przesunięcia kamery jako punktu zgłoszenia. Mieszkaniec nie wpisuje komentarza ani osobnego czasu obserwacji.

Aktualność działa na podstawie zapisanego czasu wygaśnięcia. Lokalny cykl w modelu widoku usuwa wygasłe zgłoszenia i zamyka ich szczegóły, nawet bez nowego zdarzenia z bazy. Filtr kategorii zmienia widok, nie usuwa dokumentów.

Pełny wielokąt Gdańska sprawdza klient. Reguły Firestore sprawdzają prostokąt współrzędnych. Nie jest to pełna walidacja granicy administracyjnej po stronie serwera. Aplikacja wysyła pusty opis; reguły dopuszczają do 280 znaków. Obie różnice pozostają jawne i nie zostały naprawione samą zmianą dokumentacji.

Zmiana wymaganych pól dotyczy formularza, przebiegu dodania i reguł bazy. Zmiana czasu widoczności wymaga edycji konfiguracji obszaru przez operatora; aplikacja odczyta ją dla nowych zgłoszeń. Koszt utrzymania wynika z kontroli spójności tych miejsc, nie z samego narysowania diagramu.
