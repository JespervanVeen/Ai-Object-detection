import { LitElement, css, html } from 'lit';

class AppButton extends LitElement {
  // De knop kan er uitzien als een gewone knop of als een fotokaart.
  static properties = {
    variant: { type: String, reflect: true },
    disabled: { type: Boolean, reflect: true },
    selected: { type: Boolean, reflect: true },
  };

  static styles = css`
    button {
      padding: 0.75rem 1rem;
      color: white;
      text-align: center;
      background: #2563eb;
      border: 0;
      border-radius: 0.5rem;
      cursor: pointer;
    }

    button:disabled {
      cursor: wait;
      opacity: 0.7;
    }

    :host([variant='photo']) button {
      display: block;
      width: 100%;
      padding: 0;
      overflow: hidden;
      color: inherit;
      text-align: left;
      background: white;
      border: 2px solid transparent;
      border-radius: 0.75rem;
    }

    :host([variant='photo'][selected]) button {
      border-color: #2563eb;
    }
  `;

  constructor() {
    super();
    this.variant = 'primary';
    this.disabled = false;
    this.selected = false;
  }

  render() {
    return html`<button ?disabled=${this.disabled} @click=${this._click}>
      <slot></slot>
    </button>`;
  }

  _click() {
    // De onderdelen erboven kunnen luisteren wanneer deze knop wordt gebruikt.
    this.dispatchEvent(new Event('button-click', { bubbles: true, composed: true }));
  }
}

customElements.define('app-button', AppButton);
