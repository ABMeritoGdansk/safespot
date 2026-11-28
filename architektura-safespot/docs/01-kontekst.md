## Informacja o obserwacjach w okolicy

Mieszkaniec wychodzący na spacer potrzebuje miejsca i czasu niedawnej obserwacji dzika. SafeSpot udostępnia wspólną mapę i pozwala dodać punkt z pozycji urządzenia. Są to niezweryfikowane obserwacje społeczności. Brak zgłoszeń nie oznacza bezpiecznego terenu.

![Kto korzysta z SafeSpot i od kogo zależy usługa](embed:SS-Kontekst)

Strzałki pokazują inicjatora czynności i jej odbiorcę. Wysyłka do usługi powiadomień i przesłanie push do klienta są odrębnymi kierunkami. Diagram opisuje odpowiedzialności i zależności, nie potwierdzone dostarczenie wiadomości.

Zespół odpowiada za aplikację, reguły bazy i funkcję wybierającą odbiorców. OpenFreeMap dostarcza podkład mapy. Firebase Cloud Messaging pośredniczy w wysyłce powiadomień. Firebase App Check kontroluje żądania do bazy; nie jest kontem użytkownika ani uwierzytelnieniem właściciela instalacji.

Model odpowiada wersji 0.1 i materiałom z 28 listopada 2026 r. Główna ścieżka została sprawdzona w emulatorze. Konfigurację dostępu dla APK spoza sklepu zastosowano i odczytano. Działanie na fizycznym telefonie i dostarczenie push pozostają niezweryfikowane. Źródła i zakres dowodów znajdują się w sekcji „Źródła i granice potwierdzenia”.

Pierwsza wersja obejmuje Gdańsk, Androida i kategorię Dzik. Konta, komentarze, zdjęcia, moderacja, śledzenie zwierząt, planowanie tras, integracje miejskie i iOS są poza MVP.
