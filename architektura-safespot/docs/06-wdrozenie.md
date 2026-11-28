## Gdzie działa prototyp i co potwierdzono

Widok pokazuje topologię wynikającą z kodu i konfiguracji, a nie bieżący audyt dostępności usług. Potwierdzono uruchomienie i główną ścieżkę aplikacji w emulatorze Android. Podpisany APK przygotowano do instalacji na fizycznym urządzeniu; takiej instalacji jeszcze nie zweryfikowano.

![Topologia prototypu i usług współdzielonych](embed:SS-Wdrozenie)

Strzałki oznaczają połączenia między instancjami i usługami. Baza i funkcja są związane z regionem europe-central2 według konfiguracji projektu. Usługi kafelków, kontroli żądań i powiadomień są zewnętrznymi zależnościami; diagram nie przypisuje im niepotwierdzonego regionu ani gwarancji dostępności.

Firebase App Check jest wymuszony na Firestore. Emulator debug używa zarejestrowanego dostawcy debug, telefon dostawcy Play Integrity. Po zgodzie Ani zarejestrowano certyfikat APK i zastosowano ustawienia dla wersji spoza sklepu, z wymogiem integralności urządzenia. Odczyt konfiguracji z 28 listopada 2026 r. potwierdził utrzymanie ochrony Firestore. Nie potwierdza to atestacji telefonu ani jego dostępu do danych.

Awaria urządzenia ogranicza dostęp tej osoby, ale nie usuwa zapisanych zgłoszeń. Niedostępność bazy może zablokować pobranie danych i dodanie zgłoszenia; ewentualna pamięć podręczna nie dowodzi aktualności. Awaria kafelków i bazy to różne zależności. Kod obsługuje błędy mapy, lecz test nieudanego pierwszego pobrania stylu pozostaje niewykonany. Nie przeprowadzono testu awarii regionu ani odtworzenia po takiej awarii.

Zespół utrzymuje konfigurację, reguły, funkcję, podpis APK i zgodność urządzeń. Kosztów infrastruktury, wsparcia i utrzymania nie oszacowano. Wybór usług zarządzanych nie oznacza zerowego kosztu lub gotowości do publicznego wdrożenia.
