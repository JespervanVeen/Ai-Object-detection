import { LitElement, css, html } from 'lit';
import '../molecules/photo-card.js';

class PhotoGallery extends LitElement {
  // De galerij maakt voor iedere foto één fotokaart.
  static properties = {
    fotos: { type: Array },
    geselecteerdeFotoId: { type: Number },
    uitgeschakeld: { type: Boolean },
  };

  static styles = css`
    :host {
      display: grid;
      grid-template-columns: repeat(auto-fill, minmax(160px, 1fr));
      gap: 1rem;
      align-items: start;
    }
  `;

  constructor() {
    super();
    this.fotos = [];
    this.uitgeschakeld = false;
  }

  render() {
    return html`${this.fotos.map(
      (foto) => html`<photo-card
        .foto=${foto}
        .geselecteerd=${this.geselecteerdeFotoId === foto.id}
        .uitgeschakeld=${this.uitgeschakeld}
      ></photo-card>`,
    )}`;
  }
}

customElements.define('photo-gallery', PhotoGallery);
