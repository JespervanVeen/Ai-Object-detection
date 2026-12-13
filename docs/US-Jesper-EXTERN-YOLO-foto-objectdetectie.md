# YOLO-objectdetectie op een beschikbare foto

Als gebruiker

wil ik een beschikbare foto selecteren en de objectdetectie starten

zodat ik de foto met de herkende objecten kan bekijken.

## Dependency
- Er zijn foto's beschikbaar in de app.
- Een YOLO-model en manier om dit model vanuit de app aan te roepen zijn beschikbaar.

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
- [ ] De foto met de herkende objecten is na verwerking zichtbaar voor de gebruiker
- [ ] Er zijn geen openstaande bugs die deze functionaliteit beïnvloeden

## Acceptatiecriteria (Given/When/Then)

### Scenario 1 — Beschikbare foto's bekijken
- **Given** de gebruiker opent de app
- **When** de beschikbare foto's zijn geladen
- **Then** worden de foto's in de galerij getoond

### Scenario 2 — Een foto selecteren
- **Given** er zijn foto's beschikbaar
- **When** de gebruiker een foto selecteert
- **Then** wordt de geselecteerde foto getoond en kan de gebruiker de objectdetectie starten

### Scenario 3 — Objectdetectie starten
- **Given** de gebruiker heeft een foto geselecteerd
- **When** de gebruiker de objectdetectie start
- **Then** wordt de detectietaak gestart en ziet de gebruiker dat de detectie bezig is

### Scenario 4 — Detectie afgerond
- **Given** de detectietaak is gestart
- **When** de detectie succesvol is afgerond
- **Then** wordt de foto met de herkende objecten getoond

### Scenario 5 — Detectie mislukt
- **Given** de detectietaak is gestart
- **When** de detectie mislukt
- **Then** krijgt de gebruiker een duidelijke foutmelding

### Scenario 6 — Er zijn geen foto's beschikbaar
- **Given** de gebruiker opent de app
- **When** er geen foto's beschikbaar zijn
- **Then** krijgt de gebruiker de melding dat er nog geen foto's beschikbaar zijn
