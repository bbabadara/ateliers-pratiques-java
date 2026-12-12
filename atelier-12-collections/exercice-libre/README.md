# Exercice libre — Panier d'achat avec HashMap

## Énoncé

Concevez un programme de panier d'achat utilisant une `HashMap`, sans squelette fourni.

### Classe `Article`

**Attributs** (`private`) :
- `String nom`
- `double prixUnitaire`

**Constructeur** : `(String nom, double prixUnitaire)`

**Getters** : `getNom()`, `getPrixUnitaire()`

### Classe de test `Main`

Le programme doit gérer un panier représenté par une `HashMap<Article, Integer>` où la clé est l'article et la valeur est la quantité.

Fonctionnalités :
1. Ajouter un article au panier (si l'article existe déjà, augmenter la quantité).
2. Afficher le contenu du panier (article, quantité, sous-total).
3. Calculer et afficher le total du panier.
4. Vider le panier.

Utilisez une boucle `while` avec un menu texte (1. Ajouter, 2. Afficher, 3. Total, 4. Vider, 5. Quitter).

## Contraintes

- Aucun fichier n'est fourni : vous créez `Article.java` et `Main.java` vous-même.
- Utilisez `HashMap<Article, Integer>`.
- Pour utiliser un objet comme clé dans une `HashMap`, il est recommandé d'implémenter `equals()` et `hashCode()` dans `Article` (basés sur le nom).

## Exemple de sortie attendue

```
=== PANIER D'ACHAT ===
1. Ajouter un article
2. Afficher le panier
3. Afficher le total
4. Vider le panier
5. Quitter
Votre choix : 1
Nom de l'article : Pomme
Prix unitaire : 0.50
Quantité : 3
Ajouté avec succès.

Votre choix : 1
Nom de l'article : Pomme
Prix unitaire : 0.50
Quantité : 2
Ajouté avec succès.

Votre choix : 2
=== PANIER ===
Pomme x 5 = 2.50 €

Votre choix : 3
Total : 2.50 €

Votre choix : 5
=== FIN ===
```

Bonne chance !