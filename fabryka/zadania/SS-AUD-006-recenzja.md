# SS-AUD-006 – recenzja

Data: 4 grudnia 2026. Kod nie był poprawiany w tym kroku.

## Uwagi

1. Miejsce: `firebase/firestore.rules`. Limit 280 znaków opisu zostaje w regułach. Z kodu aplikacji zeszła tylko nieużywana stała `MAX_DESCRIPTION_LENGTH`. Skutek dla warunku: nazwane sprawdzenie przeszło. Zapis zgłoszenia nadal wysyła pusty opis.

2. Napisy `send` i `cancel` nie miały odniesienia. Jeśli kolejna historia doda pole opisu, te zdania trzeba będzie napisać od nowa.
