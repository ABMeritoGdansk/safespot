# 0001. Zapis powiadomienia bez konta

Stan: użyta przy bilecie SS-AUD-001, 4 grudnia 2026.

Raport drugiego zespołu proponuje Firebase Anonymous Auth i warunek `request.auth.uid == installId`. Ekran profilu ma już zdanie: „Aplikacja działa bez konta.” Ania kazała poprawić zgłoszone błędy, nie zmieniać tego zdania.

Zapis i zmiana dokumentu `watches` wymagają sekretu zapisanego na telefonie w momencie pierwszego uruchomienia. Kopia sekretu leży w `watchProofs/{installId}`. Ten dokument nie jest do odczytu, zmiany ani usunięcia. Identyfikator instalacji zostaje w publicznym identyfikatorze zgłoszenia, bo limit pięciu zgłoszeń na godzinę na tym prefiksie stoi.

To nie jest konto. Firebase Authentication nie dochodzi.
