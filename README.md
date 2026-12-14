# GestionECommerceSOA

## Architecture

![Architecture](architecture.svg)

Nous avons 3 Micro-services :

- ClientManagementMS, il utilise sa propre BDD et gere les clients. Il permet d'ajouter, de supprimer, de modifier les informations d'un client. Il est accessible depuis le port 8081.


- InventoryManagementMS,il utilise egalement sa propre BDD  et permet de gerer les produits en stock. Nous pouvons lister tous les produits en stocks, ajouter/suprimer/modifier un produit et nous pouvons egalement verifier la disponibilité d'un produit. Il est accessible depuis le port 8083.

- OrderManagementMS, il utilise sa propre BDD contenant 2 tables Order et OrderItem et permet de gerer les commandes. Nous pouvons lister les commandes et leur contenus (seulement les id des produits et leur quantité), creer/suprimer/modifier une commande. Il est accessible depuis le port 8082.

Nous avons egalement un micro service orchestrateur:
Il permet de conneter nos micro-services entre eux, notamment d'avoir les details complets d'une commande (informations du client, informations des produits, prix ect) ou encore de creer une commande en verifiant le stock et calculant le prix total de la commande. Il est accessible depuis le port 8080.

Service de decouverte (DiscoveryMS): 
Il est accessible depuis le port 8761.


Pour rendre le projet plus realiste, nous avons creer un serveur de configuration lié à un repo github. Nous avons fait un profil default qui reprend notre configuration initial mais la rendant plus facilement modifiable. Il est accessible depuis le port 8888.

## Routes disponibles

### ClientManagementMS, port 8081

| Méthode | Route | Description |
| --- | --- | --- |
| `GET` | `/clients/count` | Retourne le nombre de clients. |
| `GET` | `/clients` | Liste tous les clients au format JSON. |
| `GET` | `/clients/{id}` | Retourne un client par son identifiant. Le contenu peut être JSON ou XML selon l'en-tête `Accept`. |
| `POST` | `/clients` | Ajoute un client. Corps JSON : `{"id": 3, "name": "...", "email": "...", "address": "...", "phoneNumber": "..."}`. |
| `PUT` | `/clients/{id}` | Remplace les informations d'un client. L'identifiant présent dans le corps est remplacé par `{id}`. |
| `DELETE` | `/clients/{id}` | Supprime un client. |

### InventoryManagementMS, port 8083

| Méthode | Route | Description |
| --- | --- | --- |
| `GET` | `/stocks` | Liste tous les produits en stock. |
| `GET` | `/stocks/{id}` | Retourne un produit par son identifiant. |
| `GET` | `/stocks/{id}/available/{quantity}` | Indique si la quantité demandée est disponible (`true` ou `false`). |
| `POST` | `/stocks` | Ajoute un produit. Corps JSON : `{"id": 106, "name": "...", "quantity": 10, "price": 12.5}`. |
| `PUT` | `/stocks/{id}` | Remplace les informations d'un produit. |
| `PUT` | `/stocks/{id}/{num}` | Ajoute `num` unités au stock. `num` peut être négatif. |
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
| `PUT` | `/orders/{id}` | Remplace une commande. |
| `DELETE` | `/orders/{id}` | Supprime une commande et ses articles associés. |

Les statuts disponibles pour une commande sont : `PAID`, `PENDING_STOCK`, `VALIDATED`, `SENT` et `RECEIVED`.

### EcommerceOrchestratorMS, port 8080

| Méthode | Route | Description |
| --- | --- | --- |
| `POST` | `/checkout` | Vérifie le client et le stock, calcule le prix total, crée la commande et ses articles, puis décrémente le stock lorsque tout est disponible. |
| `GET` | `/orders/{id}/details` | Retourne tous les détails d'une commande, du client de la commande et des articles. |

Corps JSON attendu pour `/checkout` :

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

Le prix et le statut de la commande sont recalculés par l'orchestrateur. Une commande est créée avec le statut `VALIDATED` si tous les produits sont disponibles, sinon avec `PENDING_STOCK`.
