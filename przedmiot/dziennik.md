# Dziennik projektu SafeSpot

## 2026-11-28
Użytkowniczka zleciła kompletne rozwiązanie czterech punktów zadania, dodanie kodu do GitHuba oraz prezentację z demonstracją Androida. Wskazała konto ABMeritoGdansk, poprosiła o osobną szufladę studencką i współpracowników. Później zleciła dodanie instalowalnego APK do repozytorium, z iOS jako osobnym etapem.

Przegląd wykazał błędy wygasania, starej lokalizacji i zasłaniania komunikatów przez modalny formularz. Zmieniono kod, dodano dwa testy JVM, wykonano rzeczywiste testy UI i kontrolowane zapisy w prywatnym Firebase. Wygaśnięcie bez odświeżania, odrzucenie szóstej próby, granica miasta, brak sieci oraz finalny zapis i odczyt po restarcie mają lokalne dowody. Utworzone punkty testowe i ich wpisy limitu zostały posprzątane.

Zbudowano podpisany APK beta. Podpis i metadane zweryfikowano. Lint jest niewykonany z powodu brakujących zależności offline. Fizyczny telefon i dostarczenie push pozostają niezweryfikowane. Zmiana App Check pod dystrybucję spoza sklepu została odrzucona przez auto-review jako wymagająca jawnego zatwierdzenia konkretnej zmiany zabezpieczeń; zadano pytanie i nie wykonano zmiany.

Wygenerowano dokumentację projektu, wymagania, scenariusz, weryfikację, instrukcję instalacji, 95-sekundowy film oraz 9-slajdową prezentację. Po nieudanych zapisach obrazów w Spaces przygotowano lokalny PPTX, wyrenderowano wszystkie slajdy i zweryfikowano finalizerem. Pierwszy niezależny review zachowuje wykryte braki; wymagane jest potwierdzenie napraw na nowym kandydacie.

Kod wysłano jako commit `37fd02466ecd6a294ed90e0dc226c2c0dda3fccd`. Wydanie Android beta opublikowano w prywatnym repo; odczyt API potwierdził załącznik APK i zgodność jego SHA-256 z lokalnym plikiem. Trzy zaproszenia repozytorium oczekują na odpowiedź odbiorców według wykonanego odczytu.

Po ukończeniu przesyłania APK użytkowniczka zatwierdziła dokładną zmianę App Check. Wykonano rejestrację certyfikatu i zmianę dwóch ustawień. Odczyt po zapisie potwierdził `allowUnrecognizedVersion=true`, `MEETS_DEVICE_INTEGRITY` i Firestore `ENFORCED`. Zaktualizowano bieżącą instrukcję oraz opis wydania; wcześniejsze odmowy i review zachowują kontekst historyczny.

Ania dostarczyła Presentation 1, 3, 5, 7 i 10 oraz poprosiła o nauczenie się ich używania i wybór odpowiedniego do SafeSpot. Obejrzano wszystkie źródłowe slajdy. Zapisano pięć niezmienionych kopii, sumy, podglądy i katalog zastosowań w `../szablony-prezentacji/`. Wybrano Presentation 10. Dziewięć układów wykorzystano do nowej prezentacji sprzedażowej. Usunięto fikcyjne dane zespołu, finanse i cytaty. Zrzuty aplikacji zastąpiły niedopasowane zdjęcia; skorygowano proporcje i puste wypunktowania. Po błędzie synchronizacji obrazów do Spaces przygotowano końcowy PPTX lokalnie.

Nowy PPTX ma 9 slajdów i sumę SHA-256 `15e96a9d4dcb66262995ac2f810865755826c1a8da14abb805779b5e38e3107d`. Kontrola struktury, układu, czcionek źródła i ponownego importu przeszła; niezależny review-template jest passed. Scenariusz zaktualizowano w plikach lokalnych i repozytorium. Film pozostaje osobnym MP4, odtwarzanym na slajdzie 5.

## 2026-11-28 — zmiana narracji i szablonu po informacji zwrotnej

Ania poprosiła o bardziej biznesowe teksty, następnie wskazała standard storytellingu i odrzuciła szablon 10. Przed produkcją przedstawiono oś historii i wybór odbiorcy. Odpowiedź: „zrób obie wersje”. Powstały dwie alternatywy na szablonie 7: partner lokalny i inwestor. Krótkie teksty, ilustracyjna scena wieczornego spaceru, rzeczywiste ekrany aplikacji, pokaz na slajdzie 6 i zakończenie wracające do spaceru. Model płatnika jawnie opisano jako hipotezę.

Zapis obrazów do Spaces ponownie nie przeszedł. Zastosowano dopuszczony fallback lokalny. Poprawiono pozycję tytułów względem linii dekoracyjnej i usunięto puste odziedziczone wypunktowania. Oba finalizery przeszły bez błędów/ostrzeżeń; ogląd obrazów objął komplet różnych slajdów. Granice: brak próby zespołu na głos i sprawdzenia natywnego PowerPoint; stan APK i testów telefonu bez zmian.

