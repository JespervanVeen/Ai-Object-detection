export const fotoService = {
  // Vraag de lijst met foto's op bij de Java-backend.
  async haalFotosOp() {
    const antwoord = await fetch('/api/fotos');

    if (!antwoord.ok) {
      throw new Error("De foto's konden niet worden opgehaald.");
    }

    return antwoord.json();
  },

  // Start YOLO. De backend bevestigt direct met een taaknummer.
  async startDetectie(fotoId) {
    const antwoord = await fetch(`/api/fotos/${fotoId}/detectie`, { method: 'POST' });

    if (!antwoord.ok) {
      throw new Error('De detectie kon niet worden gestart.');
    }

    return antwoord.json();
  },

  // Vraag met het taaknummer op of YOLO al klaar is.
  async haalDetectieStatusOp(taakId) {
    const antwoord = await fetch(`/api/fotos/detecties/${taakId}`);

    if (!antwoord.ok) {
      throw new Error('De status van de detectie kon niet worden opgehaald.');
    }

    return antwoord.json();
  },

  // Haal de resultaatfoto op zodra de backend meldt dat YOLO klaar is.
  async haalDetectieResultaatOp(taakId) {
    const antwoord = await fetch(`/api/fotos/detecties/${taakId}/resultaat`);

    if (!antwoord.ok) {
      throw new Error('Het detectieresultaat kon niet worden opgehaald.');
    }

    return URL.createObjectURL(await antwoord.blob());
  },
};
