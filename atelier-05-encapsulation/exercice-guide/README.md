# Exercice guidé — Livre encapsulé

## Énoncé

Écrivez une classe `Livre` avec encapsulation complète et validation, puis testez-la dans une classe `Main`.

### Attributs privés
- `private String titre`
- `private String auteur`
- `private double prix`
- `private int anneeParution`

### Constructeur
Un constructeur paramétré `(String titre, String auteur, double prix, int anneeParution)` qui utilise les setters pour valider les données.

### Getters et setters

| Attribut | Getter | Setter | Règles de validation dans le setter |
|----------|--------|--------|-------------------------------------|
| `titre` | `getTitre()` | `setTitre(String)` | Si null ou vide, mettre "Titre inconnu" |
| `auteur` | `getAuteur()` | `setAuteur(String)` | Si null ou vide, mettre "Auteur inconnu" |
| `prix` | `getPrix()` | `setPrix(double)` | Si négatif, mettre 0 |
| `anneeParution` | `getAnneeParution()` | `setAnneeParution(int)` | Si < 1000 ou > 2100, mettre 2000 |

### Méthode supplémentaire
- `public void afficherInfos()` : affiche toutes les informations du livre.

## Squelette de Livre.java

```java
public class Livre {
    private String titre;
    private String auteur;
    private double prix;
    private int anneeParution;

    // TODO 1 : Constructeur paramétré utilisant les setters

    // TODO 2 : Getter et setter pour titre (avec validation)

    // TODO 3 : Getter et setter pour auteur (avec validation)

    // TODO 4 : Getter et setter pour prix (prix >= 0, sinon 0)

    // TODO 5 : Getter et setter pour anneeParution (entre 1000 et 2100, sinon 2000)

    // TODO 6 : Méthode afficherInfos()
}
```

## Squelette de Main.java

```java
public class Main {
    public static void main(String[] args) {
        // TODO 1 : Créer un livre avec des valeurs valides

        // TODO 2 : Afficher les infos

        // TODO 3 : Tenter de modifier le prix avec une valeur négative (doit être rejeté)

        // TODO 4 : Tenter de modifier l'année avec une valeur aberrante (ex: 500)

        // TODO 5 : Afficher les infos à nouveau pour vérifier que les valeurs aberrantes n'ont pas été enregistrées
    }
}
```

## Compilation et test

```bash
javac Livre.java Main.java
java Main
```

Exemple de sortie attendue :

```
=== LIVRE ===
Titre : 1984
Auteur : George Orwell
Prix : 12.50 €
Année : 1949

Tentative de définition d'un prix négatif : rejetée.
Tentative de définition d'une année aberrante : rejetée.

=== LIVRE (après tentatives) ===
Titre : 1984
Auteur : George Orwell
Prix : 12.50 €
Année : 1949
```

---