# ADR-01 · Serwer oblicza widoczność publicznego zgłoszenia

**Zakres:** projekt docelowy po rundzie inwestorskiej (US-06, US-11, NFR-12).

## Kontekst

W MVP klient przekazuje czas zgłoszenia i datę końca. Reguły Firestore sprawdzają zgodność z czasem workspace (120 minut) i odrzucają aktualizację zgłoszenia przez klienta. Potwierdzenia i odwołania wprowadzają wspólny, zmienny stan dla wielu instalacji. Dla tej samej historii wszystkie telefony muszą odczytać taki sam wynik.

## Decyzja

Cloud Functions ustala czas zgłoszenia, utrzymuje czas wygaśnięcia i aktualizuje liczniki po zapisie głosu. Przy głosowaniu API weryfikuje tożsamość instalacji, aktywność publicznego zgłoszenia, odległość do 50 m i wyklucza autora. Podany punkt jest obserwacją urządzenia. App Check ogranicza dostęp do autoryzowanych aplikacji i stanowi odrębną kontrolę od weryfikacji punktu.

Jeden klucz zgłoszenie + instalacja identyfikuje jeden głos. Transakcja zapisuje głos i aktualizuje agregat. Ponowienie operacji z tym samym kluczem nie zwiększa liczników. Głos ma typ „Też to widzę” albo „Już tego nie ma”. Reguły zezwalają klientowi na odczyt widoku publicznego, a pola agregatu i termin wygaśnięcia zapisuje API.

Czas końca to czas zgłoszenia powiększony o 120 minut i 30 minut za każde potwierdzenie, pomniejszony o 30 minut za każde odwołanie, ograniczony do przedziału 0–240 minut od zgłoszenia. Przy co najmniej dwóch odwołaniach z przewagą nad potwierdzeniami punkt jest ukryty. Agregat zawiera zegar końca i stan widoczności. Zdjęcie odczytuje się tylko dla widocznego zgłoszenia. Termin fizycznego usunięcia zdjęcia ma zapas do końca maksymalnej ważności, aby wcześniejsza wartość TTL nie przerywała przedłużonej widoczności.

## Konsekwencje

Czas końca można odtworzyć z czasu zgłoszenia i głosów. Nieaktualny klient nie nadpisze daty końca. Operacje na popularnym punkcie współdzielą agregat, więc należy brać pod uwagę ponowienia transakcji przy dużej współbieżności. Podstawowe sprawdzenia projektu to 120 minut bez głosów, odrzucenie głosu autora, brak podwójnego zliczenia i limit 240 minut przy co najmniej czterech potwierdzeniach. Oddzielny przypadek weryfikuje, że odwołanie skraca czas o 30 minut, a przewaga co najmniej dwóch odwołań ukrywa punkt.
