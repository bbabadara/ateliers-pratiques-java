# Exercice guidé — Validation d'âge avec exception personnalisée

## Énoncé

Créez une exception personnalisée et utilisez-la dans un programme qui valide l'âge d'un utilisateur.

### 1. Exception personnalisée : `AgeInvalideException`

Créez une classe `AgeInvalideException` qui hérite de `Exception` et prend un message en paramètre.

### 2. Classe `Utilisateur`

**Attribut** (`private`) :
- `int age`

**Méthode** :
- `public void setAge(int age) throws AgeInvalideException`
  - Si `age < 0` ou `age > 120`, lever `AgeInvalideException` avec un message descriptif.
  - Sinon, affecter l'âge.

**Getter** :
- `public int getAge()`

### 3. Classe de test `Main`

1. Demandez l'âge à l'utilisateur avec `Scanner`.
2. Tentez de le définir via `setAge()`.
3. Attrapez `AgeInvalideException` et affichez le message d'erreur.
4. Dans un bloc `finally`, affichez `Programme terminé.`
5. Si l'âge est valide, affichez `Âge enregistré : X ans`.

## Squelette de `AgeInvalideException.java`

```java
public class AgeInvalideException extends Exception {
    // TODO : Constructeur prenant un String message et appelant super(message)
}
```

## Squelette de `Utilisateur.java`

```java
public class Utilisateur {
    private int age;

    // TODO : Getter getAge()

    // TODO : Setter setAge(int age) throws AgeInvalideException
}
```

## Squelette de `Main.java`

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // TODO 1 : Créer un Scanner

        // TODO 2 : Demander l'âge à l'utilisateur

        // TODO 3 : Créer un Utilisateur

        // TODO 4 : try/catch/finally
        //          try {
        //              utilisateur.setAge(age);
        //              System.out.println("Âge enregistré : " + utilisateur.getAge() + " ans");
        //          } catch (AgeInvalideException e) {
        //              System.out.println("Erreur : " + e.getMessage());
        //          } finally {
        //              System.out.println("Programme terminé.");
        //          }

        // TODO 5 : Fermer le scanner
    }
}
```

## Compilation et test

```bash
javac AgeInvalideException.java Utilisateur.java Main.java
java Main
```

Exemples d'exécution :

```
Entrez votre âge : 25
Âge enregistré : 25 ans
Programme terminé.
```

```
Entrez votre âge : -5
Erreur : L'âge doit être compris entre 0 et 120.
Programme terminé.
```

---