# SafeSpot — dziennik AI

Data zakresu: 3-4 grudnia 2026.

Ten plik zapisuje, do czego zespol uzywal AI przy drugiej rundzie SafeSpot, co weszlo do repozytorium i co zostalo poprawione albo odrzucone przez czlowieka.

## 1. Backlog po rundzie inwestorskiej

AI pomoglo rozpisac historie uzytkownika, priorytety i kryteria akceptacji w `docs/backlog-po-rundzie.md`.

Weszlo po decyzji czlowieka:
- rozbicie zmian na Must, Should i Could,
- publiczne kategorie spacerowe w US-05,
- prywatna gra na zaproszenie jako US-15,
- grant miejski zamiast zarzadu osiedla jako hipoteza finansowania,
- adres jako nazwa dzielnicy albo osiedla,
- stopka ze znakiem Gdanska i haslem dnia.

Poprawione albo odrzucone przez czlowieka:
- wczesna propozycja "lis i sarna" zeszla po uwadze, ze lepsze beda zgubiony pies i inne zagrozenia ze spaceru,
- automatyczny eksport na Twittera zostal odrzucony; zostalo tylko przygotowanie tekstu do samodzielnej wysylki,
- nie wpisano wymyslonego wywiadu z prowadzacym.

## 2. Raport i dokumenty kursowe

AI pomoglo przygotowac i dopasowac `docs/raport-po-rundzie.md`.

Weszlo po sprawdzeniu stanu repozytorium:
- opis trzech historii na `main`: US-05, US-07, US-08,
- opis audytu ArtVint oraz poprawek po raporcie SafeSpot,
- opis zielonego pipeline i nowego wydania APK `android-v0.2.0`,
- decyzja, ze zadanie 5 zostaje otwarte, bo sesji nie bylo.

Poprawione albo odrzucone przez czlowieka:
- raport przestal twierdzic, ze wywiadu z prowadzacym nie bylo, bo notatki z rundy trzeba bylo potraktowac jako zrodlo wywiadu,
- raport przestal twierdzic, ze nie ma omowienia audytu, bo sa dokumenty audytu po obu stronach.

## 3. Kod i poprawki po audycie

AI pomoglo rozlozyc raport drugiego zespolu na issues #17-#24 i przejsc przez kolejne poprawki w kodzie.

Weszlo do repozytorium:
- sekret urzadzenia przy zapisie obserwacji,
- App Check debug tylko w wariancie debug,
- wylaczona kopia zapasowa,
- minifikacja release,
- informacja o danych i usuniecie obserwacji,
- usuniete nieuzywane napisy i martwa stala,
- jeden adres mapy i jedna funkcja kanalu powiadomien,
- `package-lock.json` i widoczny podpis OpenStreetMap.

Ograniczenia zachowane swiadomie:
- reguly Firestore zostaja tylko w plikach repozytorium, bez wysylki do Firebase,
- funkcja chmurowa nie byla wysylana,
- issue #17-#24 zostaja otwarte mimo kodu, bo wdrozenie nie nastapilo.

## 4. Kod zespolu, testy i wydanie APK

AI pomoglo sprawdzic pull requesty zespolu, poprawic konflikty i ustawic pipeline testow.

Weszlo po sprawdzeniu:
- merge PR #14, #15 i #16 bez squash,
- workflow `.github/workflows/testy.yml` uruchamiajacy testy Androida i sprawdzenie locka funkcji,
- poprawka instalacji platformy Android 37.0 w GitHub Actions,
- nowe wydanie APK `android-v0.2.0`.

Poprawione albo odrzucone przez czlowieka:
- nie przepisano commita Michala na inne dane autora; zostal `Mike <mike@192.168.1.9>`,
- nie dopisano kodu US-06 bez osobnej decyzji,
- nie dodano pliku `LICENSE`, bo zespol go nie wybral.

## 5. Czego ten dziennik nie udaje

Ten plik nie twierdzi, ze AI napisalo wszystko samodzielnie ani ze kazda propozycja weszla bez korekty. Czlowiek decydowal o backlogu, zakresie historii, odrzuceniu fikcyjnego wywiadu, publikacji na GitHubie i o tym, ze sesji uzytecznosci jeszcze nie bylo.
