# Exercice guidé — Table de multiplication

## Énoncé

Écrivez un programme Java qui affiche la table de multiplication d'un nombre choisi par l'utilisateur.

Le programme doit :

1. Afficher `=== TABLE DE MULTIPLICATION ===` ;
2. Demander un nombre entier à l'utilisateur ;
3. Afficher la table de multiplication de ce nombre de 1 à 10, sous la forme :
   ```
   5 x 1 = 5
   5 x 2 = 10
   ...
   5 x 10 = 50
   ```
4. Calculer et afficher la **somme de tous les résultats** de la table ;
5. Afficher `=== FIN ===`.

## Contraintes

- Utilisez une boucle `for` pour parcourir les multiplicateurs de 1 à 10.
- Utilisez une variable pour accumuler la somme.

## Squelette à compléter

Ouvrez `Main.java` et remplacez les `// TODO`.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // TODO 1 : Créer un Scanner sur System.in

        // TODO 2 : Afficher le titre "=== TABLE DE MULTIPLICATION ==="

        // TODO 3 : Demander et lire le nombre entier (sc.nextInt())

        // TODO 4 : Déclarer une variable int pour la somme, initialisée à 0

        // TODO 5 : Boucle for de 1 à 10 (inclus)
        //          À l'intérieur :
        //          - calculer le produit
        //          - afficher "n x i = produit"
        //          - ajouter le produit à la somme

        // TODO 6 : Afficher la somme totale

        // TODO 7 : Afficher "=== FIN ==="

        // TODO 8 : Fermer le scanner
    }
}
```

## Compilation et test

```bash
javac Main.java
java Main
```

Exemple d'exécution :

```
=== TABLE DE MULTIPLICATION ===
Entrez un nombre : 7
7 x 1 = 7
7 x 2 = 14
7 x 3 = 21
7 x 4 = 28
7 x 5 = 35
7 x 6 = 42
7 x 7 = 49
7 x 8 = 56
7 x 9 = 63
7 x 10 = 70
Somme des résultats : 385
=== FIN ===
```

---