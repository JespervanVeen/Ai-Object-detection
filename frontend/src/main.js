import { LitElement, css, html } from 'lit';
import { fotoService } from './fotoService.js';
import './components/molecules/photo-card.js';
import './components/organisms/photo-gallery.js';
import './components/organisms/detection-panel.js';

class AiObjectApp extends LitElement {
  // Deze gegevens bepalen wat de gebruiker op de pagina ziet.
  static properties = {
    fotos: { state: true },
    geselecteerdeFoto: { state: true },
    foutmelding: { state: true },
    laden: { state: true },
    resultaatUrl: { state: true },
    detectieLaden: { state: true },
    detectieFout: { state: true },
    detectieTaakId: { state: true },
  };

  static styles = css`
    :host {
      display: block;
      min-height: 100vh;
      color: #1f2937;
      font-family: system-ui, sans-serif;
      background: #f3f4f6;
    }

    main {
      max-width: 1100px;
      margin: 0 auto;
      padding: 2rem;
    }

    .werkvlak {
      display: grid;
      grid-template-columns: minmax(0, 1fr) minmax(0, 1fr);
      gap: 2rem;
      align-items: start;
    }

    h1 {
      margin-top: 0;
    }

    @media (max-width: 760px) {
      .werkvlak {
        grid-template-columns: 1fr;
      }
    }
  `;

  constructor() {
    super();
    // Koppel de knop aan deze pagina, zodat de detectie-functie de juiste gegevens gebruikt.
    this.voerDetectieUit = this.voerDetectieUit.bind(this);
    this.fotos = [];
    this.geselecteerdeFoto = null;
    this.foutmelding = '';
    this.laden = true;
    this.resultaatUrl = '';
    this.detectieLaden = false;
    this.detectieFout = '';
    this.detectieTaakId = '';
  }

  connectedCallback() {
    super.connectedCallback();
    this.laadFotos();
  }

  // Haal de foto's op zodra de pagina opent.
  async laadFotos() {
    try {
      this.fotos = await fotoService.haalFotosOp();
    } catch (fout) {
      this.foutmelding = fout.message;
    } finally {
      this.laden = false;
    }
  }

  // Bewaar welke foto is gekozen en wis het vorige resultaat.
  selecteerFoto(foto) {
    if (this.resultaatUrl) {
      URL.revokeObjectURL(this.resultaatUrl);
    }
    this.geselecteerdeFoto = foto;
    this.resultaatUrl = '';
    this.detectieFout = '';
    this.detectieTaakId = '';
  }

  // Start YOLO, wacht op de bevestiging en controleer daarna de taakstatus.
  async voerDetectieUit() {
    this.detectieLaden = true;
    this.detectieFout = '';

    try {
      const taak = await fotoService.startDetectie(this.geselecteerdeFoto.id);
      this.detectieTaakId = taak.taakId;

      let status = taak.status;
      while (status === 'BEZIG') {
        await new Promise((klaar) => setTimeout(klaar, 1000));
        status = (await fotoService.haalDetectieStatusOp(taak.taakId)).status;
      }

      if (status === 'MISLUKT') {
        throw new Error('YOLO kon de foto niet verwerken.');
      }

      this.resultaatUrl = await fotoService.haalDetectieResultaatOp(taak.taakId);
    } catch (fout) {
      this.detectieFout = fout.message;
    } finally {
      this.detectieLaden = false;
    }
  }

  render() {
    return html`
      <main>
        <h1>YOLO objectdetectie</h1>
        <p>Kies een foto en start daarna de detectie.</p>

        ${this.toonFotostatus()}

        <div class="werkvlak">
          ${this.toonFotogalerij()}
          ${this.toonDetectiepaneel()}
        </div>
      </main>
    `;
  }

  // Laat zien of foto's nog laden, of er een fout is, of dat er geen foto's zijn.
  toonFotostatus() {
    if (this.laden) return html`<p>Foto's laden...</p>`;
    if (this.foutmelding) return html`<p role="alert">${this.foutmelding}</p>`;
    if (this.fotos.length === 0) return html`<p>Er zijn nog geen foto's beschikbaar.</p>`;
    return '';
  }

  // De galerij geeft door welke foto de gebruiker aanklikt.
  toonFotogalerij() {
    return html`<photo-gallery
      .fotos=${this.fotos}
      .geselecteerdeFotoId=${this.geselecteerdeFoto?.id}
      .uitgeschakeld=${this.detectieLaden}
      @foto-kiezen=${(event) => this.selecteerFoto(event.detail)}
    ></photo-gallery>`;
  }

  // Het resultaatpaneel verschijnt pas nadat er een foto is gekozen.
  toonDetectiepaneel() {
    if (!this.geselecteerdeFoto) return '';

    return html`<detection-panel
      .afbeeldingUrl=${this.resultaatUrl || this.geselecteerdeFoto.url}
      .detectieLaden=${this.detectieLaden}
      .detectieTaakId=${this.detectieTaakId}
      .foutmelding=${this.detectieFout}
      @detectie-starten=${this.voerDetectieUit}
    ></detection-panel>`;
  }
}

customElements.define('ai-object-app', AiObjectApp);
