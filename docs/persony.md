# Persony SafeSpot i propozycja wartości

## Status i podstawa

To **proto-persony — hipotezy projektowe**, a nie wyniki wywiadów. Profile wynikają z problemu zgłoszonego przez zespół, zakresu produktu i propozycji pilotażu. Nie mamy danych potwierdzających częstość tych zachowań, reprezentatywność segmentów ani gotowość do zapłaty. Nazwy opisują sytuacje, nie prawdziwe osoby. Nie przypisujemy personom wieku, dochodów ani fikcyjnych wypowiedzi.

Opracowanie autorskie inspirowane [Persona Canvas BMI](https://businessmodelsinc.com/inspiration/tools/canvases/persona-canvas) i [Value Proposition Canvas BMI](https://businessmodelsinc.com/inspiration/tools/canvases/value-proposition-canvas). Druga metoda została opracowana przez Alexandra Osterwaldera i Strategyzer. Dokument adaptuje podejście do projektu; nie jest kopią oryginalnych plansz.

## P-01 Mieszkanka sprawdzająca okolicę przed spacerem

**Rola:** użytkowniczka odczytująca mapę. **Status:** hipoteza. Persona pierwszoplanowa dla odczytu.

- **Kontekst:** przygotowuje się do wieczornego spaceru z psem. Potrzebuje informacji dotyczącej najbliższej okolicy, zanim wyjdzie.
- **Zadanie i cel:** sprawdzić, czy ktoś niedawno zgłosił dzika w pobliżu, i samodzielnie zdecydować o spacerze.
- **Obecny sposób działania:** hipotetycznie polega na własnych obserwacjach i rozmowach z sąsiadami. Wymaga sprawdzenia w wywiadzie.
- **Trudność:** zasłyszana informacja może nie zawierać dokładnego miejsca lub czasu. Nie wiadomo, czy nadal jest użyteczna.
- **Oczekiwana korzyść:** szybki odczyt niedawnej obserwacji bez zakładania konta.
- **Obawy i bariery:** fałszywe zgłoszenia, stary punkt, niezrozumiały symbol, przekonanie, że pusta mapa oznacza bezpieczeństwo.
- **Scenariusz:** otwiera mapę, wybiera punkt, sprawdza czas i współrzędne. Traktuje je jako informację pomocniczą, a nie potwierdzenie obecności lub nieobecności zwierzęcia.
- **Konsekwencja dla produktu:** widoczny czas, proste szczegóły, wygasanie i jasne zastrzeżenie. Powiązane wymagania: FR-01, FR-02, FR-03, FR-05, FR-10.

**Sprawdzenie hipotezy:** zapytać o ostatni spacer, podczas którego informacja o dzikach miała znaczenie, oraz o faktyczny sposób jej zdobycia. W zadaniu z testowym punktem obserwować, czy uczestniczka samodzielnie odczyta czas i wyjaśni znaczenie pustej mapy. Hipotezę podważa brak takiej potrzeby lub niezrozumienie informacji mimo poprawnego odczytu.

## P-02 Mieszkaniec przekazujący własną obserwację

**Rola:** użytkownik dodający punkt; ta sama osoba może występować również jako P-01. **Status:** hipoteza. Persona pierwszoplanowa dla zgłaszania.

- **Kontekst:** zauważa dzika podczas przejścia przez okolicę. Chce przekazać sąsiadom krótką informację.
- **Zadanie i cel:** zapisać obserwację we właściwym miejscu bez przygotowywania opisu i konta.
- **Obecny sposób działania:** hipotetycznie pisze do sąsiadów albo nie przekazuje informacji dalej. Nie potwierdzono tego badaniem.
- **Trudność:** wpisywanie szczegółów może zniechęcać; odbiorcom trudno odtworzyć lokalizację z opisu.
- **Oczekiwana korzyść:** krótki formularz, bieżąca pozycja i jednoznaczny wynik zapisu.
- **Obawy i bariery:** udostępnienie lokalizacji, brak zgody na GPS, brak sieci, niepewność, czy punkt już powstał.
- **Scenariusz:** wybiera Dodaj, kategorię Dzik i zatwierdza zgłoszenie. Przy błędzie odczytuje komunikat. Nie zgłasza obserwacji z odległego miejsca lub innego czasu.
- **Konsekwencja dla produktu:** aktualna pozycja, walidacja granicy, brak obowiązkowego komentarza, widoczny komunikat powodzenia lub odmowy. Powiązane wymagania: FR-04, FR-07, FR-08, NFR-03, NFR-04, NFR-06.

**Sprawdzenie hipotezy:** zapytać o ostatnią rzeczywistą obserwację i komu uczestnik ją przekazał. Na danych testowych sprawdzić samodzielne dodanie i rozpoznanie odrzucenia. Hipotezę podważa odmowa użycia lokalizacji, brak motywacji do zgłaszania lub częsta potrzeba zgłoszenia dopiero po odejściu — obecne MVP tego nie obsługuje.

## P-03 Zarządczyni osiedla rozważająca pilotaż

**Rola:** potencjalna partnerka rekrutacji i hipoteza płatnika, nie użytkowniczka panelu administracyjnego. **Status:** hipoteza biznesowa. Nie ma potwierdzonego klienta ani umowy.

- **Kontekst:** rozważa udostępnienie narzędzia jednej społeczności i musi ustalić odpowiedzialność za wsparcie mieszkańców.
- **Zadanie i cel:** ocenić, czy mieszkańcy korzystają z informacji i czy pilotaż uzasadnia wysiłek organizacyjny.
- **Obecny sposób działania:** sposób zbierania sygnałów od mieszkańców i istniejące kanały komunikacji wymagają ustalenia w rozmowie.
- **Trudność:** nieznane zainteresowanie, koszt obsługi i ryzyko potraktowania aplikacji jako oficjalnego systemu bezpieczeństwa.
- **Oczekiwana korzyść:** ograniczony pilotaż z uzgodnionymi zasadami, możliwością oceny użycia i zebraniem uwag.
- **Obawy i bariery:** fałszywe punkty, odpowiedzialność za treść, brak moderacji, koszty i niewystarczająca aktywność mieszkańców.
- **Scenariusz:** uzgadnia z zespołem zakres pilotażu, pomaga zaprosić uczestników i ocenia rezultaty. Nie otrzymuje nieistniejącego panelu, raportów automatycznych ani integracji miejskiej.
- **Konsekwencja dla projektu:** potrzebne są ustalenia organizacyjne i walidacja modelu finansowania. To działania pilotażowe, nie nowe funkcje MVP. Ograniczenia FR-08 i wyłączenia zakresu muszą być znane partnerce.

**Sprawdzenie hipotezy:** poznać ostatni podobny pilotaż, sposób zatwierdzania zakupu, budżet i osobę podejmującą decyzję. Sygnałem zainteresowania jest konkretny uzgodniony krok organizacyjny; deklaracja sympatii do pomysłu nie dowodzi popytu. Brak właściciela, zgody na rekrutację lub uzasadnienia wydatku podważa hipotezę płatnika.

## Mapa potrzeb i oferty

Kolejność jest robocza: najpierw odczyt i zgłoszenie, potem ocena pilotażu. Nie jest rankingiem ustalonym w badaniu.

| Persona i zadanie | Trudność lub oczekiwany rezultat | Oferta w obecnym zakresie | Granica i walidacja |
| --- | --- | --- | --- |
| P-01: sprawdzić okolicę | Brak czasu i miejsca w zasłyszanej informacji | Mapa, szczegóły i czas zgłoszenia | Obserwacje nie są weryfikowane; sprawdzić poprawne rozumienie informacji. |
| P-01: odczytać niedawne punkty | Nieaktualna obserwacja | Widoczność przez 120 minut | Dziki mogą się przemieścić wcześniej; brak punktu nie oznacza bezpieczeństwa. |
| P-02: ostrzec sąsiadów | Wysiłek opisania miejsca | Zgłoszenie z bieżącej lokalizacji, bez konta i komentarza | Nie działa jako zgłoszenie późniejsze lub z innego miejsca; zbadać znaczenie tego ograniczenia. |
| P-02: poznać wynik zapisu | Niepewność po błędzie | Potwierdzenie lub komunikat odmowy | Utrata odpowiedzi może pozostawić niepewny wynik; ponowienie może utworzyć duplikat. |
| P-03: ocenić sens pilotażu | Nieznane użycie i koszt wsparcia | Prototyp i propozycja współpracy z zespołem | Brak potwierdzonej gotowości do zapłaty; potrzebne rozmowy i pomiary. |

Powiadomienia są zaprojektowane jako opcjonalna obserwacja obszaru 200–5000 m (FR-11). Ich dostarczenie na fizycznym telefonie pozostaje niezweryfikowane. Nie są podstawą obietnicy skutecznego ostrzeżenia.

## Niewiadome przed pilotażem

Należy ustalić, czy mieszkańcy wracają do aplikacji, czy pojawia się wystarczająco dużo rzeczywistych zgłoszeń, jak rozumieją ich aktualność i czy partner widzi uzasadnienie finansowania. Nie zmierzono redukcji incydentów ani wpływu aplikacji na bezpieczeństwo. Wyniki rozmów i obserwacji powinny aktualizować profile z datą i źródłem, zamiast potwierdzać z góry założony opis.

## Powiązania

- [Wymagania](wymagania.md)
- [Projekt rozwiązania](projekt.md)
- [Weryfikacja prototypu](weryfikacja.md)
