# SafeSpot — weryfikacja prototypu

Data: 28 listopada 2026 r. Środowisko: emulator Android `emulator-5554`, pakiet `pl.safespot`, prywatny Firebase `safespot-gdansk`, OpenFreeMap. Testy używały kontrolowanych punktów i nie dokumentują obserwacji prawdziwych zwierząt.

## Wynik dla zadania
Problem, projekt z granicami MVP, kod prototypu, prezentacja i demonstracja mają osobne artefakty. Prezentację ustną przeprowadza zespół. Gotowość demonstracji na zajęciach jest inną oceną niż gotowość do publicznego wdrożenia lub dystrybucji na dowolny telefon.

## Wykonane sprawdzenia
| Sprawdzenie | Wynik i zakres dowodu | Źródło |
|---|---|---|
| Kompilacja Android | `assembleDebug` oraz `testDebugUnitTest` zakończone powodzeniem | `dowody/2026-11-28/build-final.log` |
| Granica wygaśnięcia | 2 testy JVM: punkt przed, dokładnie w i po `expiresAt`, zestaw mieszany | raporty JUnit w `safespot/app/build/test-results/testDebugUnitTest/` |
| Udane zgłoszenie | Interfejs potwierdził zapis, pojawił się punkt i szczegóły. Niezależny odczyt Firestore potwierdził nowy dokument, równy czas obserwacji i zgłoszenia oraz pusty opis | `demo.log`, `demo-details.png`, `cloud-created.json` |
| Ostateczny kod: zapis i restart | Potwierdzenie zapisu, 1 nowy dokument, szczegóły tego punktu po restarcie i brak ekranu pierwszego uruchomienia | `final-success.log`, `final-saved.png`, `final-restart-details.png` |
| Filtr kategorii | Wyłączenie „Dzik” ukryło punkty i wyświetliło informację o braku wybranej kategorii | `demo.log`, `demo-filter.png` |
| Nawigacja | Ekran Info, formularz, Profil i Ustawienia przeszły w rzeczywistym interfejsie | `demo.log`, film |
| Szósta próba w godzinie | Widoczny komunikat limitu, łącznie powstało 5 punktów testowych | `negative-final.log`, `sixth-rejected.png` |
| Punkt poza Gdańskiem | Ustawienie pozycji emulatora w Warszawie zakończyło się widocznym odrzuceniem | `negative-final.log`, `outside-rejected.png` |
| Wygaśnięcie w działającym UI | Operator nadał pięciu własnym punktom testowym wspólne wygaśnięcie w najbliższej przyszłości. Bez ręcznego odświeżania mapa stała się pusta, a otwarte szczegóły zniknęły | `final-check.log`, `expiry-before.png`, `expiry-after.png` |
| Brak sieci | Po lokalnym wyłączeniu łączności emulatora odświeżenie pokazało komunikat błędu, bez awarii. Łączność przywrócono | `final-check.log`, `offline-refresh.png` |
| Sprzątanie testów | Usunięto 5 dokładnie wskazanych rekordów i ich wpisy limitu. W bazie pozostało 9 wcześniejszych rekordów. Dodatkowy test finalnego zapisu również posprzątał własny pojedynczy rekord | `final-check.log` |
| Podpis APK | `apksigner verify --print-certs` zakończony powodzeniem; pakiet `pl.safespot`, wersja 0.1 / kod 1 | `apk-signature.txt`, `apk-metadata.txt`, `SHA256SUMS.txt` |
| Pakowanie wersji beta | `assembleRelease` zakończone powodzeniem po jawnym wyłączeniu z tego uruchomienia niedostępnych zadań Lint | `build-release-packaging.log` |
| Firebase dla APK spoza sklepu | Po zatwierdzeniu zastosowano ustawienia i odczytano je ponownie. Certyfikat zarejestrowany, Firestore nadal ENFORCED. Nie jest to test telefonu | `appcheck-sideload.json` |
| Prezentacje | Dwie alternatywne wersje po 10 slajdów; sprawdzenie pakietu, geometrii, czcionek i ponownego importu Artifact Tool | `story-candidate/partner/validation-v2.json`, `story-candidate/inwestor/validation-v2.json` |

Wygasanie w UI sprawdzono przez administracyjnie przygotowane dane testowe. Ten test nie dowodzi, że klient lub reguły akceptują dowolny czas wygaśnięcia. Zwykłe zgłoszenie nadal ma czas wynikający z konfiguracji workspace. Przesłanka poprawnego naliczenia 120 minut pochodzi z oddzielnego rzeczywistego zapisu i odczytu rekordu.

## Film i wersje
Film `SafeSpot-demo.mp4` zawiera rzeczywistą ścieżkę dodania, szczegółów, filtra i profilu, zarejestrowaną wcześniej w tej samej sesji. Późniejsze poprawki widoczności błędów formularza i czasu oczekiwania na GPS mają osobne logi i zrzuty. Film nie jest testem końcowego APK na fizycznym telefonie.

Końcowa wersja debug i podpisany wariant release korzystają z tego samego źródła aplikacji, ale innego dostawcy App Check w emulatorze i na telefonie. Wniosku o działaniu release na telefonie nie można wyprowadzić z sukcesu wersji debug w emulatorze.

