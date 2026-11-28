# SafeSpot — inwestor: walidacja przed finansowaniem

Prezentacja: `SafeSpot-prezentacja-inwestor-v2.pptx`, 10 slajdów. Film `SafeSpot-demo.mp4` jest osobny, bez lektora, trwa około 95 sekund. Odtwórz go na slajdzie 6. Pliki trzymaj w jednym katalogu. Obie wersje są alternatywami, nie łącz ich w jeden pokaz.

Wystąpienie zajmie orientacyjnie 6–7 minut z filmem. To szacunek, nie zmierzony czas wystąpienia zespołu. Przed zajęciami przećwiczcie tekst na głos, odtwórzcie film i sprawdźcie czas. Skracajcie wypowiedź, a nie powiększajcie ilość tekstu na slajdach.

Główna myśl: informacja od sąsiada może pomóc przygotować się do spaceru.

Proponowany podział: osoba A prowadzi spacer i pokazuje wartość (1–4), osoba B objaśnia aktualność i demonstruje produkt (5–7), osoba C przedstawia propozycję współpracy i zamyka historię (8–10). Zespół ustala nazwiska i przydział.

## 1. SafeSpot Gdańsk

SafeSpot powstał dla mieszkańców Gdańska. Zamiast zaczynać od listy funkcji, przenieśmy się na krótki wieczorny spacer.

## 2. Wychodzisz po zmroku

Wyobraźcie sobie zwykły powrót do domu po zmroku. Znacie drogę. Nie wiecie jednak, że ktoś przed chwilą widział dzika przy chodniku. [Krótka pauza.] Co zmieniłaby informacja od sąsiada przed wyjściem? To scenariusz, nie zapis prawdziwego zdarzenia ani wynik badań. Ilustrację wygenerowano narzędziem imagegen, prompt w assets/prompt.txt.

## 3. Sąsiad widział je chwilę wcześniej

W tym przykładzie informacja już istnieje. Zobaczył to sąsiad. Wybraliśmy wąski problem: jak udostępnić jego niedawną obserwację innym mieszkańcom w okolicy? Nie obiecujemy rozwiązania całego problemu dzików w mieście. Skupiamy się na wymianie informacji.

## 4. Obserwacja na wspólnej mapie

SafeSpot przenosi zgłoszenie na wspólną mapę. Mieszkaniec odczytuje miejsce i czas. Dodając obserwację, wybiera kategorię, a telefon podaje bieżącą lokalizację. Nie zakłada konta. Zrzut przedstawia prawdziwy prototyp i kontrolowane dane testowe, nie rzeczywistą obserwację. Źródło: dowody/2026-11-28/demo-saved.png. Podkład OpenFreeMap, dane OpenStreetMap.

## 5. Jak długo informacja pozostaje przydatna?

Dzik może się przemieścić. Dlatego pokazujemy niedawną obserwację z jej czasem, a nie obietnicę, że zwierzę nadal tam jest. Zgłoszenie pozostaje widoczne przez 120 minut i oznacza obszar 50 metrów wokół punktu. Promień jest elementem prezentacji zgłoszenia, nie ustalonym bezpiecznym dystansem. Obserwacji nie weryfikują służby. Pusta mapa nie oznacza bezpiecznego terenu. Źródło: SafeSpot.md i implementacja prototypu.

## 6. Tak działa SafeSpot

Odtwórz SafeSpot-demo.mp4 na pełnym ekranie. Film trwa około 95 sekund. Komentarz: Widzimy mapę. Mieszkaniec wybiera kategorię i dodaje obserwację. Zgłoszenie pojawia się na mapie, a szczegóły pokazują miejsce i czas. Filtr pozwala ukryć kategorię. Profil zawiera ustawienia obszaru obserwacji. Film przedstawia emulator Androida i kontrolowane dane testowe. Źródła własne: SafeSpot-demo.mp4 i dowody/2026-11-28/demo-add.png.

## 7. Działający prototyp na Androida

