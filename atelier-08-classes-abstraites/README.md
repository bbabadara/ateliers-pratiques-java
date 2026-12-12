# Atelier 08 — Classes abstraites

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Déclarer une classe abstraite avec le mot-clé `abstract` ;
2. Déclarer des méthodes abstraites sans implémentation ;
3. Comprendre qu'on ne peut pas instancier une classe abstraite ;
4. Créer des classes concrètes qui héritent d'une classe abstraite et implémentent ses méthodes abstraites ;
5. Différencier classe abstraite et interface (préparation atelier 09).

---

## 1. Qu'est-ce qu'une classe abstraite ?

Une **classe abstraite** est une classe qui ne peut pas être instanciée directement (on ne peut pas faire `new MaClasseAbstraite()`). Elle sert de modèle commun à plusieurs classes enfants.

Une classe est abstraite si :
- Elle est déclarée avec le mot-clé `abstract` ;
- Et/ou elle contient au moins une méthode abstraite.

```java
public abstract class Forme {
    protected String nom;

    public Forme(String nom) {
        this.nom = nom;
    }

    // Méthode abstraite : pas de corps, pas d'accolades, se termine par ;
    public abstract double calculerSurface();

    // Méthode concrète : implémentée, peut être utilisée par les enfants
    public void afficherNom() {
        System.out.println("Nom de la forme : " + nom);
    }
}
```

---

## 2. Méthode abstraite

Une **méthode abstraite** est une déclaration de méthode sans implémentation. Elle force les classes concrètes enfants à fournir leur propre implémentation.

```java
public abstract double calculerSurface(); // pas de { }
```

Règles :
- Elle doit être dans une classe abstraite.
- Elle n'a pas de bloc `{ }`.
- Elle se termine par un point-virgule `;`.

---

## 3. Implémentation dans une classe concrète

Une classe qui hérite d'une classe abstraite doit implémenter **toutes** les méthodes abstraites, sinon elle doit elle-même être déclarée `abstract`.

```java
public class Cercle extends Forme {
    private double rayon;

    public Cercle(String nom, double rayon) {
        super(nom);
        this.rayon = rayon;
    }

    @Override
    public double calculerSurface() {
        return Math.PI * rayon * rayon;
    }
}

public class Rectangle extends Forme {
    private double largeur;
    private double hauteur;

    public Rectangle(String nom, double largeur, double hauteur) {
        super(nom);
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    @Override
    public double calculerSurface() {
        return largeur * hauteur;
    }
}
```

---

## 4. On ne peut pas instancier une classe abstraite

```java
Forme f = new Forme("Test"); // ERREUR de compilation : Forme est abstract
```

Par contre, on peut utiliser une référence de type abstrait pour pointer vers un objet concret :

```java
Forme f = new Cercle("Mon cercle", 5); // OK
System.out.println(f.calculerSurface()); // appelle la méthode de Cercle
```

---

## 5. Différence avec une interface (aperçu)

| Caractéristique | Classe abstraite | Interface |
|-----------------|------------------|-----------|
| Peut avoir des attributs | Oui | Oui (mais `public static final` par défaut) |
| Peut avoir un constructeur | Oui | Non |
| Méthodes abstraites | Oui | Oui (toutes abstraites par défaut avant Java 8) |
| Méthodes concrètes | Oui | Oui (depuis Java 8: `default`, `static`) |
| Héritage | Une seule classe parente | Plusieurs interfaces possibles (`implements A, B`) |

Nous verrons les interfaces en détail à l'atelier 09.

---

## 6. Exemple complet : système de formes

```java
public abstract class Forme {
    protected String nom;

    public Forme(String nom) {
        this.nom = nom;
    }

    public abstract double calculerSurface();

    public void afficherInfos() {
        System.out.println(nom + " - Surface : " + calculerSurface());
    }
}

public class Cercle extends Forme {
    private double rayon;

    public Cercle(String nom, double rayon) {
        super(nom);
        this.rayon = rayon;
    }

    @Override
    public double calculerSurface() {
        return Math.PI * rayon * rayon;
    }
}

public class Rectangle extends Forme {
    private double largeur;
    private double hauteur;

    public Rectangle(String nom, double largeur, double hauteur) {
        super(nom);
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    @Override
    public double calculerSurface() {
        return largeur * hauteur;
    }
}

public class TestAbstraction {
    public static void main(String[] args) {
        // Forme f = new Forme("Test"); // ERREUR : classe abstraite

        Forme[] formes = {
            new Cercle("Cercle 1", 5),
            new Rectangle("Rectangle 1", 4, 6),
            new Cercle("Cercle 2", 3)
        };

        for (Forme f : formes) {
            f.afficherInfos(); // polymorphisme + méthode abstraite
        }
    }
}
```

---

## 7. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. `Employe` abstrait avec `calculerSalaire()` abstraite, enfants `Technicien` et `Vendeur`.

### Exercice libre

Voir le dossier `exercice-libre/`. `Produit` abstrait avec enfants `ProduitPhysique` et `ProduitNumerique`.

---