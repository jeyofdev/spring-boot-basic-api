# TP Bank

Application bancaire complète développée avec Spring Boot. Elle propose une interface web Thymeleaf ainsi qu'une API REST pour gérer les clients, leurs comptes bancaires et des cotations boursières.

## Fonctionnalités

- Inscription et connexion des utilisateurs avec JWT
- Gestion des mots de passe avec BCrypt
- CRUD des clients
- Création et suppression des comptes bancaires
- Association des comptes à un client
- CRUD des cotations boursières
- Documentation interactive avec Swagger/OpenAPI
- Interface web en Thymeleaf
- Migrations de base de données avec Liquibase

## Technologies

- Java 27
- Spring Boot 4.2
- Spring Web MVC
- Spring Security + JWT
- Spring Data JPA
- PostgreSQL 18
- Liquibase
- Thymeleaf
- Gradle Kotlin DSL
- Swagger / OpenAPI
- Docker Compose

## Prérequis

- JDK 27
- Docker Desktop ou Docker Engine avec Compose

Vérifiez les outils disponibles :

```bash
java -version
docker compose version
```

## Installation

1. Cloner le dépôt et accéder au dossier du projet :

```bash
git clone <URL_DU_DEPOT>
cd demo
```

2. Définir la clé secrète utilisée pour signer les JWT :

```bash
export JWT_SECRET="remplacez-cette-valeur-par-une-cle-secrete-longue-et-aleatoire"
```

Sous Windows PowerShell :

```powershell
$env:JWT_SECRET="remplacez-cette-valeur-par-une-cle-secrete-longue-et-aleatoire"
```

3. Démarrer PostgreSQL :

```bash
docker compose up -d
```

La base `tp_bank` est exposée sur le port `5433`.

4. Lancer l'application :

```bash
./gradlew bootRun
```

Sous Windows :

```powershell
.\gradlew.bat bootRun
```

L'application démarre sur `http://localhost:4040`.

## Interfaces

| Interface | URL |
|---|---|
| Accueil | http://localhost:4040 |
| Connexion | http://localhost:4040/auth/login |
| Inscription | http://localhost:4040/auth/register |
| Clients | http://localhost:4040/clients |
| Comptes | http://localhost:4040/accounts |
| Cotations | http://localhost:4040/stock-quotes |
| Swagger UI | http://localhost:4040/swagger-ui/index.html |
| OpenAPI JSON | http://localhost:4040/v3/api-docs |

## Configuration

La configuration principale se trouve dans `src/main/resources/application.properties`.

| Paramètre | Valeur par défaut |
|---|---|
| Port HTTP | `4040` |
| Base PostgreSQL | `jdbc:postgresql://localhost:5433/tp_bank` |
| Utilisateur | `postgres` |
| Mot de passe | `postgres` |
| Durée de vie du JWT | `86400000` ms, soit 24 heures |

Pour un usage local, PostgreSQL peut être lancé avec le fichier `compose.yaml`. Pour un autre environnement, surchargez les propriétés Spring avec des variables d'environnement ou des arguments JVM.

Exemple :

```bash
export JWT_SECRET="..."
export SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5433/tp_bank"
export SPRING_DATASOURCE_USERNAME="postgres"
export SPRING_DATASOURCE_PASSWORD="postgres"
./gradlew bootRun
```

## Authentification

Les appels aux routes protégées doivent contenir un jeton JWT :

```http
Authorization: Bearer <TOKEN>
```

### Inscription

```bash
curl -X POST http://localhost:4040/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Jean",
    "lastName": "Dupont",
    "email": "jean@example.com",
    "password": "motdepasse-securise"
  }'
```

Le mot de passe doit contenir au moins 8 caractères.

### Connexion

```bash
curl -X POST http://localhost:4040/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "motdepasse-securise"
  }'
```

La réponse contient le jeton à utiliser dans l'en-tête `Authorization`.

## API REST

Le préfixe `/api` est utilisé par les ressources REST.

| Méthode | Route | Description |
|---|---|---|
| `POST` | `/api/clients` | Créer un client |
| `GET` | `/api/clients` | Lister les clients |
| `GET` | `/api/clients/{id}` | Récupérer un client |
| `PUT` | `/api/clients/{id}` | Modifier un client |
| `GET` | `/api/clients/{id}/exists` | Vérifier l'existence d'un client |
| `POST` | `/api/accounts` | Créer un compte |
| `GET` | `/api` | Lister les comptes |
| `GET` | `/api/clients/{clientId}/accounts` | Lister les comptes d'un client |
| `DELETE` | `/api/clients/{clientId}/accounts/{accountId}` | Supprimer un compte |
| `POST` | `/api/stock-quotes` | Créer une cotation |
| `GET` | `/api/stock-quotes` | Lister les cotations |
| `GET` | `/api/stock-quotes/{id}` | Récupérer une cotation |
| `PUT` | `/api/stock-quotes/{id}` | Modifier une cotation |
| `DELETE` | `/api/stock-quotes/{id}` | Supprimer une cotation |
| `GET` | `/api/stock-quotes/exists?symbol=AAPL&company=Apple` | Vérifier une cotation |

Des exemples détaillés sont disponibles dans [routes.md](routes.md).

### Valeurs autorisées

Types de comptes :

- `COURANT`
- `LIVRET_A`
- `PEA`
- `PEL`

Devises :

- `EUR`
- `USD`
- `GBP`
- `CHF`

## Exemples

Créer un client :

```bash
curl -X POST http://localhost:4040/api/clients \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <TOKEN>" \
  -d '{
    "firstName": "Jean",
    "lastName": "Dupont"
  }'
```

Créer un compte courant :

```bash
curl -X POST http://localhost:4040/api/accounts \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <TOKEN>" \
  -d '{
    "clientId": "<CLIENT_ID>",
    "name": "Compte principal",
    "type": "COURANT",
    "balance": 1500.00
  }'
```

Créer une cotation :

```bash
curl -X POST http://localhost:4040/api/stock-quotes \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <TOKEN>" \
  -d '{
    "symbol": "AAPL",
    "company": "Apple",
    "price": 225.50,
    "currency": "USD",
    "changePercent": 1.25
  }'
```

Construire le projet :

```bash
./gradlew build
```

Créer le fichier exécutable Spring Boot :

```bash
./gradlew bootJar
```

Le JAR est généré dans `build/libs/`.

## Structure du projet

```text
src
├── main
│   ├── java/com/tp_bank_ynpv/demo
│   │   ├── domain
│   │   │   ├── model
│   │   │   ├── port
│   │   │   └── usecase
│   │   └── infrastructure
│   │       ├── config
│   │       ├── driven
│   │       └── driving
│   └── resources
│       ├── db/changelog
│       ├── static
│       ├── templates
│       └── application.properties
└── test
    └── java
```

## Docker

Afficher les journaux PostgreSQL :

```bash
docker compose logs -f postgres
```

Arrêter les conteneurs :

```bash
docker compose down
```

Supprimer également les données PostgreSQL :

```bash
docker compose down -v
```
