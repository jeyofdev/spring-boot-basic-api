
function clientsPage() {
    return {
        clients: [],
        search: '',
        loading: true,
        error: '',
        user: null,

        get totalClients() {
            return this.clients.length;
        },

        get filteredClients() {
            const query = this.search.toLowerCase().trim();

            if (!query) {
                return this.clients;
            }

            return this.clients.filter(client =>
                [
                    client.id,
                    client.firstName,
                    client.lastName,
                    client.email
                ]
                    .filter(Boolean)
                    .some(value =>
                        String(value).toLowerCase().includes(query)
                    )
            );
        },

        checkAuthentication() {
            const token = localStorage.getItem('token');
            const user = localStorage.getItem('user');

            if (!token) {
                window.location.replace('/auth/login');
                return false;
            }

            try {
                this.user = user ? JSON.parse(user) : null;
            } catch {
                this.logout();
                return false;
            }

            return true;
        },

        async loadClients() {
            if (!this.checkAuthentication()) {
                return;
            }

            const token = localStorage.getItem('token');

            try {
                const response = await fetch('/api/clients', {
                    method: 'GET',
                    headers: {
                        'Accept': 'application/json',
                        'Authorization': `Bearer ${token}`
                    }
                });

                if (response.status === 401 || response.status === 403) {
                    this.logout();
                    return;
                }

                if (!response.ok) {
                    throw new Error(
                        'Impossible de récupérer les clients.'
                    );
                }

                const data = await response.json();

                if (!Array.isArray(data)) {
                    throw new Error(
                        'Le serveur a retourné un format de données invalide.'
                    );
                }

                this.clients = data;

            } catch (error) {
                console.error('Erreur chargement clients :', error);
                this.error = error.message;

            } finally {
                this.loading = false;
            }
        },

        logout() {
            localStorage.removeItem('token');
            localStorage.removeItem('user');

            window.location.replace('/auth/login');
        }
    };
}
