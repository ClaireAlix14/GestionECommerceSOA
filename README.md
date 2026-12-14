# GestionECommerceSOA

## Architecture

![Architecture](architecture.svg)

### Microservices métiers
Nôtre architecture est composée de 3 micro-services métiers :

- ClientManagementMS : utilise sa propre BDD et gère les clients. Ce micro-service permet d'ajouter, de supprimer, de modifier et consulter les informations d'un client. Il est accessible depuis le port 8081.

- InventoryManagementMS : utilise également sa propre BDD  et permet de gérer les produits en stocks. Nous pouvons lister tous les produits, ajouter/suprimer/modifier un produit et vérifier la disponibilité d'un produit. Il est accessible depuis le port 8083.

- OrderManagementMS : utilise sa propre BDD contenant 2 tables (Order et OrderItem) et permet de gérer les commandes. Nous pouvons lister les commandes et leur contenus (seulement les id des produits et leur quantité), creer/suprimer/modifier une commande. Il est accessible depuis le port 8082.

### Orchestration et infrastructure

- EcommerceOrchestratorMS : microservice orchestrateur qui coordonne les appels entre les microservices métiers via leurs noms enregistrés dans Eureka. Il permet notamment de passer une commande complète (vérification du client et du stock, calcul du prix total, création de la commande et décrémentation du stock) et de consulter le détail complet d'une commande (informations du client, des produits et de la commande). Il est accessible depuis le port 8080.

- DiscoveryMS : serveur de découverte Eureka jouant le rôle d'annuaire de services. Chaque microservice s'y enregistre au démarrage afin de pouvoir être appelé par son nom sans adresse IP ni port en dur. Il est accessible depuis le port 8761.

- ConfigServer : serveur de configuration Spring Cloud Config relié à un dépôt Git externe. Il centralise les paramètres de configuration (ports, URLs) via un profil default, permettant de modifier la configuration sans recompiler les microservices. Il est accessible depuis le port 8888.

## Routes disponibles

### ClientManagementMS, port 8081

| Méthode | Route | Description |
| --- | --- | --- |
| `GET` | `/clients/count` | Retourne le nombre de clients. |
| `GET` | `/clients` | Liste tous les clients au format JSON. |
| `GET` | `/clients/{id}` | Retourne un client par son identifiant. Le contenu peut être JSON ou XML selon l'en-tête `Accept`. |
| `POST` | `/clients` | Ajoute un client. Corps JSON : `{"id": ..., "name": "...", "email": "...", "address": "...", "phoneNumber": "..."}`. |
| `PUT` | `/clients/{id}` | Remplace les informations d'un client. L'identifiant présent dans le corps est remplacé par `{id}`. |
| `DELETE` | `/clients/{id}` | Supprime un client. |

### InventoryManagementMS, port 8083

| Méthode | Route | Description |
| --- | --- | --- |
| `GET` | `/stocks` | Liste tous les produits en stock. |
| `GET` | `/stocks/{id}` | Retourne un produit par son identifiant. |
| `GET` | `/stocks/{id}/available/{quantity}` | Indique si la quantité demandée est disponible. |
| `POST` | `/stocks` | Ajoute un produit. Corps JSON : `{"id": 106, "name": "...", "quantity": ..., "price": ...}`. |
| `PUT` | `/stocks/{id}` | Modifie les informations d'un produit. |
| `PUT` | `/stocks/{id}/{num}` | Ajoute `num` unités au stock. |
| `PUT` | `/stocks/{id}/decrease/{quantity}` | Retire `quantity` unités du stock. |
| `DELETE` | `/stocks/{id}` | Supprime un produit. |

### OrderManagementMS, port 8082

| Méthode | Route | Description |
| --- | --- | --- |
| `GET` | `/orders/count` | Retourne le nombre de commandes. |
| `GET` | `/orders` | Liste toutes les commandes. |
| `GET` | `/orders/{id}` | Retourne une commande par son identifiant. |
| `GET` | `/orders/pending` | Liste les commandes ayant le statut `PENDING_STOCK`. |
| `GET` | `/orders/{orderId}/items` | Liste les articles associés à une commande. |
| `POST` | `/orders` | Crée une commande. Corps JSON : `{"id": 2, "clientId": 1, "date": "2026-12-14", "price": 30.0, "status": "VALIDATED"}`. |
| `POST` | `/order-items` | Ajoute un article à une commande. Corps JSON : `{"id": 3, "orderId": 2, "itemId": 101, "quantity": 2}`. |
| `PUT` | `/orders/{id}` | Modifie une commande. |
| `DELETE` | `/orders/{id}` | Supprime une commande et ses articles associés. |

Les statuts disponibles pour une commande sont : `PAID`, `PENDING_STOCK`, `VALIDATED`, `SENT` et `RECEIVED`.

### EcommerceOrchestratorMS, port 8080

| Méthode | Route | Description |
| --- | --- | --- |
| `POST` | `/checkout` | Vérifie le client et le stock, calcule le prix total, crée la commande et ses articles, puis décrémente le stock lorsque tout est disponible. |
| `GET` | `/orders/{id}/details` | Retourne tous les détails d'une commande, du client et des articles. |

Corps JSON attendu pour la route `/checkout` :

```json
{
  "order": {
    "id": 2,
    "clientId": 1,
    "date": "2026-12-14",
    "price": 0,
    "status": "VALIDATED"
  },
  "items": [
    {
      "id": 3,
      "orderId": 0,
      "itemId": 101,
      "quantity": 2
    }
  ]
}
```

Le prix et le statut de la commande sont calculés automatiquement par l'orchestrateur. Une commande est créée avec le statut `VALIDATED` si tous les produits sont disponibles, sinon avec `PENDING_STOCK`.
