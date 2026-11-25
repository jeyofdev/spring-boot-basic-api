function clientForm() {
    return {
        newClient: {
            firstName: '',
            lastName: ''
        },

        saving: false,

        get isValid() {
            return this.newClient.firstName.trim().length > 0
                && this.newClient.lastName.trim().length > 0;
        },

        createClient() {
            if (!this.isValid) return;

            this.saving = true;
        }
    };
}

document.addEventListener('alpine:init', () => {
    Alpine.data('clientForm', clientForm);
});