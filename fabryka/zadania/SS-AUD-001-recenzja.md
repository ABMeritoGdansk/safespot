# SS-AUD-001 – recenzja

Data: 4 grudnia 2026. Kod nie był poprawiany w tym kroku.

## Uwagi

1. Miejsce: `app/src/test/java/pl/safespot/data/WatchWriteRuleTest.kt`. Test czyta tekst reguł i szuka zdań. Nie wykonuje zapisu w Firestore. Skutek dla warunku „gotowe, gdy”: warunek biletu woła ten test, więc sam warunek jest spełniony, gdy Gradle wraca z kodem 0. Warunek nie pokazuje, że cudzy zapis pada na żywej bazie.

2. Miejsce: `firebase/firestore.rules`, kolekcja `watchProofs`, tylko `create`. Kto pierwszy założy dokument, ten ustala sekret. Identyfikatory instalacji, które już są publiczne, da się uprzedzić, zanim telefon właściciela zapisze sekret. Skutek: dla nowych instalacji okno jest krótkie, dla już opublikowanych identyfikatorów zostaje wyścig. Bilet tego wyścigu nie zamyka.

3. Miejsce: `WatchProof.kt`. Odmowa uprawnień przy `set` jest traktowana jak „dokument już jest”. Ta sama odmowa wraca też wtedy, gdy reguły w chmurze jeszcze nie znają kolekcji. Zapis zgłoszenia idzie dalej. Zapis powiadomienia z polem `proof` na starych regułach nie przejdzie, bo stare reguły nie mają tego pola.

Reguł nie wysłano do Firebase.
