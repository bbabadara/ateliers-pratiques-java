# Exercice libre — API REST Commandes

## Énoncé

Concevez, sans squelette fourni, une API REST complète pour gérer des commandes et des articles.

## Ressources attendues

1. `POST /api/commandes` — créer une commande (avec liste d'articles et quantités).
2. `GET /api/commandes` — lister toutes les commandes.
3. `GET /api/commandes/{id}` — récupérer une commande par ID.
4. `PUT /api/commandes/{id}` — mettre à jour une commande.
5. `DELETE /api/commandes/{id}` — supprimer une commande.
6. `GET /api/commandes/{id}/total` — calculer et retourner le montant total de la commande.
7. `GET /api/commandes/recherche?client=...` — filtrer les commandes par nom de client.

## Modèle suggéré

- `Commande` : id, client (nom), date, liste d'articles (`List<Article>`)
- `Article` : id, nom, prixUnitaire, quantite

## Contraintes

- Aucun fichier n'est fourni : créez le projet Maven, `pom.xml`, les modèles et le contrôleur vous-même.
- Retournez des codes HTTP appropriés (200, 201, 204, 404).
- Utilisez `ResponseEntity` pour les réponses avec codes personnalisés.
- Stockez les données en mémoire (`Map` ou `List`).
- JDK 21 + Spring Boot 3.x.

## Lancement

```bash
mvn spring-boot:run
```

Testez avec `curl` ou Postman.

Bonne chance !