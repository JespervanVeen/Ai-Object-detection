import { LitElement, css, html } from 'lit';
import '../atoms/app-button.js';
import '../atoms/photo-image.js';

class PhotoCard extends LitElement {
  // Een fotokaart bestaat uit een knop, een afbeelding en een fotonaam.
  static properties = {
    foto: { type: Object },
    geselecteerd: { type: Boolean },
    uitgeschakeld: { type: Boolean },
  };

  static styles = css`
    :host {
      display: block;
    }

    .naam {
      display: block;
      padding: 0.75rem;
    }
  `;

  render() {
    if (!this.foto) return '';

    return html`<app-button
      variant="photo"
      ?selected=${this.geselecteerd}
      ?disabled=${this.uitgeschakeld}
      @button-click=${this._kiesFoto}
      aria-label="Bekijk foto ${this.foto.id}"
    >
      <photo-image
        size="thumbnail"
        .src=${this.foto.url}
        alt="Demo foto ${this.foto.id}"
      ></photo-image>
      <span class="naam">Foto ${this.foto.id}</span>
    </app-button>`;
  }

  _kiesFoto() {
    this.dispatchEvent(
      new CustomEvent('foto-kiezen', { detail: this.foto, bubbles: true, composed: true }),
    );
  }
}

customElements.define('photo-card', PhotoCard);
