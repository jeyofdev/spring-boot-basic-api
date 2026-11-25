
/**
 * Récupération d'un client depuis l'API.
 */
async function fetchClient(clientId) {
    const response = await fetch(
        `/api/clients/${encodeURIComponent(clientId)}`
    );

    if (!response.ok) {
        throw new Error(
            `Erreur récupération client : ${response.status}`
        );
    }

    return response.json();
}

/**
 * Récupération des comptes associés au client.
 */
async function fetchAccounts(clientId) {
    const response = await fetch(
        `/api/clients/${encodeURIComponent(clientId)}/accounts`
    );

    if (!response.ok) {
        throw new Error(
            `Erreur récupération comptes : ${response.status}`
        );
    }

    return response.json();
}

/**
 * Affichage des informations du client.
 */
function renderClient(client) {
    const {
        id,
        firstName,
        lastName
    } = client;

    document.querySelector("#clientInitial").textContent =
        firstName.charAt(0).toUpperCase();

    document.querySelector("#clientName").textContent =
        `${firstName} ${lastName}`;

    document.querySelector("#clientReference").textContent = id;

    document.querySelector("#clientMaskedId").textContent =
        "*".repeat(10) + id.slice(-4);

    document.querySelector("#clientFirstName").textContent =
        firstName;

    document.querySelector("#clientLastName").textContent =
        lastName;
}

/**
 * Affichage du message d'erreur dans le tableau.
 */
function renderAccountsError(message) {
    const tbody = document.querySelector("#accountsTableBody");

    tbody.replaceChildren();

    const row = document.createElement("tr");
    const cell = document.createElement("td");

    cell.colSpan = 4;
    cell.className = "px-6 py-14 text-center text-red-500";
    cell.textContent = message;

    row.appendChild(cell);
    tbody.appendChild(row);
}

/**
 * Affichage de l'état vide.
 */
function renderEmptyAccounts() {
    renderAccountsError("Aucun compte pour le moment.");

    document.querySelector("#accountsTableBody td").className =
        "px-6 py-14 text-center text-slate-400";
}

/**
 * Création d'une cellule sécurisée.
 */
function createCell(value, className = "") {
    const cell = document.createElement("td");

    cell.className = className;
    cell.textContent = value;

    return cell;
}

/**
 * Affichage des comptes bancaires.
 */
function renderAccounts(accounts) {
    const tbody = document.querySelector("#accountsTableBody");

    document.querySelector("#accountsCount").textContent =
        `${accounts.length} compte(s)`;

    tbody.replaceChildren();

    if (accounts.length === 0) {
        renderEmptyAccounts();
        return;
    }

    accounts.forEach(account => {
        const row = document.createElement("tr");
        row.className = "transition hover:bg-slate-50";

        row.append(
            createCell(
                account.id,
                "whitespace-nowrap px-6 py-4 font-mono text-xs text-slate-500"
            ),

            createCell(
                account.name,
                "whitespace-nowrap px-6 py-4 font-medium text-slate-900"
            ),

            createCell(
                account.type,
                "whitespace-nowrap px-6 py-4 text-slate-600"
            ),

            createCell(
                `${Number(account.balance).toFixed(2)} €`,
                "whitespace-nowrap px-6 py-4 font-semibold text-slate-900"
            )
        );

        tbody.appendChild(row);
    });
}

/**
 * Initialisation de la page.
 */
async function initClientDetails() {
    const clientId = window.location.pathname
        .split("/")
        .filter(Boolean)
        .pop();

    try {
        const [client, accounts] = await Promise.all([
            fetchClient(clientId),
            fetchAccounts(clientId)
        ]);

        renderClient(client);
        renderAccounts(accounts);
    } catch (error) {
        console.error("Erreur :", error);

        renderAccountsError(
            "Impossible de charger les données."
        );

        document.querySelector("#clientName").textContent =
            "Client introuvable";
        document.querySelector("#clientInitial").textContent = "?";
        document.querySelector("#clientReference").textContent = "-";
        document.querySelector("#clientMaskedId").textContent = "-";
        document.querySelector("#clientFirstName").textContent = "-";
        document.querySelector("#clientLastName").textContent = "-";
    }
}

/**
 * Démarrage après chargement du DOM.
 */
document.addEventListener("DOMContentLoaded", initClientDetails);
