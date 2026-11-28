# Instalacja SafeSpot na Androidzie bez Google Play

Wydanie APK dotyczy wyłącznie Androida. Wersja iOS powstaje osobno. Nie trzeba publikować aplikacji w sklepie.

## Pliki
- `SafeSpot-0.1-android.apk`: podpisana wersja beta, pakiet `pl.safespot`, wersja 0.1 / kod 1, około 60 MB.
- `SHA256SUMS.txt`: suma SHA-256 pliku APK, do sprawdzenia integralności pobrania.
- Prywatne repozytorium: [ABMeritoGdansk/safespot](https://github.com/ABMeritoGdansk/safespot). APK jest załącznikiem do wydania Android w sekcji Releases.

## Status dostępu do danych
APK jest podpisany i zbudowany. Test instalacji i pracy z Firestore na fizycznym telefonie nie został jeszcze wykonany. Konfigurację App Check dla dystrybucji spoza Google Play zatwierdzono i zastosowano 28 listopada 2026 r. Zarejestrowano certyfikat tego APK, dopuszczono wersję spoza sklepu i ustawiono wymóg `MEETS_DEVICE_INTEGRITY`. Odczyt API potwierdził utrzymanie `ENFORCED` dla Firestore. Nie należy przedstawiać tego pliku jako w pełni sprawdzonego na telefonach grupy: fizyczne urządzenie musi jeszcze przejść własną atestację i test dostępu do danych.

## Instalacja przez uczestnika grupy
1. Przyjmij zaproszenie do prywatnego repozytorium i zaloguj się w przeglądarce telefonu na własne konto GitHub.
2. Otwórz sekcję Releases repozytorium, wybierz wydanie Android i pobierz plik APK z Assets. Nie pobieraj archiwum kodu Source code.
3. Otwórz pobrany APK. Android może poprosić o zgodę na instalację z użytej przeglądarki lub menedżera plików. Zezwól tylko tej aplikacji na czas instalacji, a po niej cofnij tę zgodę. Nazwy ekranów zależą od modelu telefonu.
4. Nie wyłączaj Play Protect ani ogólnych zabezpieczeń telefonu. Jeśli instalację blokuje polityka urządzenia, zapisz dokładny komunikat i model telefonu.
5. Uruchom SafeSpot, przyznaj lokalizację podczas używania aplikacji. Zgłaszanie wymaga pobytu wewnątrz granicy Gdańska. Odczyt mapy jest możliwy bez zgody lokalizacji.
6. Opcjonalnie włącz powiadomienia w Profilu i wybierz promień obserwacji. Telefon musi mieć działające usługi Google Play, połączenie z siecią oraz spełniać wymagania integralności urządzenia przyjęte w Firebase.

Minimalny system w manifeście to Android 7.0/API 24. Biblioteka mapy używa Vulkan, a APK zawiera określone architektury natywne. Instalacja i obsługa grafiki zależą również od urządzenia. Pierwszy test na rzeczywistym telefonie ma rozstrzygnąć zgodność.

## Aktualizacja
Następne APK musi mieć ten sam pakiet, ten sam klucz podpisujący i większy `versionCode`. Nie należy usuwać aplikacji do zwykłej aktualizacji. Jeśli telefon ma wersję debug z Android Studio, jej inny podpis może zablokować aktualizację. Usunięcie poprzedniej aplikacji kasuje jej lokalne ustawienia i identyfikator instalacji; ten krok wymaga świadomej decyzji właściciela telefonu.

Klucz podpisujący i hasło są zachowane lokalnie w ignorowanym `.local-signing/`. Nie trafiają do GitHuba. Właścicielka projektu powinna przechowywać ich prywatną kopię, aby kolejne wersje mogły aktualizować obecną instalację.

## Zgłoszenie wyniku pierwszej instalacji
Zapisz: model telefonu, wersję Androida, numer wydania, wynik instalacji, ładowanie mapy, odczyt zgłoszeń, kontrolowane dodanie i wynik powiadomienia z innej instalacji. Nie przesyłaj tokenów Firebase ani App Check. Testowe obserwacje trzeba wyraźnie odróżnić od rzeczywistych.

Źródło ustawień App Check dla dystrybucji poza Google Play: [Firebase, Play Integrity provider](https://firebase.google.com/docs/app-check/android/play-integrity-provider).
