# Podgląd architektury SafeSpot

Źródłem modelu jest workspace.dsl. Z katalogu repozytorium uruchom Docker z lokalnie dostępnym obrazem Structurizr:

```sh
docker run --rm --pull=never -p 127.0.0.1:8080:8080 -e STRUCTURIZR_EDITABLE=false -e STRUCTURIZR_AUTOSAVEINTERVAL=0 --mount "type=bind,source=$(pwd)/architektura-safespot,target=/usr/local/structurizr" structurizr/structurizr:latest local
```

Podgląd: http://127.0.0.1:8080/workspace/1

Inspections: http://127.0.0.1:8080/workspace/1/inspections

Widok startowy: SS-Kontekst. Terminal z poleceniem pozostaje otwarty. Ctrl+C wyłącza podgląd. Port musi być wolny. Narzędzia walidacji używały wersji Structurizr 2026.10.26. Obraz musi być zainstalowany osobno; polecenie go nie pobiera.
