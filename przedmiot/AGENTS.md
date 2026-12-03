# AGENTS.md — projektowanie systemów informatycznych

Jeden projekt w katalogu `projektowanie-systemow-informatycznych/`.

## Zadanie

Źródło: `zadanie.md`. Nie dopisuj wymagań, których w tym pliku nie ma.

Zespół występuje jako młody startup. Praca idzie w tej kolejności:

1. Problem konkretnej grupy użytkowników, na tyle mały, że da się go rozwiązać w kilka godzin.
2. Projekt: użytkownicy, wymagania, najważniejsze funkcje i jawna lista tego, czego pierwsza wersja nie robi.
3. Działający prototyp (MVP) od zera: web, mobile albo desktop, technologia dowolna.
4. Prezentacja sprzedażowa dla klienta albo inwestora.

Temat zatwierdzony przez prowadzącego: **SafeSpot** (`SafeSpot.md`). Zakres pierwszej wersji, użytkownicy i lista tego, czego ta wersja nie robi, są w tym pliku. Zgłoszenia leżą w Cloud Firestore, kolekcja `sightings`. Konfiguracja workspace jest w kolekcji `workspaces`. Pierwszy workspace to „Dziki w Gdańsku”; jego `expirationMinutes` wynosi 120. Czas obserwacji jest chwilą zgłoszenia; użytkownik nie podaje osobnego czasu. Zapis zgłoszenia: reguły Firestore, App Check i limit 5 zgłoszeń na instalację na 60 minut. Klient nie edytuje ani nie usuwa zgłoszeń. Mapa to MapLibre Compose z kafelkami OpenFreeMap (styl Liberty), bez klucza mapy. Profil włącza powiadomienie push: funkcja w `europe-central2` wysyła je, gdy nowe zgłoszenie wpada w promień zapisany w kolekcji `watches`. Obszar zgłoszeń to granica administracyjna Gdańska: wszystkie 35 dzielnic. Nie rozszerzaj opisu MVP o punkty z sekcji „Future Roadmap”. Od 3 grudnia 2026 druga część przedmiotu rozwija tę samą aplikację. Nowe historie są propozycją w `safespot/docs/backlog-po-rundzie.md`. Kod tych historii powstaje dopiero, gdy zespół je wybierze i Ania o to poprosi.

## Katalog

Materiały, opis zakresu i kod prototypu leżą tutaj. Kod powstaje na prośbę, po opisie pierwszej wersji.

Dokumenty do oddania: styl z `.cursor/rules/dokumentacja-do-oddania.mdc`.

## Po pliku z zadaniem

Krótkie podsumowanie czterech punktów. Dalej jedno pytanie: jaki problem i jaka grupa użytkowników. Tematu nie wybieraj za użytkownika. Projektu ani kodu nie pisz, dopóki temat nie jest wybrany.

## Projekt rozwiązania

Gdy temat jest wybrany: użytkownicy, wymagania, funkcje pierwszej wersji i lista tego, czego pierwsza wersja nie robi. Prototyp dopiero po tym opisie i na prośbę użytkownika.

## Skill

**projektowanie-systemow-informatycznych** — `.cursor/skills/projektowanie-systemow-informatycznych/SKILL.md`

Firebase, reguły, App Check i klucz mapy: **firebase-safespot** — `.cursor/skills/firebase-safespot/SKILL.md`. Projekt SafeSpot jest na koncie prywatnym. Konto i projekty Axpo zostają nietknięte.

## GitHub projektu studenckiego

Repozytorium: `https://github.com/ABMeritoGdansk/safespot`. Odczyt 3 grudnia 2026, `gh repo view`: visibility PUBLIC, isPrivate false. Starszy zapis o repozytorium prywatnym nie jest bieżącym stanem. Przed kolejną wzmianką o widoczności zrób nowy odczyt. Konto `ABMeritoGdansk`, szuflada `~/.config/gh-merito`. Przy operacjach zdalnych ustaw `GH_CONFIG_DIR` tylko dla procesu i usuń odziedziczone `GH_TOKEN` / `GITHUB_TOKEN`. Autor lokalnego commita: `ABMeritoGdansk`, `354039887+ABMeritoGdansk@users.noreply.github.com`. Bez przełączania globalnego konta. Plik `app/google-services.json`, tokeny App Check i dane emulatora nie trafiają do repozytorium.
