
function clientForm() {
    return {
        client: {
            firstName: '',
            lastName: ''
        },

        saving: false,

        init() {
            this.client.firstName = document.querySelector('#firstName').value;
            this.client.lastName = document.querySelector('#lastName').value;
        },

        get isValid() {
            return this.client.firstName.trim().length > 0
                && this.client.lastName.trim().length > 0;
        },

        updateClient() {
            if (!this.isValid || this.saving) return;

            this.saving = true;
        }
    };
}

document.addEventListener('alpine:init', () => {
    Alpine.data('clientForm', clientForm);
});
