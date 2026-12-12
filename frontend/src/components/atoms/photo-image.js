import { LitElement, css, html } from 'lit';

class PhotoImage extends LitElement {
  // Dezelfde afbeelding wordt als kleine tegel en als grote foto gebruikt.
  static properties = {
    src: { type: String },
    alt: { type: String },
    size: { type: String },
  };

  static styles = css`
    img {
      display: block;
      width: 100%;
      object-fit: cover;
    }

    :host([size='thumbnail']) img {
      height: 130px;
    }

    :host([size='large']) img {
      max-width: 100%;
      max-height: 65vh;
      margin-top: 1rem;
      object-fit: contain;
      border-radius: 0.75rem;
    }
  `;

  constructor() {
    super();
    this.src = '';
    this.alt = '';
    this.size = 'thumbnail';
  }

  render() {
    return html`<img src=${this.src} alt=${this.alt} />`;
  }
}

customElements.define('photo-image', PhotoImage);
