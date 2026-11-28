## Wspólna obserwacja i niezależne powiadomienie

Dodane zgłoszenie ma być dostępne po restarcie aplikacji i dla innych mieszkańców. Źródłem wspólnego stanu jest baza Cloud Firestore. Aplikacja Android czyta konfigurację obszaru, odczytuje zgłoszenia i zapisuje nowe obserwacje. Funkcja powiadomień działa dopiero po utworzeniu dokumentu.

![Aplikacja baza i funkcja powiadomień](embed:SS-Kontenery)

Strzałki oznaczają wywołania usług, poza wyraźnie opisanym wyzwalaczem dokumentu i dostarczeniem push. Potwierdzenie zgłoszenia zależy od zapisu w bazie. Nie zależy od zakończenia wysyłki powiadomień. Awaria dostawcy wiadomości może pozostawić zgłoszenie na mapie bez wiadomości na telefonie.

Klient może czytać zgłoszenia i konfigurację, ale nie może edytować ani usuwać zgłoszeń lub zmieniać konfiguracji. Kolekcja ustawień obserwacji nie jest odczytywana z Firestore przez klienta — również jako „własny dokument”. Ekran odtwarza własne ustawienia z lokalnej pamięci. Funkcja czyta włączone obserwacje przez uprawnienia administracyjne.

Identyfikator instalacji wybiera dokument ustawień i licznik. Reguły nie wiążą go z uwierzytelnionym właścicielem. App Check nie uzupełnia tej luki. Jest to ograniczenie prototypu, a nie gwarancja izolacji zapisów poszczególnych osób.

Po utracie odpowiedzi aplikacja może ponownie odczytać wspólną bazę. Kod nie zapewnia identyczności ponowionego zgłoszenia: kolejne dodanie tworzy nowy identyfikator i może zużyć kolejne miejsce limitu. Zespół nie powinien deklarować bezpiecznego dowolnego ponawiania bez dodatkowej decyzji i mechanizmu.
