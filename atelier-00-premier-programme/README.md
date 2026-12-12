# Atelier 00 — Premier programme en Java

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Installer et vérifier le **JDK 21+** ;
2. Écrire une première classe Java avec une méthode `main` ;
3. Compiler et exécuter un programme Java avec `javac` et `java` ;
4. Déclarer et utiliser des variables de types primitifs (`int`, `double`, `boolean`, `char`) et `String` ;
5. Afficher du texte à l'écran avec `System.out.println`.

---

## 1. Vérifier l'installation de Java

Ouvrez un terminal et tapez :

```bash
java -version
javac -version
```

Vous devez voir une version **21 ou supérieure** pour les deux commandes.  
Si ce n'est pas le cas, installez le JDK 21 (Oracle JDK, OpenJDK, ou via SDKMAN).

---

## 2. Anatomie d'un programme Java

Voici le programme le plus simple possible :

```java
public class MonPremierProgramme {
    public static void main(String[] args) {
        System.out.println("Bonjour le monde !");
    }
}
```

### Explication ligne par ligne

| Élément | Rôle |
|---------|------|
| `public class MonPremierProgramme` | Déclare une classe publique. Le nom du fichier doit être `MonPremierProgramme.java`. |
| `public static void main(String[] args)` | Point d'entrée du programme. C'est ici que l'exécution commence. |
| `System.out.println(...)` | Affiche un texte suivi d'un retour à la ligne dans la console. |

### Règles importantes

- Le fichier source doit porter le **même nom** que la classe publique (avec l'extension `.java`).
- Java est sensible à la casse (`Main` ≠ `main`).
- Chaque instruction se termine par un point-virgule `;`.
- Les blocs de code sont délimités par des accolades `{ }`.

---

## 3. Compiler et exécuter

Dans le dossier contenant le fichier `MonPremierProgramme.java` :

```bash
# 1. Compilation : transforme le .java en .bytecode (.class)
javac MonPremierProgramme.java

# 2. Exécution : lance la JVM sur la classe (sans l'extension .class)
java MonPremierProgramme
```

Résultat attendu :

```
Bonjour le monde !
```

---

## 4. Les variables et les types primitifs

Java est un langage **fortement typé** : chaque variable a un type qui ne change pas.

### Types primitifs couramment utilisés

| Type | Taille | Valeurs possibles | Exemple |
|------|--------|-------------------|---------|
| `int` | 32 bits | Entiers entiers | `int age = 25;` |
| `double` | 64 bits | Nombres à virgule flottante | `double prix = 19.99;` |
| `boolean` | 1 bit | `true` ou `false` | `boolean estMajeur = true;` |
| `char` | 16 bits | Un caractère Unicode | `char initiale = 'A';` |

### Le type `String` (chaîne de caractères)

`String` n'est **pas** un type primitif, c'est une classe. On l'utilise pour manipuler du texte :

```java
String nom = "Alice";
String message = "Bonjour " + nom;
```

---

## 5. Exemple complet : informations personnelles

```java
public class InfosPersonnelles {
    public static void main(String[] args) {
        // Déclaration et initialisation de variables
        String nom = "Dupont";
        String prenom = "Jean";
        int age = 30;
        double taille = 1.75;
        boolean estEtudiant = false;
        char initiale = prenom.charAt(0);

        // Affichage concaténé
        System.out.println("Nom : " + nom);
        System.out.println("Prénom : " + prenom);
        System.out.println("Âge : " + age + " ans");
        System.out.println("Taille : " + taille + " m");
        System.out.println("Étudiant : " + estEtudiant);
        System.out.println("Initiale du prénom : " + initiale);
    }
}
```

---

## 6. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Vous y trouverez un énoncé pas à pas et un squelette de code à compléter.

### Exercice libre

Voir le dossier `exercice-libre/`. Énoncé autonome, sans guide, pour pratiquer en solo.

---