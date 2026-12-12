# Exercice guidé — Classe Produit

## Énoncé

Créez une classe `Produit` représentant un article en magasin, puis testez-la dans une classe `Main`.

La classe `Produit` doit contenir :

### Attributs
- `String nom` : nom du produit
- `double prix` : prix unitaire
- `int quantite` : quantité en stock

### Constructeurs
1. Un constructeur par défaut (sans argument) qui initialise `quantite` à 0.
2. Un constructeur paramétré avec `(String nom, double prix, int quantite)`.

### Méthodes
1. `public void afficherInfos()` : affiche le nom, le prix et la quantité.
2. `public double calculerValeurTotale()` : retourne `prix * quantite`.
3. `public void ajouterStock(int quantiteAjoutee)` : ajoute la quantité donnée au stock actuel.

## Squelette de la classe Produit

Ouvrez `Produit.java` et remplacez les `// TODO`.

```java
public class Produit {
    String nom;
    double prix;
    int quantite;

    // TODO 1 : Constructeur par défaut (quantite = 0)

    // TODO 2 : Constructeur paramétré (String nom, double prix, int quantite)

    // TODO 3 : Méthode afficherInfos()

    // TODO 4 : Méthode calculerValeurTotale() -> retourne double

    // TODO 5 : Méthode ajouterStock(int quantiteAjoutee)
}
```

## Squelette de la classe Main

Ouvrez `Main.java` et remplacez les `// TODO`.

```java
public class Main {
    public static void main(String[] args) {
        // TODO 1 : Créer un produit p1 avec le constructeur par défaut
        // TODO 2 : Remplir ses attributs directement (nom, prix, quantite)

        // TODO 3 : Créer un produit p2 avec le constructeur paramétré
        //          Exemple : "Ordinateur", 999.99, 5

        // TODO 4 : Appeler afficherInfos() sur p1 et p2

        // TODO 5 : Appeler calculerValeurTotale() sur p2 et afficher le résultat

        // TODO 6 : Appeler ajouterStock(3) sur p2, puis ré-afficher infos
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
=== PRODUIT 1 (par défaut) ===
Nom : null, Prix : 0.0, Quantité : 0

=== PRODUIT 2 (paramétré) ===
Nom : Ordinateur, Prix : 999.99, Quantité : 5
Valeur totale du stock : 4999.95

Ajout de 3 unités...
Nom : Ordinateur, Prix : 999.99, Quantité : 8
Valeur totale du stock : 7999.92
```

---