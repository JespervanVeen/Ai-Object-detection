![Wireframe van de YOLO-pagina](img.png)

# Pagina-beschrijving

Op deze pagina kan de gebruiker een foto kiezen en objectdetectie starten.

## Onderdelen

- **Foto's:** de gebruiker kiest een foto uit de galerij.
- **Start-knop:** hiermee start de gebruiker de objectdetectie.
- **Resultaat:** hier wordt de foto met de herkende objecten getoond.

## Componenten

- **ai-object-app:** dit is de hele pagina. Deze component houdt de gekozen foto en het resultaat bij.
- **photo-gallery:** toont alle beschikbare foto's.
- **photo-card:** toont één foto in de galerij. De gebruiker kan de foto aanklikken.
- **detection-panel:** bevat de Start-knop en toont de gekozen foto of het resultaat.
- **app-button:** is de knop waarmee de gebruiker een foto kiest of de detectie start.
- **photo-image:** toont een foto of het detectieresultaat.

## Data-uitwisseling

1. De pagina haalt de beschikbare foto's op bij de backend.
2. De pagina geeft de foto's door aan de galerij.
3. De gebruiker kiest een foto. De galerij geeft de gekozen foto door aan de pagina.
4. De pagina geeft de gekozen foto door aan het detectiepaneel.
5. De gebruiker klikt op Start. Het detectiepaneel geeft dit door aan de pagina.
6. De pagina vraagt de backend om de foto te verwerken.
7. De backend stuurt het resultaat terug. De pagina geeft dit door aan het detectiepaneel.
8. Het detectiepaneel toont de foto met de herkende objecten.
