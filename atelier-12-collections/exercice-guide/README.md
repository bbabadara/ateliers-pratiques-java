# Exercice guidé — Gestion de produits avec ArrayList

## Énoncé

Créez un programme qui gère une liste de produits avec une `ArrayList`.

### Classe `Produit`

**Attributs** (`private`) :
- `String nom`
- `double prix`

**Constructeur** : `(String nom, double prix)`

**Getters** : `getNom()`, `getPrix()`

**`toString()`** : retourne `nom + " - " + prix + " €"`

### Classe de test `Main`

Le programme doit :

1. Créer une `ArrayList<Produit>`.
2. Ajouter au moins 4 produits (saisis en dur ou via `Scanner`).
3. Afficher tous les produits avec une boucle `for-each`.
4. Rechercher un produit par nom (saisi par l'utilisateur) et afficher son prix s'il est trouvé, sinon `Produit non trouvé`.
5. Supprimer un produit par nom (saisi par l'utilisateur) et afficher `Produit supprimé` ou `Produit non trouvé`.
6. Afficher la liste finale après suppression.

## Squelette de `Produit.java`

```java
public class Produit {
    private String nom;
    private double prix;

    // TODO : Constructeur, getters, toString()
}
```

## Squelette de `Main.java`

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // TODO 1 : Créer un Scanner

        // TODO 2 : Créer une ArrayList<Produit> et ajouter 4 produits

        // TODO 3 : Afficher tous les produits (for-each)

        // TODO 4 : Rechercher un produit par nom

        // TODO 5 : Supprimer un produit par nom

        // TODO 6 : Afficher la liste finale

        // TODO 7 : Fermer le scanner
    }
}
```

## Compilation et test

```bash
javac Produit.java Main.java
java Main
```

Exemple de sortie attendue :

```
=== LISTE DES PRODUITS ===
1. Stylo - 1.50 €
2. Cahier - 3.20 €
3. Ordinateur - 999.99 €
4. Souris - 15.00 €

Rechercher un produit : Cahier
Prix : 3.20 €

Supprimer un produit : Souris
Produit supprimé.

=== LISTE FINALE ===
1. Stylo - 1.50 €
2. Cahier - 3.20 €
3. Ordinateur - 999.99 €
```

---