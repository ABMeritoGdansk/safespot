## Kiedy mieszkaniec otrzymuje potwierdzenie

Przebieg zaczyna się od zatwierdzenia kategorii i bieżącej pozycji. Aplikacja sprawdza zgodę na lokalizację i granicę miasta. Odczytuje konfigurację obszaru z serwera i rezerwuje miejsce w limicie instalacji. Dopiero potem tworzy dokument zgłoszenia.

![Od zatwierdzenia obserwacji do potwierdzenia](embed:SS-Zapis)

Strzałki i numery pokazują kolejność wywołań i odpowiedzi. Rezerwacja limitu jest transakcją dokumentu licznika. Utworzenie zgłoszenia jest osobnym zapisem. Nie ma jednej atomowej transakcji obejmującej licznik i zgłoszenie. Gdy drugi zapis się nie powiedzie, rezerwacja może pozostać i obciążyć limit mimo braku punktu.

Powodzenie w interfejsie następuje po potwierdzeniu zapisu zgłoszenia przez Firestore. Czas obserwacji i zgłoszenia są tą samą chwilą; czas wygaśnięcia wynika z aktualnej konfiguracji obszaru. Powiadomienie nie uczestniczy w tym potwierdzeniu.

Szósta próba zwykłego klienta w ciągu 60 minut kończy się odmową. Jest to podstawowy limit prototypu. Zmodyfikowany klient i manipulacja identyfikatorem lub czasami nie są w pełni zabezpieczone. Nie należy przedstawiać go jako odporności na świadome nadużycia.

Przy utracie odpowiedzi po udanym zapisie dokument może już istnieć. Powrót do mapy lub odświeżenie pozwala go odczytać. Nowe naciśnięcie Dodaj nie jest bezpiecznym powtórzeniem tej samej operacji i może utworzyć drugi dokument. Wyłączenie sieci podczas sprawdzonego odświeżenia dało komunikat; nie jest to dowód zachowania każdej możliwej chwili przerwania zapisu.
