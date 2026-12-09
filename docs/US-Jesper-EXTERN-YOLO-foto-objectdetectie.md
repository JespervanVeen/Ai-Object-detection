# EXTERN — Mini-app voor objectdetectie met YOLO

Deze user story hoort bij een losse mini-app en maakt geen deel uit van dit project.

Als gebruiker

wil ik een foto selecteren en uploaden

zodat een YOLO-model objecten in de foto kan herkennen.

## Dependency
- `US-Jesper-EXTERN-YOLO-foto-uploaden` moet zijn afgerond, zodat een foto beschikbaar is voor herkenning.
- Een YOLO-model en manier om dit model vanuit de mini-app aan te roepen zijn beschikbaar.

## DoR
- [ ] Story is duidelijk geformuleerd volgens het Als / Wil ik / Zodat-format
- [ ] Acceptatiecriteria zijn aanwezig
- [ ] Story is klein genoeg (INVEST: Small)
- [ ] Afhankelijkheden zijn bekend of opgelost
- [ ] Team begrijpt de waarde en kan de story inschatten
- [ ] Eventuele UX-ontwerpen of mockups zijn beschikbaar (indien nodig)

## DoD
- [ ] Alle acceptatiecriteria zijn behaald
- [ ] Code is gereviewd en voldoet aan teamstandaarden
- [ ] Geautomatiseerde tests zijn toegevoegd en geslaagd
- [ ] Functionele tests zijn uitgevoerd
- [ ] Documentatie is bijgewerkt (indien relevant)
- [ ] De herkende objecten zijn na verwerking zichtbaar voor de gebruiker
- [ ] Er zijn geen openstaande bugs die deze functionaliteit beïnvloeden

## Acceptatiecriteria (Given/When/Then)

Deze criteria gelden voor de losse YOLO-mini-app.

### Scenario 1 — Een foto selecteren
- **Given** de gebruiker opent de mini-app
- **When** de gebruiker een foto selecteert
- **Then** wordt de geselecteerde foto getoond en kan de gebruiker de objectherkenning starten

### Scenario 2 — Geen foto geselecteerd
- **Given** de gebruiker heeft geen foto geselecteerd
- **When** de gebruiker objectherkenning probeert te starten
- **Then** krijgt de gebruiker een duidelijke melding dat eerst een foto geselecteerd moet worden
