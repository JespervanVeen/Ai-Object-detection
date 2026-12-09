import { LitElement, css, html } from 'lit';

class AiObjectApp extends LitElement {
  static styles = css`
    :host {
      display: block;
      min-height: 100vh;
      color: #eef4f7;
      font: 16px/1.5 system-ui, sans-serif;
      background: radial-gradient(ellipse at top, #1a3038, #10151b 65%);
    }

    main {
      box-sizing: border-box;
      width: min(720px, 100%);
      margin: 0 auto;
      padding: 12vh 24px;
    }

    p { color: #b6c8ce; }
    button {
      padding: 10px 16px;
      border: 0;
      border-radius: 8px;
      color: #071210;
      background: #64e6b2;
      font: inherit;
      font-weight: 650;
      cursor: pointer;
    }
    output { display: block; min-height: 1.5em; margin-top: 16px; }
  `;

  static properties = { message: { type: String } };

  constructor() {
    super();
    this.message = '';
  }

  async checkBackend() {
    this.message = 'Connecting…';
    try {
      const response = await fetch('/api/hello');
      if (!response.ok) throw new Error(`Request failed (${response.status})`);
      const data = await response.json();
      this.message = data.message;
    } catch (error) {
      this.message = `Could not reach the backend: ${error.message}`;
    }
  }

  render() {
    return html`
      <main>
        <p>Spring Boot + Lit</p>
        <h1>AI Object Detection</h1>
        <p>Your frontend and backend are ready to build on.</p>
        <button @click=${this.checkBackend}>Check backend</button>
        <output aria-live="polite">${this.message}</output>
      </main>
    `;
  }
}

customElements.define('ai-object-app', AiObjectApp);
