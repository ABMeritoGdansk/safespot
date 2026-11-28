workspace "SafeSpot" "Wymiana niedawnych obserwacji dzików w Gdańsku. Model prototypu i jego zależności, na podstawie kodu i dowodów z 2026-11-28; nie jest odbiorem produkcyjnym." {
    !impliedRelationships false

    model {
        mieszkaniec = person "Mieszkaniec" "Zgłasza dzika w miejscu, w którym stoi, i ogląda aktualne zgłoszenia na mapie Gdańska. Konta nie zakłada."

        openfreemap = softwareSystem "OpenFreeMap" "Publiczne kafelki mapy w stylu Liberty. Aplikacja nie używa klucza mapy." "External"
        fcm = softwareSystem "Dostawca powiadomień" "Usługa Firebase Cloud Messaging przyjmuje zlecenia powiadomień. Dostarczenie na fizyczny telefon wymaga testu." "External"
        playIntegrity = softwareSystem "Kontrola żądań aplikacji" "Firebase App Check kontroluje żądania do Firestore. Emulator używa dostawcy debug, telefon Play Integrity. Nie uwierzytelnia właściciela instalacji." "External"

        safespot = softwareSystem "SafeSpot" "Udostępnia mieszkańcom niezweryfikowane obserwacje dzików. Klient sprawdza granicę Gdańska; baza stosuje uproszczony prostokąt." {
            !docs docs
            !adrs decisions
            url "{workspace}/decisions/SafeSpot#1"

            aplikacja = container "Aplikacja Android" "Mapa, dodanie zgłoszenia, filtr kategorii, profil i obserwowany obszar." "Kotlin, MapLibre Compose" "Mobile" {
                mapa = component "Mapa" "Pokazuje Gdańsk, pomarańczową pinezkę dzika i obszar 50 m wokół zgłoszenia. Obszary tej samej kategorii łączą się." "Ekran"
                zlozenie = component "Dodanie obserwacji" "Sprawdza zgodę i świeżość lokalizacji, kategorię oraz obszar. Zleca zapis po zatwierdzeniu. Użytkownik nie przesuwa punktu." "Przypadek użycia"
                granica = component "Granica Gdańska" "W aplikacji sprawdza, czy punkt leży w wielokącie granicy miasta." "Reguła lokalna"
                zapis = component "Zapis zgłoszeń" "Odczytuje konfigurację i zgłoszenia. Rezerwuje limit instalacji w transakcji, a potem osobno tworzy zgłoszenie." "Adapter danych"
                widocznosc = component "Widoczność zgłoszeń" "Filtruje kategorię i aktualność. Lokalny cykl usuwa wygasły punkt oraz jego szczegóły bez nowego zdarzenia z bazy." "Reguła lokalna"
                obserwacja = component "Obserwowany obszar" "Wysyła ustawienia koła 200–5000 m i token powiadomień pod identyfikatorem instalacji. Nie odczytuje kolekcji obserwacji." "Przypadek użycia"
            }

            baza = container "Baza zgłoszeń" "Wspólny stan zgłoszeń, konfiguracji, limitów i obserwacji. Reguły klienta blokują edycję i usunięcie zgłoszenia; operator ma osobne uprawnienia." "Cloud Firestore" "Database"
            funkcja = container "Funkcja powiadomień" "Po nowym zgłoszeniu dzika czyta włączone obserwacje i zleca powiadomienie, gdy punkt jest w promieniu. Pomija instalację autora." "Cloud Functions, europe-central2" "Integration"
        }

        mieszkaniec -> safespot "Zgłasza dzika i ogląda aktualne zgłoszenia." "Aplikacja"
        safespot -> openfreemap "Pobiera kafelki mapy." "HTTPS"
        safespot -> fcm "Zleca wysyłkę powiadomienia do wybranego obszaru." "HTTPS"
        fcm -> safespot "Przesyła push do klienta; cel wymagający testu urządzenia." "Push"
        safespot -> playIntegrity "Uzyskuje token kontroli żądania; bez logowania mieszkańca." "Firebase App Check"

        mieszkaniec -> aplikacja "Dodaje zgłoszenie, ogląda mapę i ustawia obserwację." "Ekran"
        aplikacja -> openfreemap "Pobiera kafelki mapy." "HTTPS"
        aplikacja -> playIntegrity "Uzyskuje token App Check." "Firebase App Check"
        aplikacja -> baza "Odczytuje konfigurację i zgłoszenia, zapisuje limit, obserwację oraz ustawienia powiadomień." "HTTPS"
        fcm -> aplikacja "Przesyła push do aplikacji; dostarczenie wymaga testu urządzenia." "Push"
        baza -> funkcja "Uruchamia funkcję po utworzeniu zgłoszenia." "Wyzwalacz dokumentu"
        funkcja -> baza "Czyta włączone obserwacje." "Firebase Admin"
        funkcja -> fcm "Zleca powiadomienie dla instalacji w promieniu, poza autorem." "HTTPS"

        mieszkaniec -> mapa "Ogląda mapę i wybiera pinezkę." "Ekran"
        mieszkaniec -> zlozenie "Wybiera Dzika i dodaje zgłoszenie." "Ekran"
        mieszkaniec -> obserwacja "Włącza obserwację i ustawia promień." "Ekran"
        mapa -> openfreemap "Pobiera kafelki." "HTTPS"
        mapa -> widocznosc "Pyta, które zgłoszenia narysować." "Wywołanie w aplikacji"
        zapis -> widocznosc "Przekazuje odczytane zgłoszenia do oceny aktualności." "Dane w aplikacji"
        zlozenie -> granica "Sprawdza, czy punkt jest w wielokącie miasta." "Wywołanie w aplikacji"
        zlozenie -> zapis "Zleca zapis, gdy punkt jest w mieście." "Wywołanie w aplikacji"
        zapis -> baza "Czyta dane i konfigurację; rezerwuje limit, następnie osobno tworzy zgłoszenie." "HTTPS"
        obserwacja -> baza "Zapisuje ustawienia koła dla identyfikatora instalacji." "HTTPS"

        prototyp = deploymentEnvironment "Prototyp Android i usługi współdzielone" {
            prototypGrupa = deploymentGroup "Prototyp"

            deploymentNode "Urządzenie Android" "Potwierdzono działanie w emulatorze. Fizyczny telefon pozostaje do sprawdzenia." "Urządzenie" {
                telefon = containerInstance aplikacja prototypGrupa
            }
            deploymentNode "europe-central2" "Region wskazany w konfiguracji bazy i funkcji; widok nie potwierdza dostępności usług." "Google Cloud" {
                bazaInst = containerInstance baza prototypGrupa
                funkcjaInst = containerInstance funkcja prototypGrupa
            }
            deploymentNode "OpenFreeMap" "Publiczne kafelki." "Usługa zewnętrzna" {
                kafelki = infrastructureNode "Kafelki" "Publiczny styl Liberty, bez klucza mapy." "HTTPS"
            }
            deploymentNode "Dostawca powiadomień" "Usługa pośrednicząca w wysyłce push." "Usługa zewnętrzna" {
                push = infrastructureNode "Push" "Dostarczenie wiadomości zależy od urządzenia i uprawnień; niezweryfikowane w tym projekcie." "Push"
            }
            deploymentNode "Kontrola żądań aplikacji" "Kontrola żądań do bazy; nie jest logowaniem ani dowodem własności dokumentu." "Usługa zewnętrzna" {
                integrity = infrastructureNode "Poświadczenie" "App Check wymuszony na Firestore. Konfiguracja dla APK spoza sklepu odczytana; brak testu telefonu." "Firebase App Check"
            }

            telefon -> kafelki "Pobiera kafelki mapy." "HTTPS"
            telefon -> integrity "Uzyskuje token kontroli żądania." "Firebase App Check"
            funkcjaInst -> push "Zleca powiadomienie." "HTTPS"
            push -> telefon "Przesyła powiadomienie; ścieżka do weryfikacji." "Push"
        }
    }

    views {
        systemContext safespot "SS-Kontekst" "Kto zgłasza dzika i od jakich usług zależy SafeSpot." {
            include *
            autoLayout lr
            default
        }

        container safespot "SS-Kontenery" "Aplikacja, baza i funkcja powiadomień oraz usługi, z których korzystają." {
            include mieszkaniec aplikacja baza funkcja openfreemap fcm playIntegrity
            autoLayout tb
        }

        component aplikacja "SS-Komponenty" "Logiczne odpowiedzialności aplikacji: lokalizacja, granica, zapis i aktualność obserwacji. Nie jest to jeden prostokąt na każdą klasę." {
            include mieszkaniec mapa zlozenie granica zapis widocznosc obserwacja baza openfreemap
            autoLayout lr
        }

        dynamic safespot "SS-Zapis" "Od dodania zgłoszenia do potwierdzenia zapisu. Powiadomienie tego kroku nie blokuje." {
            mieszkaniec -> aplikacja "Wybiera Dzika i dodaje zgłoszenie w bieżącym miejscu."
            aplikacja -> baza "Czyta konfigurację i rezerwuje limit w transakcji licznika."
            aplikacja -> baza "Tworzy zgłoszenie w osobnym zapisie."
            baza -> aplikacja "Potwierdza zapis zgłoszenia."
            aplikacja -> mieszkaniec "Pokazuje potwierdzenie dodania."
            autoLayout lr
        }

        dynamic safespot "SS-Powiadomienie" "Ścieżka z kodu: po zapisie funkcja wybiera odbiorców. Dostarczenie push na urządzenie pozostaje niezweryfikowane." {
            baza -> funkcja "Uruchamia funkcję po utworzeniu zgłoszenia."
            funkcja -> baza "Czyta włączone obserwacje."
            funkcja -> fcm "Zleca powiadomienie poza instalacją autora."
            fcm -> aplikacja "Przesyła push; dostarczenie wymaga testu telefonu."
            autoLayout lr
        }

        deployment safespot prototyp "SS-Wdrozenie" "Topologia z kodu i konfiguracji. Działanie aplikacji sprawdzono w emulatorze; fizyczny telefon i push nie są odebrane." {
            include *
            autoLayout lr
        }

        styles {
            element "Element" {
                background #e8edf5
                color #182536
            }
            element "Person" {
                shape Person
                background #334155
                color #ffffff
            }
            element "Software System" {
                background #234552
                color #ffffff
            }
            element "External" {
                background #eceff3
                color #273849
            }
            element "Mobile" {
                background #c9e8f5
                color #17211f
            }
            element "Integration" {
                background #e2dafa
                color #17211f
            }
            element "Database" {
                shape Cylinder
                background #e5eee4
                color #17211f
            }
            relationship "Relationship" {
                color #526174
                thickness 2
                style solid
            }
        }
    }

    configuration {
        scope softwaresystem
    }
}
