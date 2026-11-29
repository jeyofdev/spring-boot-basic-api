# TP Bank API --- Exemples de requêtes

**Base URL locale :** `http://localhost:4040`\
**Préfixe API :** `/api`

Les exemples utilisent `curl`. Remplacez les identifiants (`clientId`,
`accountId`, `id`) par ceux retournés par l'API.

> **Authentification :** si la sécurité JWT est activée sur la route
> appelée, ajoutez l'en-tête `Authorization: Bearer <TOKEN>` aux
> requêtes. Les routes publiques de votre configuration n'en ont pas
> besoin.

## Conventions

-   `Content-Type: application/json` pour les requêtes avec un corps
    JSON.
-   Les exemples de création utilisent `POST`.
-   Les réponses `204 No Content` ne contiennent pas de corps.
-   Les exemples de réponses JSON sont indicatifs : les propriétés
    exactes dépendent des composants `ClientDTO`, `AccountDTO` et
    `StockQuoteDTO`.

------------------------------------------------------------------------

# 1. Clients

## 1.1 Créer un client

**POST** `/api/clients`

``` bash
curl -X POST http://localhost:4040/api/clients \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Jean",
    "lastName": "Dupont"
  }'
```

**Réponse attendue :** `201 Created`

Le contrôleur renvoie un `ClientDTO`. La liste des comptes est
initialisée à vide lors de la création.

## 1.2 Lister tous les clients

**GET** `/api/clients`

``` bash
curl -X GET http://localhost:4040/api/clients \
  -H "Accept: application/json"
```

**Réponse attendue :** `200 OK`

Le résultat est une liste de `ClientDTO`, chaque client étant accompagné
de ses comptes.

## 1.3 Récupérer un client par son identifiant

**GET** `/api/clients/{id}`

``` bash
curl -X GET http://localhost:4040/api/clients/01JCLIENT123456789 \
  -H "Accept: application/json"
```

**Réponse attendue :** `200 OK`

**Erreur possible :** `404 Not Found` si le client n'existe pas.

## 1.4 Modifier un client

**PUT** `/api/clients/{id}`

``` bash
curl -X PUT http://localhost:4040/api/clients/01JCLIENT123456789 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Jean-Pierre",
    "lastName": "Dupont"
  }'
```

**Réponse attendue :** `204 No Content`

**Erreur possible :** `404 Not Found` si aucun client ne correspond à
l'identifiant.

## 1.5 Vérifier l'existence d'un client

**GET** `/api/clients/{id}/exists`

``` bash
curl -X GET http://localhost:4040/api/clients/01JCLIENT123456789 \
  -H "Accept: application/json"
```

**Réponse attendue :** `200 OK`, avec un booléen (`true` ou `false`).

------------------------------------------------------------------------

# 2. Comptes

## 2.1 Créer un compte

**POST** `/api/accounts`

``` bash
curl -X POST http://localhost:4040/api/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "clientId": "01JCLIENT123456789",
    "name": "Compte courant",
    "type": "CURRENT",
    "balance": 1500.00
  }'
```

**Réponse attendue :** `201 Created`

Le contrôleur renvoie un `AccountDTO`, construit à partir du compte créé
et du client associé.

> La valeur `"CURRENT"` est un exemple de type. Utilisez une valeur
> réellement déclarée dans votre enum de type de compte.

## 2.2 Lister tous les comptes

**GET** `/api`

``` bash
curl -X GET http://localhost:4040/api \
  -H "Accept: application/json"
```

**Réponse attendue :** `200 OK`, avec une liste de `AccountDTO`.

> Dans le contrôleur fourni, la méthode `findAll()` de
> `AccountController` est annotée `@GetMapping` et le contrôleur est
> préfixé par `@RequestMapping("/api")`. Son URL est donc `GET /api`.

## 2.3 Lister les comptes d'un client

**GET** `/api/clients/{clientId}/accounts`

``` bash
curl -X GET http://localhost:4040/api/clients/01JCLIENT123456789/accounts \
  -H "Accept: application/json"
```

**Réponse attendue :** `200 OK`, avec une liste de `AccountDTO`.

**Erreur possible :** `404 Not Found` si le client n'existe pas.

## 2.4 Supprimer un compte appartenant à un client

**DELETE** `/api/clients/{clientId}/accounts/{accountId}`

``` bash
curl -X DELETE \
  http://localhost:4040/api/clients/01JCLIENT123456789/accounts/01JACCOUNT123456789
```

**Réponse attendue :** `204 No Content`

**Erreurs possibles :** `404 Not Found` si le client ou le compte est
introuvable (selon le comportement de `DeleteAccountByClient` et la
gestion globale des exceptions).

