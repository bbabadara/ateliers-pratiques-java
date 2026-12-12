# Exercice guidé — Bienvenue personnalisé

## Énoncé

Écrivez un programme Java qui :

1. Affiche `=== BIENVENUE ===` ;
2. Demande le prénom de l'utilisateur ;
3. Demande le nom de l'utilisateur ;
4. Affiche un message de bienvenue personnalisé : `Bonjour [Prénom] [Nom], bienvenue dans votre premier programme Java !` ;
5. Affiche `=== FIN ===`.

## Utilisation de Scanner

Pour lire du texte saisi au clavier, utilisez la classe `java.util.Scanner` :

```java
import java.util.Scanner;

Scanner sc = new Scanner(System.in);
System.out.print("Votre prénom : ");
String prenom = sc.nextLine();
```

> **Important** : `sc.nextLine()` lit une ligne entière (y compris les espaces).

## Squelette à compléter

Ouvrez le fichier `Main.java` et remplacez chaque `// TODO` par le code approprié.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // TODO 1 : Créer un objet Scanner pour lire System.in

        // TODO 2 : Afficher "=== BIENVENUE ==="

        // TODO 3 : Afficher "Votre prénom : " (sans retour à la ligne, utiliser print)

        // TODO 4 : Lire le prénom avec sc.nextLine() et le stocker dans une variable

        // TODO 5 : Afficher "Votre nom : " (sans retour à la ligne)

        // TODO 6 : Lire le nom avec sc.nextLine()

        // TODO 7 : Afficher le message de bienvenue personnalisé

        // TODO 8 : Afficher "=== FIN ==="

        // TODO 9 : Fermer le scanner avec sc.close()
    }
}
```

## Compilation et test

```bash
javac Main.java
java Main
```

Exemple d'exécution attendue :

```
=== BIENVENUE ===
Votre prénom : Marie
Votre nom : Curie
Bonjour Marie Curie, bienvenue dans votre premier programme Java !
=== FIN ===
```

---