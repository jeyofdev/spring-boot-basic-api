
function clientsPage() {
    return {
        clients: [],
        search: '',
        loading: true,
        error: '',
        user: null,
        apiConnected: false,

        get totalClients() {
            return this.clients.length;
        },

        get filteredClients() {
            const term = this.search.toLowerCase().trim();

            if (!term) {
                return this.clients;
            }

            return this.clients.filter(client => {
                return (
                    String(client.id ?? '').toLowerCase().includes(term) ||
                    String(client.firstName ?? '').toLowerCase().includes(term) ||
                    String(client.lastName ?? '').toLowerCase().includes(term)
                );
            });
        },

        async init() {
            const token = this.checkAuthentication();

            if (!token) {
                this.loading = false;
                return;
            }

            await this.loadClients();

            this.$nextTick(() => {
                lucide.createIcons();
            });
        },

        checkAuthentication() {
            const token = localStorage.getItem('token');

            if (!token) {
                window.location.href = '/auth/login';
                return null;
            }

            try {
                this.user = JSON.parse(
                    localStorage.getItem('user') || 'null'
                );
            } catch (error) {
                console.error('Erreur utilisateur localStorage :', error);
                this.user = null;
            }

            return token;
        },

        async loadClients() {
            const token = this.checkAuthentication();

            if (!token) {
                this.loading = false;
                return;
            }

            this.loading = true;
            this.error = '';
            this.apiConnected = false;

            try {
                const response = await fetch('/api/clients', {
                    method: 'GET',
                    headers: {
                        'Accept': 'application/json',
                        'Authorization': `Bearer ${token}`
                    }
                });

                if (response.status === 401) {
                    this.logout();
                    return;
                }

                if (response.status === 403) {
                    throw new Error(
                        'Accès refusé. Vous ne disposez pas des autorisations nécessaires.'
                    );
                }

                if (!response.ok) {
                    throw new Error(`Erreur serveur : HTTP ${response.status}`);
                }

                const data = await response.json();

                if (!Array.isArray(data)) {
                    throw new Error(
                        'La réponse de l’API ne contient pas une liste de clients.'
                    );
                }

                this.clients = data;
                this.apiConnected = true;

            } catch (error) {
                console.error('Erreur API clients :', error);
                this.error = error.message ||
                    'Une erreur est survenue lors du chargement des clients.';

            } finally {
                this.loading = false;

                this.$nextTick(() => {
                    lucide.createIcons();
                });
            }
        },

        logout() {
            localStorage.removeItem('token');
            localStorage.removeItem('user');
            window.location.href = '/auth/login';
        }
    };
}

document.addEventListener('DOMContentLoaded', () => {
    lucide.createIcons();
});
