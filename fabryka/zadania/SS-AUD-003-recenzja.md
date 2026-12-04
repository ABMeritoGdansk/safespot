# SS-AUD-003 – recenzja

Data: 4 grudnia 2026. Kod nie był poprawiany w tym kroku.

## Uwagi

1. Miejsce: `BackupFlagTest`. Test czyta tekst manifestu. Nie instaluje aplikacji i nie pyta systemu, czy kopia naprawdę jest wyłączona. Skutek dla warunku: nazwane sprawdzenie przeszło.

2. Kopia już zrobiona na telefonie zostaje w chmurze Androida. Ta flaga zatrzymuje następną automatyczną kopię. Starej nie kasuje.
