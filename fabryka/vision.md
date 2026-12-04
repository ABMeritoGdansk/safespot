# Wizja

Stan: propozycja z 4 grudnia 2026. Ania kazała dodać uwagi z przeglądu krzyżowego jako zgłoszenia i poprawiać je kolejno, fabryką taką jak w work. Produktu tu nie wymyślam. Źródłem zachowania zostają `SafeSpot.md`, `docs/wymagania.md` i zbudowany kod.

## Po co ten katalog

Tu leży kolejka poprawek po raporcie drugiego zespołu z 4 grudnia 2026 (`Raport_z_audytu_SafeSpot.docx` w katalogu Pobrane). Każda uwaga jest jednym biletem. Kod zmienia tylko skutek aktywnego biletu.

## Kierunek

Aplikacja dalej działa bez konta. Zgłoszenie dzika zostaje publiczne i wygasa. Powiadomienie jest dobrowolne. Poprawka nie dodaje Firebase Authentication.

## Czego fabryka nie robi

Nie wdraża reguł ani funkcji do chmury. Nie ogłasza, że aplikacja działa, dopóki wywołanie z biletu nie wróci zgodnie z warunkiem. Biletu nie przenosi do zrobionych bez słowa odbioru Ani.
