# SafeSpot — complete course submission

## Stan na 2026-12-03

Przyszła druga część przedmiotu: rozwój tej samej aplikacji po rundzie inwestorskiej. Źródło zadań leży lokalnie w `~/Downloads`, plik „Kolejne zadania projektowe rozwój aplikacji po rundzie inwestorskiej.docx”. Ania poprosiła o backlog funkcji, bez kodu.

Propozycja jest w `safespot/docs/backlog-po-rundzie.md` i na `main` w ABMeritoGdansk/safespot. Repozytorium jest publiczne: odczyt 3 grudnia 2026 ma visibility PUBLIC. Otwarte issues to #1–#13, bez przypisanych osób. Wywiadu z prowadzącym i uwag drugiego zespołu w tym pliku nie ma. Kodu tych historii nikt nie zlecił. Zaproszenie MR86435 do zapisu nadal czeka.

Pytanie „co poza dzikami” jest w US-05 (issue #1): zgubiony pies, pies bez smyczy, przeszkoda, inne zagrożenie, nadal 120 minut. US-15 (issue #11) to prywatna gra na zaproszenie, do 24 godzin, bez właściciela. Uwaga z rundy zastępuje hipotezę płatnika: grant miejski zamiast zarządu osiedla. US-13 (issue #9) liczy publiczne zgłoszenia pod wniosek. Wniosek i kwota zostają poza aplikacją. Lajk jest głosem „też to widzę” w promieniu 50 m i wzmacnia punkt: większa pinezka oraz 30 minut, najwyżej do 4 godzin od zgłoszenia (US-06, issue #2). „Już tego nie ma” osłabia punkt (US-11, issue #7). US-17 (issue #13) to stopka: znak Gdańska zostaje, hasło dnia stoi do czasu wpisania nazwy grantu. Ostatni commit tej treści na `main`: `ee0b7c5`. Wymagania niefunkcjonalne nowej rundy to wydajność (2 s od odpowiedzi bazy do pinezek albo błędu), bezpieczeństwo odczytu gry i wpisu, dostępność przy utracie sieci oraz integralność czasu życia punktu. Automatyczny eksport na Twittera odpada. US-16 (issue #12) przygotowuje wpis, który człowiek sam wysyła. Adres w tym wpisie i przy zgłoszeniu to nazwa dzielnicy albo osiedla, na przykład Olszynka, Piecki-Migowo, Morena, Wzgórze Mickiewicza, Chełm. Ulicy i numeru nie ma.

`SafeSpot.md` zostaje opisem zbudowanego MVP. Persony w `safespot/docs/persony.md` są hipotezami: P-01 czyta okolicę, P-02 zgłasza, P-03 pomaga zaprosić mieszkańców i nie jest płatnikiem, P-04 prowadzi grę na zaproszenie. Historie Must do wzięcia: US-05, US-06, US-07, US-08 i wolne US-15.

Następny krok należy do zespołu: przyjąć albo zamienić właścicieli, dopisać pytania z prawdziwej rundy i po wywiadzie z prowadzącym poprawić priorytety. Szczery raport pięciu zadań jest w `safespot/docs/raport-po-rundzie.md`. Zadanie 1 jest otwarte, bo nie ma wywiadu ani uwag drugiego zespołu. Zadania 2–5 są planem. Kopie briefu, dziennika, ustaleń i instrukcji przedmiotu są w repozytorium w katalogu `przedmiot/`. Oryginały zostają w katalogu przedmiotu.

## Authorized outcome
Complete the four requirements in `zadanie.md`: a concrete problem, solution design with explicit MVP exclusions, a working Android prototype, and a sales presentation with a recorded emulator demonstration. The user also explicitly authorized putting the student SafeSpot source on GitHub. Work stays in this private student project and uses evidence and validation comparable to WORK. No Axpo material or services are involved.

## Scope and acceptance
Reuse the approved scope in `SafeSpot.md`; do not implement its future roadmap. Source and Android beta are in the school repository `ABMeritoGdansk/safespot`. A 3 December 2026 read shows that repository as public. Polish project documents, two sales presentations and the emulator film are local course materials. Exact tests and limits are owned by `materialy-do-oddania/weryfikacja.md`, current artifact evidence by `dowody/2026-11-28/change.json`.

## Baseline, 2026-11-28
Kotlin Android source and Firebase rules/function already exist. No Git repository exists in the source directory. The emulator is available as `emulator-5554`, and the original installed application displays the Gdańsk map. Its exact source provenance is not yet verified. `structurizr/` describes another university system and is excluded from SafeSpot deliverables.

## Current evidence
See `dowody/2026-11-28/` for this run and `materialy-do-oddania/` for course outputs. The current change record is `dowody/2026-11-28/change.json`. It owns verification state; do not infer completion from this brief.

## Remaining acceptance
The team must rehearse and deliver the sales presentation orally. Physical Android installation, attestation and actual push delivery are still unperformed. iOS is a separate later stage. No implementation change is required by the current presentation refinement. Three collaborator invitations were sent; their current acceptance state must be read from GitHub rather than assumed.

## Destination
The user corrected the destination to the school account. Source is private at https://github.com/ABMeritoGdansk/safespot. Use only the isolated drawer `~/.config/gh-merito`, and read current source identity with `git -C safespot rev-parse HEAD`. Zespół projektowy jest w README i na commicie `ea25ddacdf75f42cd509a6cc339cae25c66eb194`: Oliwia 83302, Anna 85508, Paweł 84469, Michał 86435. GitHub powiązał z tym commitem konta O83302, ABMeritoGdansk, PawelProgramista i MR86435. Zaproszenie MR86435 do zapisu nadal czekało w odczycie sprzed commita. Invitation and Android release evidence are in `dowody/2026-11-28/`.

## Current handover dependencies
Source is pushed; collaborator invitations are sent (receipt: `dowody/2026-11-28/github-invitations.json`). Android release packaging/signature checks passed, Lint is not performed. APK and checksum are uploaded to the private Android beta release; compare the server digest in `dowody/2026-11-28/github-release.json` with local SHA256SUMS.txt. The user explicitly approved the exact App Check change after the automatic rejection. It was then applied and read back: certificate registered, allowUnrecognizedVersion=true, MEETS_DEVICE_INTEGRITY, Firestore enforcement ENFORCED. Evidence: `dowody/2026-11-28/appcheck-sideload.json`. A physical phone attestation/data test is still unperformed. iOS is a separate later stage, per the user's instruction.

Presentation final deliverable is local PPTX after repeated Spaces image-save failures. It has its own render/validation receipt; the Spaces document is a draft. `materialy-do-oddania/weryfikacja.md` owns the test summary and its limits.

## Aktualne prezentacje i standard opowieści

Ania odrzuciła pierwszy wybór szablonu 10 jako mało interesujący, wskazała `presentation-storytelling-standard.md` i po przedstawieniu osi opowieści wybrała obie wersje: dla partnera lokalnego oraz dla inwestora. Aktualne pliki: `materialy-do-oddania/SafeSpot-prezentacja-partner-lokalny-v2.pptx` i `materialy-do-oddania/SafeSpot-prezentacja-inwestor-v2.pptx`. Aktualna prezentacja inwestora to zapis z 28 listopada 2026, 09:33, w `safespot/materialy/` i na `main` jako commit `968a764a6866ef19084bfa7f7b82ec2220712031` (SHA-256 `ebca415effeb97ea4603e2051b5ed4e94b0fe17a68349fea1d88498a4e1c6d7e`). Wcześniejsza suma `084debed6fed31de1b82eaf0ee1e9ab4ea10a1d88ba6e499430e490cedcb8824` dotyczyła zapisu z 09:21. Commit `aa31decfa139e290e74fabcff2e1c405b4cbace2` usunął z repozytorium `SafeSpot-prezentacja-partner-lokalny-v2.pptx`. Kopia partnera w `materialy-do-oddania/` zostaje na dysku. Indeks scenariuszy: `materialy-do-oddania/prezentacja-scenariusz.md`. Szablon 7, po 10 slajdów, film osobny na slajdzie 6. Wersja inwestorska otwiera rozmowę o walidacji modelu przed finansowaniem. Wcześniejsze prezentacje są historyczne.

Bieżące dowody i sumy plików: `dowody/2026-11-28/story-candidate/{partner,inwestor}/validation-v2.json`; oddzielny review `dowody/2026-11-28/review-story.md`. PNG i notatki w story-candidate. Przeszkoda narzędziowa: ponowny błąd synchronizacji obrazów w Spaces, wynik końcowy to lokalne PPTX. Źródła pięciu szablonów pozostają niezmienione w `../szablony-prezentacji/`. Próba wystąpienia i test fizycznych telefonów należą do zespołu i nie są potwierdzone.

## Dokumenty do punktów 1–3

Gotowe trzy edytowalne dokumenty w materialy-do-oddania: SafeSpot-01-problem-i-uzytkownicy.docx (1 strona), SafeSpot-02-projekt-rozwiazania.docx (4 strony), SafeSpot-03-prototyp-i-weryfikacja.docx (3 strony). Dowody kontroli wszystkich stron i sumy: dowody/2026-11-28/documents/validation.json. Niezależny przegląd: dowody/2026-11-28/review-documents.md. Dokumenty nie dodają wyników testów telefonu, push ani Lint.

## Publikacja kompletu

Na wyraźne polecenie Ani cały pakiet kodu, analizy, trzech DOCX, prezentacji, filmu i architektury SafeSpot z ADR i diagramami wysłano do prywatnego repozytorium ABMeritoGdansk/safespot w commicie 59fb6b4d48fd73b811e2703d4f3801f149c9d467. Katalogi repo: materialy/ i architektura-safespot/. APK pozostaje w wydaniu android-v0.1.0. Końcowy check-final.json architektury passed. Sesja recenzenta architektury zakończyła się limitem użycia przed końcowym receipt; wcześniejszy preview ma 0 błędów/ostrzeżeń, nie deklarować pełnego końcowego review.

Persony SafeSpot: safespot/docs/persony.md, trzy profile robocze i mapa potrzeb do oferty, bez badań. Katalog `.agents` nie jest w repozytorium projektu. Kopie skilli zostają w MEGA/.cursor/skills. Metody Persona Canvas BMI oraz Value Proposition Canvas (Osterwalder/Strategyzer), sprawdzone 28 listopada 2026.
