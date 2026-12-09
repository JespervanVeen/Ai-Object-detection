# EXTERN — Foto uploaden voor de YOLO-mini-app

Deze user story hoort bij een losse mini-app en maakt geen deel uit van dit project.

Als gebruiker

wil ik een foto selecteren en uploaden

zodat de foto beschikbaar is voor objectherkenning.

## Dependency
- De bestemming voor geüploade foto's is beschikbaar.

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
- [ ] De geüploade foto is beschikbaar voor de vervolgstap
- [ ] Er zijn geen openstaande bugs die deze functionaliteit beïnvloeden

## Acceptatiecriteria (Given/When/Then)

Deze criteria gelden voor het uploaden van een foto in de losse YOLO-mini-app.

### Scenario 1 — Een foto uploaden
- **Given** de gebruiker heeft een foto geselecteerd
- **When** de gebruiker de foto uploadt
- **Then** wordt de foto geüpload en krijgt de gebruiker een duidelijke bevestiging

### Scenario 2 — Upload mislukt
- **Given** de gebruiker heeft een foto geselecteerd
- **When** het uploaden niet lukt
- **Then** krijgt de gebruiker een duidelijke foutmelding en kan die opnieuw proberen