## Sprawdzenia niewykonane i ograniczenia
- Android Lint nie uruchomił się w trybie offline z powodu braku `lint-gradle:32.4.1`. Nie jest zaliczony. Pakowanie beta nie naprawia ani nie ukrywa tej luki.
- Podpisany APK nie był instalowany na fizycznym telefonie grupy. Konfigurację App Check dla instalacji spoza Google Play zastosowano po konkretnej zgodzie użytkowniczki. Kontrolny odczyt potwierdził certyfikat, `allowUnrecognizedVersion=true`, `MEETS_DEVICE_INTEGRITY` i Firestore `ENFORCED` (`appcheck-sideload.json`). To dowód konfiguracji, niezależny od fizycznego testu atestacji telefonu.
- Nie wykonano macierzy dostarczenia push na innym fizycznym urządzeniu: wewnątrz promienia, poza nim, wyłączona obserwacja i aplikacja w tle. Istnienie funkcji serwerowej nie dowodzi dostarczenia komunikatu.
- Nie wykonano osobnego uruchomienia drugiego klienta Android. Niezależny odczyt bazy potwierdza trwałość współdzielonych danych, ale nie zastępuje testu drugiej aplikacji.
- Nie wykonano pełnych testów adversarial reguł Firestore. Znane ograniczenia licznika, powiązania instalacji i granicy miasta są opisane w projekcie.
- Test błędu odświeżania nie jest testem nieudanego pierwszego pobrania stylu i kafelków mapy. W kodzie obsłużono zdarzenie błędu MapLibre, bez osobnego dowodu tego konkretnego przypadku.
- Nie wykonano testu cofnięcia uprawnienia na fizycznym urządzeniu. Kontrola uprawnienia jest w ścieżce zapisu i pobrania pozycji.

## Powiązanie szczegółowego zakresu
| Wymagania | Ocena |
|---|---|
| FR-01 | Mapa i lokalizacja działają w emulatorze; osobny test błędu pierwszego pobrania mapy pozostaje niewykonany |
| FR-02–FR-03 | Punkty, szczegóły, filtr i wygaśnięcie mają dowód UI; łączenie wielu obszarów potwierdza implementacja, bez oddzielnego pomiaru geometrycznego |
| FR-04–FR-07 | Rzeczywisty zapis, wybór kategorii, odświeżenie, wygaśnięcie i odrzucenie pozycji poza miastem mają dowody |
| FR-08 | Limit zwykłego klienta ma dowód; pełna odporność na zmodyfikowanego klienta nie jest deklarowana |
| FR-09–FR-10 | Nawigacja i powrót do zasad mają dowód; reset do pierwszego uruchomienia nie był wykonywany na danych użytkowniczki |
| FR-11 | Implementacja oraz ekran obserwacji są obecne. Dostarczenie push pozostaje niezweryfikowane |
| NFR-01–NFR-08 | Kotlin/Android, walidacja, brak konta i odczyt/zapis Firestore są potwierdzone w podanym środowisku. Granice bezpieczeństwa i dystrybucji są jawne |

## Interpretacja nieudanych prób automatyzacji
Wczesne sprawdzenia restartu nie czekały na gotowość mapy. Pierwszy test limitu nie widział komunikatu zasłoniętego przez modalny formularz. Te logi zachowano jako historię. Nie stanowią przejścia wymagań. Po poprawce komunikatu końcowe `negative-final.log` potwierdza oczekiwane odrzucenia. Stany niezaobserwowane pozostają niezweryfikowane.

## Końcowa prezentacja na szablonie

Po dostarczeniu pięciu źródeł przez użytkowniczkę wybrano Presentation 10 i przygotowano `SafeSpot-prezentacja-szablon-10.pptx`. Zachowano styl oraz dziewięć źródłowych układów. Ramkę zdjęcia na slajdzie 2 świadomie dostosowano do proporcji telefonu, a zdjęcie na slajdzie 3 zastąpiono natywnie wykadrowaną mapą. Walidator zwrócił 5 ostrzeżeń o dekoracjach i zdjęciach wychodzących nieznacznie poza krawędź; ich transformacje są zgodne z oryginalnymi elementami szablonu. Obrazy wszystkich slajdów obejrzano. Osobny przegląd jest w `review-template.md`. Starszy plik prezentacji jest historyczny.

## Aktualne prezentacje ze storytellingiem

Po informacji zwrotnej Ani zmieniono szablon na Presentation 7 i opracowano dwie wersje: dla partnera lokalnego i dla inwestora. Obie mają po 10 slajdów, notatki prelegenta i osobne scenariusze. Film odtwarzamy na slajdzie 6. Wersja inwestorska służy rozmowie o walidacji modelu przed finansowaniem, nie deklaruje wyników ani uzgodnionej oferty inwestycyjnej. Kontrole pakietu, układu, źródłowych czcionek i ponownego importu przeszły bez błędów i ostrzeżeń. Osobno obejrzano wszystkie różne slajdy i potwierdzono identyczność wspólnych slajdów 1–7. Nie przeprowadzono próby wystąpienia zespołu ani kontroli natywnej w PowerPoint. Receipts: `story-candidate/partner/validation-v2.json`, `story-candidate/inwestor/validation-v2.json`. Niezależny przegląd: `review-story.md`.