Niezależny przegląd obu końcowych plików v2 i bieżących scenariuszy: `review-story.md`, passed w zadeklarowanym zakresie. Scenariusz inwestora zachowuje późniejszą redakcję użytkowniczki, zgodną znaczeniowo z notatkami slajdów. Repozytorium ma zaktualizowane dokumenty w commicie `69aa6c4`; lokalny scenariusz może zawierać późniejszą redakcję. Ogólny raport nadal nie potwierdza brakującego pierwotnego baseline i testu telefonu; nie są one wynikiem sprawdzenia prezentacji.

28 listopada 2026: przygotowano trzy dokumenty Word do punktów 1–3 zadania, wyrenderowano i obejrzano osiem stron, poprawiono precyzję FR-04. Niezależny przegląd passed w review-documents.md. Ania następnie zleciła rozbudowę biznesowej dokumentacji Structurizr i doprecyzowała katalog architektura-safespot. Model Merito pozostał bez edycji.

28 listopada 2026, rano: Ania kazała dodać linki do materiałów. W README pod adresem repozytorium jest https://github.com/ABMeritoGdansk/safespot/blob/main/materialy/README.md. W spisie materiałów nazwy plików są linkami do dokumentów, kodu, prezentacji, filmu i scenariusza inwestora. Commit `147c1d2ba3cec612c0df3a03df5db31f2af9688d`.

28 listopada 2026, rano: Ania kazała sprawdzić, czy w repozytorium nie ma kluczy. Przeszukanie `main` i historii nie znalazło klucza API, klucza prywatnego ani pliku z hasłem. `google-services.json`, `local.properties`, `signing.properties` i `.local-signing/` są w `.gitignore` i nie występują w historii. W repozytorium jest tylko przykład `google-services.json.example` z wartością `replace-me`.

28 listopada 2026, rano: Ania kazała dodać do README link do repozytorium jako jedną z pierwszych informacji. Link stoi pod tytułem. Commit `cce718248bae68482a919b4ef2da721aadc1e846`.

28 listopada 2026, rano: Ania kazała usunąć `.agents` z repozytorium, bo zespół nie pokazuje tych instrukcji w projekcie. Commit `54b4d3a09ddcab913fb144b16794d1d9139f9f2c` usuwa oba skille i wzmiankę w README oraz pole `skill_source`. Persony w `docs/persony.md` zostają. Kopie skilli w MEGA/.cursor/skills nie były ruszane.

28 listopada 2026, 09:33: Ania podała nową prezentację inwestora z linkiem do repozytorium. Zapis z `materialy-do-oddania` (SHA-256 `ebca415effeb97ea4603e2051b5ed4e94b0fe17a68349fea1d88498a4e1c6d7e`) jest na `main` jako commit `968a764a6866ef19084bfa7f7b82ec2220712031`. Pliku blokady PowerPoint nie dodano.

28 listopada 2026, rano: Ania kazała wyrzucić z repozytorium prezentację dla partnera lokalnego i zostawić inwestora v2. Commit `aa31decfa139e290e74fabcff2e1c405b4cbace2` usuwa `materialy/SafeSpot-prezentacja-partner-lokalny-v2.pptx` i poprawia spis. Scenariusz partnera zostaje jako tekst i mówi, że pokazu nie ma w repozytorium. Kopia PPTX w `materialy-do-oddania/` nie była ruszana.

28 listopada 2026, rano: Ania podała zespół projektowy i kazała dodać go jako contributors. W README jest czwórka z numerami indeksu. Commit współautorstwa używa adresów noreply GitHuba: O83302, PawelProgramista i MR86435. Anna jest autorką commitów jako ABMeritoGdansk. Powiązanie Pawła 84469 z PawelProgramista wynika z konta już dodanego do repozytorium; profil pokazuje gdx176427. Odczyt sprzed commita: O83302 i PawelProgramista mają zapis, zaproszenie MR86435 nadal otwarte.

28 listopada 2026, rano: Ania kazała dodać do repozytorium wersję v2 prezentacji dla inwestora. Plik z `materialy-do-oddania` (zapis 09:21, SHA-256 `084debed6fed31de1b82eaf0ee1e9ab4ea10a1d88ba6e499430e490cedcb8824`) zastąpił wcześniejszą kopię w `safespot/materialy/`. Commit `545a635d1febce342002e00259c74243af6ee30c` jest na `main` w ABMeritoGdansk/safespot. Wersja dla partnera nie weszła do tej zmiany. Pliku blokady PowerPoint nie dodano.

## 2026-12-03

