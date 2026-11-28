## Informacja dla osoby niepatrzącej na mapę

Mieszkaniec może włączyć obserwację wybranego obszaru. Koło ma promień od 200 m do 5 km; jego środek pozostaje w zapisanej pozycji do użycia polecenia przeniesienia do bieżącej lokalizacji. Początkowo obserwacja jest wyłączona.

![Wybór odbiorców i zlecenie powiadomienia](embed:SS-Powiadomienie)

Numery oznaczają kolejność ścieżki zapisanej w kodzie. Funkcja po utworzeniu zgłoszenia odczytuje włączone obserwacje, wyklucza instalację autora i wybiera koła obejmujące punkt. Następnie zleca wiadomość do Firebase Cloud Messaging. Ostatnia strzałka opisuje docelową ścieżkę do klienta, a nie zaobserwowane dostarczenie na fizyczny telefon.

Zapis zgłoszenia nie czeka na wysyłkę wiadomości. Brak dostarczenia nie usuwa punktu z mapy. Kod nie stanowi dowodu gwarantowanego dostarczenia, dokładnie jednej wiadomości ani odtworzenia każdej nieudanej wysyłki. Zespół musi ocenić błędy funkcji, tokenów, usługi i uprawnień urządzenia osobno.

Klient nie odczytuje z bazy listy obserwacji. Własny przełącznik i koło pamięta lokalnie. Funkcja ma szersze uprawnienia odczytu. Nie oznacza to uwierzytelnionej własności zapisywanego dokumentu: identyfikator instalacji jest wartością klienta.

Niewykonany test końcowy obejmuje drugą instalację, punkt wewnątrz i poza kołem, wyłączoną obserwację oraz aplikację w tle. Wymuszone zatrzymanie w Androidzie nie jest tym samym co przejście na ekran główny. Do chwili wykonania tych sprawdzeń FR-11 jest wymaganiem z implementacją, ale nie odebraną dostawą powiadomień.
