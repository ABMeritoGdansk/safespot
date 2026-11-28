## Sześć decyzji o zakresie pierwszej wersji

Rejestr zachowuje istniejące identyfikatory SS-0001–SS-0006, daty i status Accepted. Status pochodzi z wcześniejszych plików i odnosi się do kierunku przyjętego w zakresie MVP. Nie jest nową akceptacją tych ADR przez Anię ani odbiorem implementacji. Prowadzący zatwierdził temat; źródła nie dokumentują odrębnego zatwierdzenia każdego rekordu decyzji.

| Rekord | Rozstrzygnięcie i konsekwencja |
|---|---|
| [SS-0001]({workspace}/decisions/SafeSpot#1) | Brak obowiązkowego konta. Szybkie zgłoszenie bez logowania, bez gwarancji pełnej anonimowości. |
| [SS-0002]({workspace}/decisions/SafeSpot#2) | OpenFreeMap bez klucza mapy. Pozostaje zależność od dostępności zewnętrznej usługi. |
| [SS-0003]({workspace}/decisions/SafeSpot#3) | Punkt z pozycji urządzenia. Pełna granica miasta jest sprawdzana przez klienta. |
| [SS-0004]({workspace}/decisions/SafeSpot#4) | Czas widoczności z konfiguracji. Zmiana dotyczy nowych zgłoszeń; stare zachowują wygaśnięcie. |
| [SS-0005]({workspace}/decisions/SafeSpot#5) | Wspólny zapis bez edycji i kasowania przez klienta. Limit i App Check mają opisane ograniczenia. |
| [SS-0006]({workspace}/decisions/SafeSpot#6) | Powiadomienie po zapisie, wybranym odbiorcom. Zlecenie wysyłki nie potwierdza dostarczenia. |

Kosztów żadnej opcji nie oszacowano. Nie przyjęto decyzji o rozbudowie zakresu, nowych zabezpieczeniach ani finansowaniu przez samą redakcję dokumentacji. Otwarte różnice, źródła i dowody są w kolejnej sekcji.