Ania przyniosła zadania rozwoju SafeSpot po rundzie inwestorskiej i poprosiła o pomysły na funkcje, bez kodu. Każda osoba zespołu ma później mieć co dodać. Powstała propozycja `safespot/docs/backlog-po-rundzie.md`: cztery historie już zrobione w MVP oraz cztery nowe Must (Oliwia — kolejne typy zwierząt, Anna — potwierdzenie sąsiada, Paweł — jedno zdjęcie, Michał — kierunek ruchu), plus Should, Could i lista świadomych pominięć. Wywiadu z prowadzącym i uwag drugiego zespołu nie dopisano, bo tych rozmów nie ma w źródle.

Tego samego wieczoru Ania powiedziała, że na rundzie padło pytanie o rozszerzenie poza dziki, i kazała umieścić zadania na GitHubie szufladą studencką. Pytanie jest w backlogu jako decyzja „zmieniamy produkt”, historia US-05. Backlog wszedł na `main` commitami `cc48c4f` i `24cf557`. Konto wysyłki: ABMeritoGdansk, szuflada `~/.config/gh-merito`. Issues #1–#10 są otwarte i nieprzypisane. Zaproszenie MR86435 do repozytorium nadal czeka. Tego samego wieczoru Ania kazała poprawić elementy do dorobienia: zgubiony pies i inne zagrożenia oraz prywatne punkty na zaproszenie, z czasem do 24 godzin, na przykład dla harcerzy. US-05 w issue #1 zastąpiło lisa i sarnę. Doszło issue #11, US-15, bez właściciela. Backlog z tą zmianą jest na `main` jako `8bb1ccf`. Kodu aplikacji nie ruszano.

Tego samego wieczoru Ania przekazała uwagę, że finansowanie raczej dałby grant miejski, a nie zarząd osiedla. US-13 w issue #9 liczy publiczne zgłoszenia pod wniosek. Wniosek zostaje poza aplikacją. Commit `b5c0cfb` jest na `main`. Pokaz z 28 listopada nadal opisuje starą hipotezę zarządcy.

Tego samego wieczoru Ania zaproponowała lajki albo automatyczny eksport na Twittera. Lajk wszedł do US-06 jako głos na miejscu, w promieniu 50 m. Automatyczna publikacja odpadła. US-16 w issue #12 przygotowuje tekst, który użytkownik sam wysyła. Commit `e12ce6b` jest na `main`.

Tego samego wieczoru Ania powiedziała, że potwierdzenie ma działać jak w Janosiku, tylko nie na drodze: głos na miejscu wzmacnia punkt. US-06 dodaje 30 minut i powiększa pinezkę, najwyżej do 4 godzin od zgłoszenia. US-11, „już tego nie ma”, punkt osłabia. Commit `6acc609` jest na `main`.

Tego samego wieczoru Ania kazała dodać stopkę ze znakiem Gdańska i informacją o grancie, gdy grant będzie. Do tego czasu jest hasło dnia. US-17 jest w issue #13. Commit `575b672` jest na `main`.

Tego samego wieczoru Ania powiedziała, że adres można podać nazwą osiedla albo dzielnicy: Olszynka, Piecki-Migowo, Morena, Wzgórze Mickiewicza, Chełm. US-16 bierze tę nazwę z miejsca telefonu. Ulicy i numeru domu nie wstawia. Commit `5932b80` jest na `main`.

Tego samego wieczoru Ania odrzuciła listę podaną jako wymagania niefunkcjonalne, bo opisywała zachowanie produktu. W backlogu zostały cztery cechy jakości: wydajność, bezpieczeństwo, dostępność i integralność czasu. Commit `ee0b7c5` jest na `main`.

Tego samego wieczoru Ania powiedziała, że repozytorium nie jest prywatne. Odczyt `gh repo view` z 3 grudnia 2026: visibility PUBLIC, isPrivate false. Instrukcja instalacji przestała wymagać zaproszenia. Commit `b2ecb39` jest na `main`. Zapis z 28 listopada, który nazywał repozytorium prywatnym, zostaje jako zapis tamtego dnia.

Tego samego wieczoru Ania kazała poprawić persony. P-01 czyta też inne zagrożenia niż dzik. Adres w tej rundzie to nazwa dzielnicy albo osiedla, a w zbudowanym MVP szczegóły nadal pokazują współrzędne. P-03 pomaga zaprosić mieszkańców i nie jest płatnikiem. Doszła P-04, prowadzący grę na zaproszenie. Wieku, dochodu i wypowiedzi nie dopisano. Commit `d488297` jest na `main`.

Tego samego wieczoru Ania kazała przygotować szczery raport z linkami do repozytorium dla każdego z pięciu zadań. Plik to `safespot/docs/raport-po-rundzie.md`. Commit `ebab539` jest na `main`. Zadanie 1 jest opisane jako otwarte. Zadania 2–5 są planem, nie wykonaniem.

Tego samego wieczoru Ania kazała dodać do repozytorium pliki leżące obok niego: brief, dziennik, ustalenia i instrukcję przedmiotu. Kopie są w katalogu `przedmiot/`. Oryginały zostają w katalogu przedmiotu.
