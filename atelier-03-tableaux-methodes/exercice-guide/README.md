# Exercice guidé — Statistiques de notes

## Énoncé

Écrivez un programme Java qui manipule un tableau de notes d'élèves.

Le programme doit :

1. Déclarer et initialiser un tableau `int[] notes` avec les valeurs suivantes : `{12, 15, 8, 19, 11, 14, 7}` ;
2. Afficher toutes les notes, une par ligne ;
3. Calculer et afficher la moyenne de la classe (avec une méthode) ;
4. Trouver et afficher la note la plus élevée (avec une méthode) ;
5. Trouver et afficher la note la plus basse (avec une méthode) ;
6. Compter et afficher combien d'élèves ont une note supérieure ou égale à 10 (avec une méthode) ;
7. Afficher `=== FIN ===`.

## Méthodes à implémenter

Vous devez écrire ces quatre méthodes statiques :

```java
public static double calculerMoyenne(int[] notes)
public static int trouverMaximum(int[] notes)
public static int trouverMinimum(int[] notes)
public static int compterAuDessusOuEgal(int[] notes, int seuil)
```

## Squelette à compléter

Ouvrez `Main.java` et remplacez les `// TODO`.

```java
public class Main {
    public static void main(String[] args) {
        // TODO 1 : Déclarer et initialiser le tableau notes avec {12, 15, 8, 19, 11, 14, 7}

        // TODO 2 : Afficher "=== STATISTIQUES DE NOTES ==="

        // TODO 3 : Afficher toutes les notes avec une boucle for-each

        // TODO 4 : Appeler calculerMoyenne(notes) et afficher le résultat

        // TODO 5 : Appeler trouverMaximum(notes) et afficher le résultat

        // TODO 6 : Appeler trouverMinimum(notes) et afficher le résultat

        // TODO 7 : Appeler compterAuDessusOuEgal(notes, 10) et afficher le résultat

        // TODO 8 : Afficher "=== FIN ==="
    }

    // TODO 9 : Écrire la méthode calculerMoyenne

    // TODO 10 : Écrire la méthode trouverMaximum

    // TODO 11 : Écrire la méthode trouverMinimum

    // TODO 12 : Écrire la méthode compterAuDessusOuEgal
}
```

## Compilation et test

```bash
javac Main.java
java Main
```

Exemple de sortie attendue :

```
=== STATISTIQUES DE NOTES ===
12
15
8
19
11
14
7
Moyenne de la classe : 12.285714285714286
Note maximale : 19
Note minimale : 7
Nombre d'élèves avec une note >= 10 : 5
=== FIN ===
```

---