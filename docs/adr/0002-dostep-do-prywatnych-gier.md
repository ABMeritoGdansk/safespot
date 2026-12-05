# ADR-02 · Prywatne punkty gry są dostępne po zaproszeniu

**Zakres:** projekt docelowy po rundzie inwestorskiej (US-15, US-13, US-16, NFR-10).

## Kontekst

Tracker publicznych punktów pozwala mieszkańcom odczytać niedawne obserwacje bez konta. Prywatna gra wymaga odrębnej widoczności, punktów ważnych do 24 godzin i ograniczenia dostępu do zaproszonych osób. Publiczne statystyki grantowe mają obejmować obserwacje mieszkańców.

## Decyzja

Gra i jej punkty są w ścieżkach games/{gameId} i games/{gameId}/points/{pointId}. Klient przechodzi przez API z App Check. Reguły Firestore odrzucają bezpośredni odczyt i zapis tych ścieżek przez aplikację. Organizator tworzy grę i otrzymuje kod. API ogranicza próby wymiany kodu i zachowuje w bazie jego skrót. Po poprawnej wymianie wydaje ograniczone czasowo uprawnienie do konkretnej gry, powiązane z instalacją. Dostęp do punktu sprawdza uprawnienie przy każdym odczycie lub zapisie. Własność punktu jest sprawdzana osobno przy usuwaniu.

API przyjmuje współrzędne w granicach Gdańska, ważność do 24 godzin od zapisu i najwyżej 30 aktywnych punktów na grę. Serwer odrzuca modyfikację po wygaśnięciu uprawnienia. Widok gry jawnie opisuje jej punkty jako prywatne. Zdarzenie utworzenia punktu gry pozostaje w zakresie kolekcji gier. Publiczna mapa, publiczne powiadomienia, udostępnianie i statystyki US-13 korzystają wyłącznie z przepływu publicznych zgłoszeń.

## Konsekwencje

Prywatne i publiczne punkty mają odrębne zasady odczytu, retencji i agregacji. Dystrybucja kodu odbywa się w kanale organizatora. API musi weryfikować ważność kodu, ograniczać próby, egzekwować zakres uprawnienia i limit w operacji atomowej. Najważniejsze sprawdzenia to brak odczytu bez uprawnienia, brak odczytu innej gry, odrzucenie punktu o czasie 25 godzin i brak punktów prywatnych w statystykach grantowych.
