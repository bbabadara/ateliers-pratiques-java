# Exercice guidé — Convertisseur de température

## Énoncé

Écrivez un programme Java qui convertit une température entre Celsius et Fahrenheit.

Le programme doit :

1. Afficher `=== CONVERTISSEUR DE TEMPÉRATURE ===` ;
2. Demander à l'utilisateur de choisir le sens de conversion :
   - `1` : Celsius → Fahrenheit
   - `2` : Fahrenheit → Celsius
3. Lire le choix (un entier `1` ou `2`) ;
4. Demander la valeur de la température (nombre décimal) ;
5. Appliquer la formule appropriée :
   - Celsius → Fahrenheit : `F = C × 9/5 + 32`
   - Fahrenheit → Celsius : `C = (F - 32) × 5/9`
6. Afficher le résultat avec 2 décimales (utilisez `System.out.printf("%.2f", valeur)`) ;
7. Afficher `=== FIN ===`.

## Formules

- `F = C * 9.0 / 5.0 + 32`
- `C = (F - 32) * 5.0 / 9.0`

> Attention à utiliser `9.0` et `5.0` (avec virgule) pour forcer une division décimale, sinon vous obtiendrez une division entière.

## Squelette à compléter

Ouvrez `Main.java` et remplacez les `// TODO`.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // TODO 1 : Créer un Scanner sur System.in

        // TODO 2 : Afficher le titre "=== CONVERTISSEUR DE TEMPÉRATURE ==="

        // TODO 3 : Afficher le menu (1: Celsius→Fahrenheit, 2: Fahrenheit→Celsius)

        // TODO 4 : Lire le choix avec sc.nextInt()

        // TODO 5 : Consommer le retour à la ligne résiduel (sc.nextLine())

        // TODO 6 : Déclarer une variable double pour stocker la température

        // TODO 7 : Selon le choix, demander la valeur, calculer et stocker dans resultat

        // TODO 8 : Afficher le résultat avec printf("%.2f", resultat)

        // TODO 9 : Afficher "=== FIN ==="

        // TODO 10 : Fermer le scanner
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
=== CONVERTISSEUR DE TEMPÉRATURE ===
Choisissez la conversion :
1 - Celsius vers Fahrenheit
2 - Fahrenheit vers Celsius
Votre choix : 1
Entrez la température en Celsius : 100
Résultat : 212.00 °F
=== FIN ===
```

---