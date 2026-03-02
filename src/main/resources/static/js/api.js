// api.js - Hanterar anrop till backend och sparar JWT-token
const API_URL = 'http://localhost:8080/api';

const api = {
    // Spara token i localStorage
    setToken: (token) => localStorage.setItem('barber_token', token),
    
    // Hämta token från localStorage
    getToken: () => localStorage.getItem('barber_token'),
    
    // Ta bort token (logga ut)
    logout: () => {
        localStorage.removeItem('barber_token');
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
            const errorData = await response.json().catch(() => ({}));
            throw new Error(errorData.detail || 'Något gick fel vid anropet');
        }

        return response.status === 204 ? null : response.json();
    }
};
