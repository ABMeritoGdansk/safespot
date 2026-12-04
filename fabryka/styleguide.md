# Styl

Stan: propozycja z 4 grudnia 2026. Obowiązuje przy biletach tej fabryki.

- Kod zostaje w obecnym układzie: `app/` dla Androida, `firebase/firestore.rules` dla reguł, `firebase/functions/` dla funkcji.
- Nowe zdanie dla człowieka jest po polsku, w `strings.xml`. Nie dopisuję nazwy firmy ani podstawy prawnej, której nie ma w źródle.
- Sekret, token i hasło nie wchodzą do logu, testu ani treści zgłoszenia.
- Test biletu jest tym wywołaniem, które bilet nazywa w warunku „gotowe, gdy”. Nie zastępuję go samym istnieniem pliku.
- Reguł nie wysyłam do Firebase w ramach biletu.
