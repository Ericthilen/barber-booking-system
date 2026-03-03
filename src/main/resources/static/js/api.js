// api.js - Hanterar anrop till backend och sparar JWT-token
const API_URL = 'http://localhost:8080/api';

const api = {
    // Spara token i sessionStorage (försvinner när webbläsaren stängs)
    setToken: (token) => sessionStorage.setItem('barber_token', token),
    
    // Hämta token från sessionStorage
    getToken: () => sessionStorage.getItem('barber_token'),
    
    // Ta bort token (logga ut)
    logout: () => {
        sessionStorage.removeItem('barber_token');
        window.location.href = 'login.html';
    },

    // Generell fetch-funktion som sköter headers och tokens automatiskt
    async request(endpoint, options = {}) {
        const token = this.getToken();
        
        const headers = {
            'Content-Type': 'application/json',
            ...options.headers
        };

        if (token) {
            headers['Authorization'] = `Bearer ${token}`;
        }

        const response = await fetch(`${API_URL}${endpoint}`, {
            ...options,
            headers
        });

        if (response.status === 401 || response.status === 403) {
            // Om token är ogiltig eller saknas, skicka till login
            if (!window.location.pathname.includes('login.html') && !window.location.pathname.includes('register.html')) {
                this.logout();
            }
        }

        if (!response.ok) {
            // Försök läsa JSON-fel, men fall tillbaka till status-text om det misslyckas
            let errorMessage = 'Något gick fel vid anropet';
            try {
                const text = await response.text();
                try {
                    const errorData = JSON.parse(text);
                    errorMessage = errorData.detail || errorData.message || errorMessage;
                } catch (e) {
                    errorMessage = text || errorMessage;
                }
            } catch (e) {
                // Om det inte går att läsa text alls
            }
            throw new Error(errorMessage);
        }

        const contentType = response.headers.get("content-type");
        if (contentType && contentType.includes("application/json")) {
            return response.json();
        }
        return response.text();
    },

    // Visa en snygg modal istället för alert/confirm
    async showModal(title, message, showCancel = false) {
        return new Promise((resolve) => {
            // Skapa modal om den inte finns
            let overlay = document.getElementById('api-modal-overlay');
            if (!overlay) {
                overlay = document.createElement('div');
                overlay.id = 'api-modal-overlay';
                overlay.className = 'modal-overlay';
                overlay.innerHTML = `
                    <div class="modal">
                        <h2 id="modal-title"></h2>
                        <div id="modal-message" style="margin: 1.5rem 0; color: var(--text-muted);"></div>
                        <div class="modal-buttons">
                            <button id="modal-cancel" class="secondary" style="display:none">Avbryt</button>
                            <button id="modal-ok">OK</button>
                        </div>
                    </div>
                `;
                document.body.appendChild(overlay);
            }

            const titleEl = overlay.querySelector('#modal-title');
            const messageEl = overlay.querySelector('#modal-message');
            const cancelBtn = overlay.querySelector('#modal-cancel');
            const okBtn = overlay.querySelector('#modal-ok');

            titleEl.textContent = title;
            messageEl.textContent = message;
            cancelBtn.style.display = showCancel ? 'block' : 'none';
            
            overlay.style.display = 'flex';

            const cleanup = (result) => {
                overlay.style.display = 'none';
                okBtn.removeEventListener('click', onOk);
                cancelBtn.removeEventListener('click', onCancel);
                resolve(result);
            };

            const onOk = () => cleanup(true);
            const onCancel = () => cleanup(false);

            okBtn.addEventListener('click', onOk);
            cancelBtn.addEventListener('click', onCancel);
        });
    }
};
