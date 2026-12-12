# Atelier 02 — Structures de contrôle

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Utiliser les instructions conditionnelles `if / else if / else` ;
2. Utiliser l'instruction `switch` ;
3. Écrire des boucles `for`, `while` et `do-while` ;
4. Utiliser `break` et `continue` pour contrôler le flux d'une boucle ;
5. Imbriquer des conditions et des boucles.

---

## 1. Instruction conditionnelle `if / else if / else`

```java
int age = 20;

if (age < 18) {
    System.out.println("Mineur");
} else if (age < 65) {
    System.out.println("Adulte");
} else {
    System.out.println("Senior");
}
```

### Règles

- Seule la première condition vraie est exécutée.
- Si aucune condition n'est vraie, le bloc `else` (s'il existe) est exécuté.
- Les accolades `{ }` sont obligatoires si le bloc contient plusieurs instructions, mais recommandées même pour une seule instruction pour la lisibilité.

---

## 2. Instruction `switch`

Le `switch` compare une variable entière, `String` ou énumérée contre plusieurs valeurs constantes.

```java
int jour = 3;

switch (jour) {
    case 1:
        System.out.println("Lundi");
        break;
    case 2:
        System.out.println("Mardi");
        break;
    case 3:
        System.out.println("Mercredi");
        break;
    default:
        System.out.println("Jour inconnu");
        break;
}
```

### Règles importantes

- `break` sort du `switch`. Sans `break`, l'exécution "glisse" vers le cas suivant (**fall-through**).
- `default` est optionnel et correspond au cas "autre".
- Depuis Java 7, on peut utiliser `switch` sur des `String`.

---

## 3. Boucle `for`

Idéale quand on connaît le nombre d'itérations à l'avance.

```java
// Afficher les nombres de 1 à 5
for (int i = 1; i <= 5; i++) {
    System.out.println("Numéro : " + i);
}
```

Syntaxe générale :

```java
for (initialisation; condition; incrémentation) {
    // corps de la boucle
}
```

### Boucle `for-each`

Pour parcourir un tableau ou une collection :

```java
String[] noms = {"Alice", "Bob", "Charlie"};
for (String nom : noms) {
    System.out.println(nom);
}
```

---

## 4. Boucle `while`

Tant qu'une condition est vraie, on répète le bloc. Utile quand on ne connaît pas le nombre d'itérations.

```java
int compteur = 0;
while (compteur < 5) {
    System.out.println("Compteur : " + compteur);
    compteur++;
}
```

---

## 5. Boucle `do-while`

Identique à `while`, mais le corps s'exécute **au moins une fois** car la condition est testée à la fin.

```java
int saisie;
do {
    System.out.print("Entrez un nombre positif : ");
    saisie = sc.nextInt();
} while (saisie < 0);
```

---

## 6. `break` et `continue`

- `break` : sort immédiatement de la boucle (ou du `switch`) ;
- `continue` : saute le reste de l'itération actuelle et passe à la suivante.

```java
for (int i = 1; i <= 10; i++) {
    if (i == 5) {
        continue; // saute l'affichage du 5
    }
    if (i == 8) {
        break;    // s'arrête complètement à 8
    }
    System.out.println(i);
}
// Affiche : 1 2 3 4 6 7
```

---

## 7. Exemple complet : jeu du nombre mystère

```java
import java.util.Scanner;
import java.util.Random;

public class NombreMystere {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int nombreSecret = rand.nextInt(100) + 1; // nombre entre 1 et 100
        int proposition;
        int essais = 0;

        System.out.println("=== JEU DU NOMBRE MYSTÈRE ===");
        System.out.println("J'ai choisi un nombre entre 1 et 100. À vous de le deviner !");

        do {
            System.out.print("Votre proposition : ");
            proposition = sc.nextInt();
            essais++;

            if (proposition < nombreSecret) {
                System.out.println("C'est plus grand !");
            } else if (proposition > nombreSecret) {
                System.out.println("C'est plus petit !");
            } else {
                System.out.println("Gagné en " + essais + " essais !");
            }
        } while (proposition != nombreSecret);

        sc.close();
    }
}
```

---

## 8. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Table de multiplication et boucle `for`.

### Exercice libre

Voir le dossier `exercice-libre/`. Suite de Fibonacci et calcul de factoriel avec boucles.

---