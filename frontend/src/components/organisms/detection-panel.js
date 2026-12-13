import { LitElement, css, html } from 'lit';
import '../atoms/app-button.js';
import '../atoms/photo-image.js';

class DetectionPanel extends LitElement {
  // Hier start de gebruiker de herkenning en bekijkt die het resultaat.
  static properties = {
    afbeeldingUrl: { type: String },
    detectieLaden: { type: Boolean },
    detectieTaakId: { type: String },
    foutmelding: { type: String },
  };

  static styles = css`
    :host {
      display: block;
    }
  `;

  render() {
    return html`
      <section aria-label="Geselecteerde foto">
        <h2>Geselecteerde foto</h2>
        <app-button ?disabled=${this.detectieLaden} @button-click=${this._startDetectie}>
          ${this.detectieLaden ? 'YOLO is bezig...' : 'Start YOLO'}
        </app-button>
        ${this.detectieLaden
          ? html`<p aria-live="polite">Aanvraag ontvangen. Taaknummer: ${this.detectieTaakId}</p>`
          : ''}
        ${this.foutmelding ? html`<p role="alert">${this.foutmelding}</p>` : ''}
        <photo-image
          size="large"
          .src=${this.afbeeldingUrl}
          alt=${this.detectieLaden ? 'YOLO verwerkt de geselecteerde foto' : 'Geselecteerde foto of detectieresultaat'}
        ></photo-image>
      </section>
    `;
  }

  _startDetectie() {
    this.dispatchEvent(new Event('detectie-starten', { bubbles: true, composed: true }));
  }
}

customElements.define('detection-panel', DetectionPanel);
