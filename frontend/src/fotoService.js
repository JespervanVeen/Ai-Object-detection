export const fotoService = {
  // Vraag de lijst met foto's op bij de Java-backend.
  async haalFotosOp() {
    const antwoord = await fetch('/api/fotos');

    if (!antwoord.ok) {
      throw new Error("De foto's konden niet worden opgehaald.");
    }

    return antwoord.json();
  },

  // Vraag YOLO om de gekozen foto te verwerken en geef de resultaat-afbeelding terug.
  async haalDetectieOp(fotoId) {
    const antwoord = await fetch(`/api/fotos/${fotoId}/detectie`);

    if (!antwoord.ok) {
      throw new Error('YOLO kon de foto niet verwerken.');
    }

    return URL.createObjectURL(await antwoord.blob());
  },
};
