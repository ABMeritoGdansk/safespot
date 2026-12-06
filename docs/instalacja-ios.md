# Instalacja SafeSpot na iPhonie (darmowe Apple ID)

Wersja iOS jest osobna od Androida. Ta ścieżka służy tylko testom zespołu. Nie publikujemy aplikacji w App Store i nie używamy TestFlight.

Powiązane zgłoszenie: [#27](https://github.com/ABMeritoGdansk/safespot/issues/27).

## Co działa na darmowym koncie

Źródło limitów: [About your developer account](https://developer.apple.com/help/account/basics/about-your-developer-account/).

- Instalacja z Maca przez Xcode na zarejestrowanych iPhone’ach (Personal Team).
- Profil wygasa po **7 dniach** — potem przebuduj i wgraj ponownie.
- Do **3 urządzeń** i do **3 aplikacji** na urządzenie.
- **Bez** rozsyłania gotowego pliku jak APK Androida.
- **Bez** zdalnych powiadomień push (APNs). Capability Push Notifications wymaga płatnego Apple Developer Program.

## Wymagania

1. Mac z pełnym **Xcode** (nie wystarczą same Command Line Tools).
2. Darmowe Apple ID zalogowane w Xcode.
3. Fizyczny iPhone (albo na początek symulator, bez testu podpisu Personal Team na urządzeniu).
4. Później, przy podłączeniu Firebase: lokalny `ios/SafeSpot/GoogleService-Info.plist` z projektu `safespot-gdansk`. Tego pliku nie commitujemy.

## Pierwsza instalacja

1. Zainstaluj Xcode z App Store i dokończ pierwsze uruchomienie (akceptacja licencji, komponenty).
2. Xcode → Settings → Accounts → dodaj Apple ID → upewnij się, że widać Personal Team.
3. Otwórz w repozytorium plik `ios/SafeSpot.xcodeproj`.
4. Wybierz target **SafeSpot** → Signing & Capabilities:
   - Team: Twój Personal Team
   - Bundle Identifier: `pl.safespot` (albo tymczasowo unikalny, jeśli Apple odrzuci kolizję na darmowym koncie)
5. Podłącz iPhone kablem, odblokuj, zaufaj temu komputerowi.
6. Na iPhonie: Ustawienia → Ogólne → VPN i zarządzanie urządzeniem / Device Management → zaufaj deweloperowi Apple ID.
7. W Xcode wybierz ten iPhone i naciśnij Run.

Po sukcesie zobaczysz ekran startowy SafeSpot z informacją o ścieżce testowej (#27).

## Odświeżanie co 7 dni

Gdy aplikacja przestanie się otwierać z komunikatem o wygaśnięciu:

1. Podłącz iPhone.
2. W Xcode uruchom Run ponownie na tym samym targecie.
3. Nie usuwaj aplikacji, jeśli chcesz zachować lokalne dane instalacji; przy czystej reinstalacji identyfikator instalacji powstaje od nowa.

## Firebase (kolejny krok, nie wymagany do pierwszego Run)

1. W konsoli Firebase projektu `safespot-gdansk` dodaj aplikację iOS z bundle `pl.safespot`.
2. Pobierz `GoogleService-Info.plist` i połóż lokalnie w `ios/SafeSpot/` (plik jest w `.gitignore`).
3. Dopiero potem dokładamy SDK Firebase i mapę. App Check i push produkcyjny zostają poza darmową ścieżką albo wymagają osobnej decyzji o płatnym koncie.

## Czego ta instrukcja nie obiecuje

- Działania powiadomień push na iOS.
- Instalacji u kolegi bez jego Maca / jego Apple ID / Twojego kabla i limitu 3 urządzeń.
- Pełnej parytetu funkcji Androida 0.2.0 w pierwszym buildzie.