Zbudowaliśmy natywny prototyp na Androida. Obsługuje mapę, dodanie zgłoszenia i szczegóły. Ograniczenie do jednego miasta i kategorii pozwoliło domknąć główną ścieżkę. Przygotowaliśmy podpisany APK do instalacji bez sklepu. Przed pilotażem potrzebne są testy na fizycznych telefonach, w tym dostarczania powiadomień. Zdjęcia, komentarze, moderacja, integracje miejskie, planowanie tras oraz iOS pozostają poza pierwszą wersją. Źródło własne: dowody/2026-11-28/final-restart-details.png, szczegóły testowego zgłoszenia po restarcie emulatora.

## 8. Kto skorzysta, kto może zapłacić?

Korzyść dla mieszkańca to dostęp do niedawnych obserwacji w okolicy. Hipoteza biznesowa zakłada bezpłatne korzystanie przez mieszkańców i finansowanie lokalnej usługi przez zarządcę osiedla. Trzeba sprawdzić, czy zarządca widzi w niej wartość i czy chce za nią zapłacić. Nie mamy potwierdzonego płatnika, ceny, umowy ani przychodów. Rada dzielnicy może pomóc rekrutować, ale nie zakładamy automatycznie, że będzie kupującym.

## 9. Wartość wymaga regularnych zgłoszeń

Największa niewiadoma to regularne użycie. Bez świeżych zgłoszeń mapa ma ograniczoną wartość. Przed dalszym finansowaniem chcemy sprawdzić powroty użytkowników, przydatność informacji i gotowość partnera do zapłaty. Oszacujemy koszty infrastruktury, wsparcia i ochrony przed nadużyciami. Prototyp ma ograniczenia zabezpieczeń, a moderacja jest poza MVP. Publiczne wdrożenie wymaga dalszych prac i testów. Nie mamy danych do rzetelnej wyceny inwestycji lub prognozy przychodów.

## 10. Przed kolejnym spacerem

Wracamy do spaceru: wartość powstaje, gdy obserwacja sąsiada dociera do kogoś, kto jej potrzebuje. Mamy prototyp i proponujemy sprawdzić to w jednej społeczności. Zapraszamy do rozmowy o wsparciu pilotażu. Dopiero uzgodniony zakres, koszty i wyniki pozwolą przygotować propozycję dalszego finansowania.

## Pytania po pokazie

**Czy aplikacja zapewnia bezpieczeństwo?** Nie. Pokazuje niezweryfikowane obserwacje. Pusta mapa nie oznacza braku dzików. Promień 50 m nie jest zalecanym bezpiecznym dystansem.

**Czy działa na fizycznych telefonach?** Przygotowano podpisany APK i konfigurację dostępu spoza sklepu. Instalacja, App Check i powiadomienia na fizycznym telefonie wymagają jeszcze sprawdzenia. Film pochodzi z emulatora.

**Czy pokaz dowodzi jakości finalnego APK?** Film dokumentuje główną ścieżkę wcześniejszego kandydata. Finalne źródło ma osobne dowody działania w emulatorze. Nie wyciągamy z filmu wniosku o przetestowaniu telefonu ani dostarczeniu push.

**Czy są klienci lub przychody?** Nie mamy potwierdzonych klientów, przychodów ani gotowości do zapłaty. Propozycja pilotażu i model płatnika wymagają weryfikacji.

**Dlaczego nie podajemy kwoty inwestycji?** Nie ma jeszcze uzgodnionego zakresu pilotażu ani danych o jego kosztach. Wersja dla inwestora otwiera rozmowę o walidacji, nie stanowi pełnej oferty finansowania.

**Co z fałszywymi zgłoszeniami?** Prototyp ma podstawową walidację i limity. Ochrona przed celowym obchodzeniem ograniczeń i moderacja wymagają dalszej pracy przed publicznym wdrożeniem.

## Źródła obrazu i narracji

Projekt i prototyp SafeSpot, własne zrzuty emulatora, szablon Presentation 7 przekazany przez Anię. Ilustracja wieczornego spaceru jest fikcyjna, wykonana wbudowanym imagegen. Nie jest zdjęciem prawdziwego zdarzenia. Plik: `../dowody/2026-11-28/story-candidate/assets/wieczorny-spacer.png`. Prompt: `../dowody/2026-11-28/story-candidate/assets/prompt.txt`. Standard narracji: `presentation-storytelling-standard.md` w katalogu głównym MEGA.
