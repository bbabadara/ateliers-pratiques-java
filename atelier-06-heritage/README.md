# Atelier 06 — Héritage

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Comprendre le principe d'héritage (`extends`) ;
2. Utiliser le modificateur `protected` ;
3. Appeler le constructeur de la classe parente avec `super` ;
4. Réutiliser du code entre une classe parent et des classes enfants ;
5. Comprendre la relation "est-un" (is-a).

---

## 1. Le principe d'héritage

L'héritage permet à une classe **enfant** (subclasse) de reprendre les attributs et méthodes d'une classe **parente** (superclasse).

```java
public class Employe {
    protected String nom;
    protected double salaire;

    public void travailler() {
        System.out.println(nom + " travaille.");
    }
}

public class Developpeur extends Employe {
    private String langagePrefere;

    public void coder() {
        System.out.println(nom + " code en " + langagePrefere);
    }
}
```

Ici, `Developpeur` hérite de `nom`, `salaire` et `travailler()` d'`Employe`, et ajoute son propre comportement `coder()`.

---

## 2. Le modificateur `protected`

| Modificateur | Classe-même | Même package | Sous-classe (autre package) | Partout |
|--------------|-------------|--------------|-----------------------------|---------|
| `private` | ✅ | ❌ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

`protected` permet aux classes enfants d'accéder aux attributs/méthodes de la parente, tout en les cachant du reste du programme. C'est idéal pour l'héritage.

---

## 3. Le mot-clé `super`

`super` fait référence à la **classe parente**. Il sert principalement à appeler le constructeur de la parente.

```java
public class Employe {
    protected String nom;
    protected double salaire;

    public Employe(String nom, double salaire) {
        this.nom = nom;
        this.salaire = salaire;
    }
}

public class Developpeur extends Employe {
    private String langagePrefere;

    public Developpeur(String nom, double salaire, String langagePrefere) {
        super(nom, salaire); // appelle le constructeur d'Employe
        this.langagePrefere = langagePrefere;
    }
}
```

> **Règle** : si le constructeur de la parente n'a pas d'arguments (constructeur par défaut), l'appel à `super()` est optionnel (Java le met automatiquement). Sinon, il est **obligatoire** et doit être la première instruction du constructeur enfant.

---

## 4. Exemple complet : hiérarchie d'employés

```java
public class Employe {
    protected String nom;
    protected double salaire;

    public Employe(String nom, double salaire) {
        this.nom = nom;
        this.salaire = salaire;
    }

    public void afficherInfos() {
        System.out.println("Nom : " + nom);
        System.out.println("Salaire : " + salaire + " €");
    }

    public double calculerPrime() {
        return salaire * 0.05; // 5% de prime par défaut
    }
}

public class Developpeur extends Employe {
    private String langagePrefere;

    public Developpeur(String nom, double salaire, String langagePrefere) {
        super(nom, salaire);
        this.langagePrefere = langagePrefere;
    }

    @Override
    public double calculerPrime() {
        return salaire * 0.10; // les développeurs ont 10% de prime
    }

    public void coder() {
        System.out.println(nom + " code en " + langagePrefere);
    }
}

public class Manager extends Employe {
    private int equipeTaille;

    public Manager(String nom, double salaire, int equipeTaille) {
        super(nom, salaire);
        this.equipeTaille = equipeTaille;
    }

    @Override
    public double calculerPrime() {
        return salaire * 0.15; // les managers ont 15% de prime
    }

    public void gererEquipe() {
        System.out.println(nom + " gère une équipe de " + equipeTaille + " personnes.");
    }
}

public class TestHeritage {
    public static void main(String[] args) {
        Employe e = new Employe("Alice", 3000);
        Developpeur d = new Developpeur("Bob", 4000, "Java");
        Manager m = new Manager("Charlie", 5000, 8);

        System.out.println("=== Employé ===");
        e.afficherInfos();
        System.out.println("Prime : " + e.calculerPrime());

        System.out.println("\n=== Développeur ===");
        d.afficherInfos();
        d.coder();
        System.out.println("Prime : " + d.calculerPrime());

        System.out.println("\n=== Manager ===");
        m.afficherInfos();
        m.gererEquipe();
        System.out.println("Prime : " + m.calculerPrime());
    }
}
```

---

## 5. Points importants

- Une classe Java ne peut hériter que d'**une seule classe parente** (héritage simple). Pour l'héritage multiple, on utilise les **interfaces** (atelier 09).
- Tous les attributs `private` de la parente ne sont pas directement accessibles dans l'enfant, mais ils existent dans l'objet. Il faut utiliser les getters/setters publics ou les rendre `protected`.
- Le constructeur de la parente est toujours appelé avant le constructeur de l'enfant (via `super` ou implicitement).

---

## 6. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Hiérarchie `Vehicule` → `Voiture` / `Camion`.

### Exercice libre

Voir le dossier `exercice-libre/`. Hiérarchie `Employe` → `Technicien` / `Vendeur` avec calcul de salaire différent.

---