# Atelier 01 — Opérateurs et saisie clavier

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Utiliser `Scanner` pour lire différents types de données depuis le clavier ;
2. Manipuler les opérateurs arithmétiques (`+`, `-`, `*`, `/`, `%`) ;
3. Utiliser les opérateurs de comparaison (`==`, `!=`, `<`, `>`, `<=`, `>=`) ;
4. Utiliser les opérateurs logiques (`&&`, `||`, `!`) ;
5. Comprendre la priorité des opérateurs et utiliser des parenthèses ;
6. Effectuer des casts (conversions) entre types numériques.

---

## 1. Lire plusieurs types avec Scanner

```java
import java.util.Scanner;

Scanner sc = new Scanner(System.in);

System.out.print("Entrez un entier : ");
int entier = sc.nextInt();

System.out.print("Entrez un nombre décimal : ");
double decimal = sc.nextDouble();

System.out.print("Entrez un texte : ");
String texte = sc.nextLine(); // Attention : lire la ligne restante après nextInt/nextDouble

sc.close();
```

### ⚠️ Piège classique : `nextLine()` après `nextInt()`

Après un `sc.nextInt()`, le curseur reste à la fin du nombre (le saut de ligne n'est pas consommé). Un `sc.nextLine()` suivant lira une chaîne vide.

**Solution :** ajouter un `sc.nextLine()` "vide" pour consommer le saut de ligne avant de lire du texte :

```java
int age = sc.nextInt();
sc.nextLine(); // consomme le saut de ligne résiduel
String nom = sc.nextLine(); // lit vraiment le nom
```

---

## 2. Opérateurs arithmétiques

| Opérateur | Nom | Exemple | Résultat |
|-----------|-----|---------|----------|
| `+` | Addition | `5 + 3` | `8` |
| `-` | Soustraction | `10 - 4` | `6` |
| `*` | Multiplication | `6 * 7` | `42` |
| `/` | Division | `10 / 3` | `3` (division entière si les deux opérandes sont des `int`) |
| `%` | Modulo (reste) | `10 % 3` | `1` |

### Division entière vs division décimale

```java
int a = 10;
int b = 3;
System.out.println(a / b);    // Affiche 3 (division entière)
System.out.println(a / (double) b); // Affiche 3.333... (cast en double)
```

Le **cast** force la conversion d'un type vers un autre :

```java
double resultat = (double) 10 / 3; // 3.3333333333333335
```

---

## 3. Opérateurs de comparaison

Ils retournent toujours un `boolean` (`true` ou `false`).

| Opérateur | Signification | Exemple | Résultat |
|-----------|---------------|---------|----------|
| `==` | Égal à | `5 == 5` | `true` |
| `!=` | Différent de | `5 != 3` | `true` |
| `<` | Strictement inférieur à | `5 < 3` | `false` |
| `>` | Strictement supérieur à | `5 > 3` | `true` |
| `<=` | Inférieur ou égal à | `5 <= 5` | `true` |
| `>=` | Supérieur ou égal à | `5 >= 3` | `true` |

> **Attention** : pour comparer le contenu de deux `String`, utilisez `s1.equals(s2)`, **pas** `s1 == s2` (qui compare les références).

---

## 4. Opérateurs logiques

| Opérateur | Nom | Exemple | Résultat |
|-----------|-----|---------|----------|
| `&&` | ET logique | `true && false` | `false` |
| `\|\|` | OU logique | `true \|\| false` | `true` |
| `!` | NON logique | `!true` | `false` |

Exemple : vérifier qu'un âge est compris entre 18 et 65 ans :

```java
boolean estAdulteActif = (age >= 18) && (age <= 65);
```

---

## 5. Priorité des opérateurs

De la plus forte à la plus faible :

1. Parenthèses `()`
2. Unaires `-`, `!`, `++`, `--`
3. Multiplicative `*`, `/`, `%`
4. Additive `+`, `-`
5. Comparaison `<`, `>`, `<=`, `>=`, `==`, `!=`
6. Logique ET `&&`
7. Logique OU `\|\|`
8. Affectation `=`

Quand vous hésitez, ajoutez des parenthèses pour clarifier.

---

## 6. Exemple complet : calcul d'âge et catégorie

```java
import java.util.Scanner;

public class CategorieAge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez votre âge : ");
        int age = sc.nextInt();
        sc.nextLine(); // consomme le retour à la ligne

        System.out.print("Êtes-vous étudiant ? (true/false) : ");
        boolean estEtudiant = sc.nextBoolean();

        String categorie;
        if (age < 12) {
            categorie = "Enfant";
        } else if (age < 18) {
            categorie = "Adolescent";
        } else {
            categorie = "Adulte";
        }

        double prixBase = 10.0;
        double prixFinal;

        if (categorie.equals("Enfant")) {
            prixFinal = prixBase * 0.5; // -50%
        } else if (estEtudiant) {
            prixFinal = prixBase * 0.75; // -25%
        } else {
            prixFinal = prixBase; // plein tarif
        }

        System.out.println("Catégorie : " + categorie);
        System.out.println("Prix à payer : " + prixFinal + " €");

        sc.close();
    }
}
```

---

## 7. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Conversion Celsius ↔ Fahrenheit avec saisie utilisateur.

### Exercice libre

Voir le dossier `exercice-libre/`. Calculatrice avec opérateurs et gestion d'erreurs.

---