------------------------------------------------------------------------

# 3. Cotations boursières

## 3.1 Créer une cotation

**POST** `/api/stock-quotes`

``` bash
curl -X POST http://localhost:4040/api/stock-quotes \
  -H "Content-Type: application/json" \
  -d '{
    "symbol": "AAPL",
    "company": "Apple",
    "price": 225.50,
    "currency": "USD",
    "changePercent": 1.25
  }'
```

**Réponse attendue :** `201 Created`

Le contrôleur renvoie un `StockQuoteDTO`.

> `"USD"` est un exemple de devise. Utilisez une valeur acceptée par
> votre enum `Currency`.

## 3.2 Lister toutes les cotations

**GET** `/api/stock-quotes`

``` bash
curl -X GET http://localhost:4040/api/stock-quotes \
  -H "Accept: application/json"
```

**Réponse attendue :** `200 OK`, avec une liste de `StockQuoteDTO`.

## 3.3 Récupérer une cotation par son identifiant

**GET** `/api/stock-quotes/{id}`

``` bash
curl -X GET http://localhost:4040/api/stock-quotes/01JQUOTE123456789 \
  -H "Accept: application/json"
```

**Réponse attendue :** `200 OK`

**Erreur possible :** `404 Not Found` si la cotation n'existe pas.

## 3.4 Modifier une cotation

**PUT** `/api/stock-quotes/{id}`

``` bash
curl -X PUT http://localhost:4040/api/stock-quotes/01JQUOTE123456789 \
  -H "Content-Type: application/json" \
  -d '{
    "symbol": "AAPL",
    "company": "Apple",
    "price": 230.00,
    "currency": "USD",
    "changePercent": 2.10
  }'
```

**Réponse attendue selon le code actuel :** `200 OK`, avec le
`StockQuoteDTO` renvoyé dans le corps.

> Attention : l'annotation `@ApiResponse` du contrôleur annonce `204`,
> mais la méthode retourne un `StockQuoteDTO` et porte
> `@ResponseStatus(HttpStatus.OK)`. Le comportement effectif est donc
> `200 OK`.

## 3.5 Supprimer une cotation

**DELETE** `/api/stock-quotes/{id}`

``` bash
curl -X DELETE http://localhost:4040/api/stock-quotes/01JQUOTE123456789
```

**Réponse attendue :** `204 No Content`

**Erreur possible :** `404 Not Found` si la cotation n'existe pas.

## 3.6 Vérifier l'existence d'une cotation

**GET** `/api/stock-quotes/exists?symbol={symbol}&company={company}`

``` bash
curl -G http://localhost:4040/api/stock-quotes/exists \
  --data-urlencode "symbol=AAPL" \
  --data-urlencode "company=Apple"
```

**Réponse attendue :** `200 OK`, avec un booléen (`true` ou `false`).

------------------------------------------------------------------------

# 4. Récapitulatif des endpoints

  ------------------------------------------------------------------------------------------------------
Méthode           URL                                              Description       Réponse nominale
  ----------------- ------------------------------------------------ ----------------- -----------------
`POST`            `/api/clients`                                   Créer un client   `201`

`GET`             `/api/clients`                                   Lister les        `200`
clients

`GET`             `/api/clients/{id}`                              Détail d'un       `200`
client

`PUT`             `/api/clients/{id}`                              Modifier un       `204`
client

`GET`             `/api/clients/{id}/exists`                       Vérifier un       `200`
client

`POST`            `/api/accounts`                                  Créer un compte   `201`

`GET`             `/api`                                           Lister tous les   `200`
comptes

`GET`             `/api/clients/{clientId}/accounts`               Lister les        `200`
comptes d'un      
client

`DELETE`          `/api/clients/{clientId}/accounts/{accountId}`   Supprimer un      `204`
compte d'un       
client

`POST`            `/api/stock-quotes`                              Créer une         `201`
cotation

`GET`             `/api/stock-quotes`                              Lister les        `200`
cotations

`GET`             `/api/stock-quotes/{id}`                         Détail d'une      `200`
cotation

`PUT`             `/api/stock-quotes/{id}`                         Modifier une      `200`
cotation

`DELETE`          `/api/stock-quotes/{id}`                         Supprimer une     `204`
cotation

`GET`             `/api/stock-quotes/exists`                       Vérifier une      `200`
cotation par      
symbole et        
entreprise
  ------------------------------------------------------------------------------------------------------

------------------------------------------------------------------------

# 5. Documentation Swagger

Si Swagger UI est activé dans l'application, ouvrez :

`http://localhost:4040/swagger-ui/index.html`

La spécification OpenAPI JSON est généralement disponible à l'adresse :

`http://localhost:4040/v3/api-docs`
