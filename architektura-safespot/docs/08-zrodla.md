## Źródła i granice potwierdzenia

To mapa źródeł dla dokumentacji architektury. Migawka z 28 listopada 2026 r. rozdziela zamiar produktu, kod, konfigurację i obserwację. Ścieżki odnoszą się do katalogu projektu SafeSpot, nie do Merito. Nie zawierają konfiguracji z kluczami ani tokenów.

### Co uzasadnia kluczowe twierdzenia

| Twierdzenie | Źródło | Stan |
|---|---|---|
| Zapis i szczegóły po restarcie | Ostateczny test emulatora i niezależny odczyt bazy | Zaobserwowane w emulatorze; nie drugi klient Android. |
| Wygasły punkt i szczegóły znikają bez odświeżenia | Model widoku, funkcja filtrowania, final-check.log | Kod i obserwacja UI z administracyjnie przygotowanym czasem wygaśnięcia. |
| Limit pięciu zgłoszeń na godzinę | Repozytorium, reguły, negative-final.log | Sprawdzony zwykły klient. Nie pełna odporność na modyfikację klienta. |
| Konto nie jest obowiązkowe | Zakres, ekran, brak logowania w kodzie | Nie gwarantuje anonimowości ani własności dokumentu instalacji. |
| Dostęp dla APK spoza sklepu | Odczyt ustawień i rejestracji certyfikatu | Konfiguracja potwierdzona; telefon nieprzetestowany. |
| Odbiorcy push wewnątrz koła, z pominięciem autora | FR-11 i kod funkcji | Implementacja. Brak świeżego odczytu wdrożenia, testu uruchomienia funkcji i dostarczenia na inne urządzenie w tle. |

### Otwarte różnice

1. Klient kontroluje wielokąt Gdańska, backend jedynie prostokąt.
2. Klient wysyła pusty opis, reguły dopuszczają 280 znaków.
3. Identyfikator instalacji nie jest uwierzytelnionym właścicielem dokumentu. Licznik nie blokuje wszystkich manipulacji czasem.
4. Transakcja licznika i zapis zgłoszenia są odrębne. Rezerwacja może pozostać po nieudanym zapisie.
5. Brak testu telefonu, push, drugiego klienta Android, pełnych prób nadużyć i pierwszego błędu mapy. Lint pozostaje niewykonany.

### Wersje źródeł

| Źródło | Ścieżka w projekcie | SHA-256 |
|---|---|---|
| Zakres produktu | `SafeSpot.md` | `edeb641396a13553c3fd538c7ff2efafd850dc4e5474d51c8c855f578c5a2e21` |
| Wyniki i ograniczenia testów | `materialy-do-oddania/weryfikacja.md` | `80ae2d412835c9aa6e60b1bbbd4b9988fa9e753029615bd4bebc6d64a86b5723` |
| Dodanie i lokalny stan | `safespot/app/src/main/java/pl/safespot/ui/MapViewModel.kt` | `30d8a0439abfaf02e845691d9ed40fffcb76bc8a2885b0cb47ebb30be0e84843` |
| Pozycja urządzenia | `safespot/app/src/main/java/pl/safespot/data/DeviceLocation.kt` | `ed6ba24a350e99a22f896045a0ee5e3fff61cf51c25db79d257fc37e6b0babe7` |
| Odczyt zapis i licznik | `safespot/app/src/main/java/pl/safespot/data/SightingRepository.kt` | `0c6899eb0a230108432b50338c14430a76f74d410c887a2f4e3df2d18f061827` |
| Ustawienia i pamięć obserwacji | `safespot/app/src/main/java/pl/safespot/data/WatchPreference.kt` | `0d4645eae961704710ce7cd015e9fed72d0f12517f88c7ffb01e2a2920fd1b09` |
| Zapis obserwacji | `safespot/app/src/main/java/pl/safespot/data/WatchRepository.kt` | `1c5c0b40b1984839c86607a070b7775de249571363646d724ab3a701e49521d2` |
| Reguły klienta | `safespot/firebase/firestore.rules` | `6ab2cc4af53cc54205c9238a10f95363592c280608b55c2523adc5339e8f11c9` |
| Wybór odbiorców push | `safespot/firebase/functions/index.js` | `500978dc715112d335ed8d24960d50eb79444c1aae8ea4c604125011cc0ab9cc` |
| Dostawca App Check | `safespot/app/src/main/java/pl/safespot/SafeSpotApp.kt` | `57013ed907820e4018281d9ed8ceb85437b0550b3bf104f5f497eb01d52e990d` |
| Odczyt konfiguracji spoza sklepu | `dowody/2026-11-28/appcheck-sideload.json` | `db8d77fa7704810b48443ad13dd5b9d9b9413159fac313f555eb52bd2f4daaf2` |
| Zapis i restart | `dowody/2026-11-28/final-success.log` | `4a1d6280bcae56cf2084503247a339d48fb8f7db69711f8c981009243426f46f` |
| Wygaśnięcie i sieć | `dowody/2026-11-28/final-check.log` | `06e0cfbd2d2419acebbd43f6739b723cf8dc7896500be52970eb1c00dc3cf4bb` |
| Odrzucenia klienta | `dowody/2026-11-28/negative-final.log` | `ad8e3f70387f38b314e17be8aa432bf1409bc3a89b10550bb19c920ddf4d520c` |
