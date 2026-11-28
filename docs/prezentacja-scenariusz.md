# SafeSpot — scenariusz prezentacji sprzedażowej

Prezentacja: `SafeSpot-prezentacja-szablon-10.pptx`, 9 slajdów. Film: `SafeSpot-demo.mp4`, około 95 sekund, bez lektora. Film jest osobnym plikiem. Zapisz oba pliki w tym samym katalogu i sprawdź odtwarzanie przed zajęciami. Wystąpienie trwa orientacyjnie 5–6 minut, zależnie od tempa zespołu. Czas nie jest wymaganiem prowadzącego.

## Podział wystąpienia
Nazwiska i przydział slajdów ustala zespół. Proponowany podział: osoba A prezentuje problem i wartość (1–3), osoba B objaśnia działanie i film (4–6), osoba C przedstawia pilotaż i zamknięcie (7–9). Przy innym składzie podzielcie te same części bez zmiany narracji.

## 1. SafeSpot Gdańsk — około 20 sekund
„SafeSpot to aplikacja dla mieszkańców Gdańska, którzy chcą ostrzegać się o zaobserwowanych dzikach. Nasz prototyp pozwala szybko udostępnić miejsce i czas obserwacji innym osobom w okolicy.”

## 2. Wieczorny spacer — około 35 sekund
„Wyobraźcie sobie wieczorny spacer z psem. Ktoś z sąsiadów przed chwilą widział dzika, ale ta informacja do Was nie dotarła. Sam problem obecności dzików w mieście potwierdzają również materiały Urzędu Miejskiego. Wybraliśmy mały fragment tego problemu: prostą wymianę świeżych obserwacji między mieszkańcami.”
Przykład jest scenariuszem użycia. Nie przedstawiajcie go jako wywiadu z konkretnym mieszkańcem lub wyniku badania.

## 3. Jedno zgłoszenie — około 30 sekund
„Mieszkaniec otwiera mapę. Gdy zobaczy dzika, wybiera Dodaj i kategorię Dzik. Punkt pochodzi z bieżącej lokalizacji telefonu, a inne osoby odczytują ten sam zapis. Nie trzeba zakładać konta ani wpisywać komentarza.”

## 4. Aktualne obserwacje — około 30 sekund
„Zgłoszenie pokazuje czas i miejsce obserwacji oraz obszar 50 metrów wokół punktu. Pozostaje aktywne przez dwie godziny. To informacja od innego mieszkańca, bez potwierdzenia przez służby. Pusta mapa nie oznacza, że teren jest bezpieczny.”

## 5. Film — około 95 sekund
Przełączcie się do `SafeSpot-demo.mp4` i odtwórzcie go na pełnym ekranie. Film pokazuje emulator Androida i kontrolowane dane testowe. To nie jest zapis prawdziwej obserwacji dzika.

Komentarz podczas filmu: „Widzimy mapę okolicy. Wybieramy Dodaj i kategorię. Po zapisaniu pojawia się obszar zgłoszenia. Szczegóły podają czas i współrzędne. Możemy też ukryć kategorię w filtrze oraz przejrzeć profil i ustawienia obserwacji.”

Film dokumentuje rzeczywistą główną ścieżkę wcześniejszego kandydata z tej samej sesji. Późniejsze poprawki błędów formularza i limitu czasu GPS mają osobne dowody. Nie używajcie filmu jako dowodu testu finalnego APK na telefonie.

## 6. Zakres pierwszej wersji — około 25 sekund
„Pierwsza wersja ma jedno miasto, jeden typ zgłoszenia i Androida. Świadomie nie dodajemy teraz zdjęć, wyznaczania tras ani integracji z miastem. Pozwala to skupić prototyp na jednym kompletnym scenariuszu.”

## 7. Propozycja pilotażu — około 30 sekund
„Potencjalnym partnerem może być rada dzielnicy albo zarządca osiedla. Proponujemy ograniczony pilotaż w jednej społeczności. Partner pomaga dotrzeć do mieszkańców, a zespół zbiera uwagi i sprawdza przydatność aplikacji.”
Nie deklarujcie istniejącej współpracy ani ceny. Nie ma dowodu na zawartą umowę, przychody lub gotowość mieszkańców do płacenia.

## 8. Wartość informacji — około 25 sekund
„Chcemy sprawdzić, czy mieszkaniec potrafi samodzielnie odczytać i dodać zgłoszenie, czy wraca do aplikacji oraz czy informacja pomaga mu podjąć decyzję przed spacerem. Tych wyników jeszcze nie zmierzyliśmy.”

## 9. Dołącz do pilotażu — około 20 sekund
„Mamy działający prototyp i szukamy pierwszej społeczności do pilotażu. Proponujemy wspólnie sprawdzić, czy proste ostrzeżenie od sąsiada przydaje się przed spacerem.”

## Odpowiedzi na pytania

**Czy aplikacja gwarantuje bezpieczeństwo?** Nie. Pokazuje niepotwierdzone obserwacje. Dziki mogą się przemieszczać, a brak punktów nie oznacza braku zwierząt.

**Dlaczego punkt znika?** Po dwóch godzinach staje się mniej aktualny. Czas pochodzi z konfiguracji obszaru. System wyklucza wygasły punkt z aktywnej mapy.

**Co z fałszywymi zgłoszeniami?** Prototyp ma limit i podstawową walidację. Ochrona przed celowym obchodzeniem ograniczeń oraz moderacja wymagają dalszej pracy przed publicznym wdrożeniem.

**Czy działa na iPhonie?** Obecny prototyp jest natywną aplikacją Android. Wersja iOS jest osobnym następnym etapem.

**Czy można zainstalować bez sklepu?** Dla Androida przygotowano podpisany APK. Dostęp do Firebase spoza Google Play zależy od konfiguracji App Check i testu telefonu. Stan wydania opisują dokumenty instalacji i weryfikacji.

**Czy mamy klientów lub wyniki?** Mamy prototyp, projekt rozwiązania i demonstrację. Pilotaż oraz pomiary użyteczności są propozycją kolejnego kroku.
