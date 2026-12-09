import { LitElement, css, html } from 'lit';

class AiObjectApp extends LitElement {
  static styles = css`
    :host {
      display: block;
      min-height: 100vh;
      color: #1f2937;
      font-family: system-ui, sans-serif;
    }

    main {
      display: grid;
      min-height: 100vh;
      place-items: center;
    }

    h1 {
      margin: 0;
      font-size: clamp(2rem, 6vw, 3.5rem);
    }
  `;

  render() {
    return html`
      <main>
        <h1>AI Object Detection</h1>
      </main>
    `;
  }
}

customElements.define('ai-object-app', AiObjectApp);
