# Atelier 11 — Exceptions

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Comprendre la différence entre une exception et une erreur ;
2. Utiliser `try / catch / finally` pour gérer les exceptions ;
3. Lever une exception avec `throw` et déclarer des exceptions avec `throws` ;
4. Différencier exceptions vérifiées (checked) et non vérifiées (unchecked) ;
5. Créer sa propre exception métier personnalisée.

---

## 1. Qu'est-ce qu'une exception ?

Une exception est un événement qui perturbe le flux normal d'exécution d'un programme. En Java, tout hérite de `Throwable` :

```
Throwable
├── Error        (problèmes graves JVM, on ne les attrape pas)
└── Exception
    ├── RuntimeException (unchecked : NullPointerException, ArithmeticException...)
    └── Exceptions vérifiées (IOException, SQLException...)
```

---

## 2. `try / catch / finally`

```java
try {
    // code susceptible de lancer une exception
    int resultat = 10 / 0;
} catch (ArithmeticException e) {
    // code exécuté si l'exception correspondante se produit
    System.out.println("Erreur : division par zéro !");
} finally {
    // toujours exécuté, qu'il y ait eu une exception ou non
    System.out.println("Nettoyage terminé.");
}
```

- `try` : protège le code à risque.
- `catch` : attrape un type d'exception précis. Vous pouvez avoir plusieurs `catch` pour différents types.
- `finally` : optionnel, toujours exécuté (fermeture de ressources, nettoyage).

---

## 3. Exceptions non vérifiées (unchecked)

Ce sont des sous-classes de `RuntimeException`. Le compilateur ne vous oblige pas à les attraper ni à les déclarer.

Exemples :
- `NullPointerException`
- `ArithmeticException`
- `ArrayIndexOutOfBoundsException`
- `IllegalArgumentException`

```java
int[] tab = {1, 2};
System.out.println(tab[5]); // ArrayIndexOutOfBoundsException (non attrapée, le programme plante)
```

---

## 4. Exceptions vérifiées (checked)

Ce sont des exceptions qui héritent de `Exception` mais **pas** de `RuntimeException`. Le compilateur vous oblige à les gérer (`try/catch`) ou à les déclarer (`throws`).

Exemples :
- `IOException`
- `SQLException`
- `FileNotFoundException`

---

## 5. `throw` et `throws`

### `throw` : lever une exception

```java
public void verifierAge(int age) {
    if (age < 0) {
        throw new IllegalArgumentException("L'âge ne peut pas être négatif.");
    }
}
```

### `throws` : déclarer qu'une méthode peut lancer une exception

```java
public void lireFichier(String nom) throws IOException {
    // code qui lit un fichier
}
```

Si une méthode lance une exception vérifiée et ne l'attrape pas, elle doit l'ajouter dans sa signature avec `throws`.

---

## 6. Créer sa propre exception métier

```java
public class SoldeInsuffisantException extends Exception {
    public SoldeInsuffisantException(String message) {
        super(message);
    }
}
```

Utilisation :

```java
public void retirer(double montant) throws SoldeInsuffisantException {
    if (montant > solde) {
        throw new SoldeInsuffisantException("Solde insuffisant pour retirer " + montant + " €.");
    }
    solde -= montant;
}
```

---

## 7. Exemple complet : gestion de compte bancaire

```java
public class SoldeInsuffisantException extends Exception {
    public SoldeInsuffisantException(String message) {
        super(message);
    }
}

public class CompteBancaire {
    private double solde;

    public CompteBancaire(double soldeInitial) {
        this.solde = soldeInitial;
    }

    public void retirer(double montant) throws SoldeInsuffisantException {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être positif.");
        }
        if (montant > solde) {
            throw new SoldeInsuffisantException("Solde insuffisant : " + solde + " € disponible, " + montant + " € demandés.");
        }
        solde -= montant;
        System.out.println("Retrait de " + montant + " € effectué. Nouveau solde : " + solde + " €.");
    }

    public double getSolde() {
        return solde;
    }
}

public class TestExceptions {
    public static void main(String[] args) {
        CompteBancaire compte = new CompteBancaire(100.0);

        try {
            compte.retirer(30.0);
            compte.retirer(100.0); // va lever SoldeInsuffisantException
        } catch (SoldeInsuffisantException e) {
            System.out.println("Erreur métier : " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur d'argument : " + e.getMessage());
        } finally {
            System.out.println("Opération terminée.");
        }
    }
}
```

---

## 8. Bonnes pratiques

- Ne attrapez pas `Exception` ou `Throwable` de manière trop large sans raison.
- Utilisez `finally` ou le **try-with-resources** pour fermer les ressources (fichiers, connexions).
- Ne mangez pas les exceptions silencieusement (un `catch` vide est dangereux).
- Créez des exceptions métier spécifiques pour votre domaine.

---

## 9. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Validation d'âge avec exception personnalisée `AgeInvalideException`.

### Exercice libre

Voir le dossier `exercice-libre/`. Division avec gestion de `ArithmeticException` et `InputMismatchException`.

---