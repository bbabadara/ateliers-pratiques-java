# Atelier 07 — Polymorphisme

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Comprendre le polymorphisme (redéfinition de méthodes avec `@Override`) ;
2. Utiliser le surchargement (overloading) de méthodes ;
3. Utiliser `instanceof` pour tester le type d'un objet ;
4. Utiliser le casting (convertir un objet vers un type plus spécifique) ;
5. Manipuler un tableau d'objets de types différents via leur type commun.

---

## 1. Le polymorphisme

Le polymorphisme permet à un objet de prendre plusieurs formes. En Java, cela se manifeste principalement par la **redéfinition de méthode** (overriding) : une classe enfant redéfinit une méthode héritée de sa parente pour fournir un comportement spécifique.

```java
public class Animal {
    public void faireDuBruit() {
        System.out.println("L'animal fait un bruit.");
    }
}

public class Chien extends Animal {
    @Override
    public void faireDuBruit() {
        System.out.println("Wouaf !");
    }
}

public class Chat extends Animal {
    @Override
    public void faireDuBruit() {
        System.out.println("Miaou !");
    }
}
```

Usage polymorphique :

```java
Animal monAnimal = new Chien();  // référence de type Animal, objet de type Chien
monAnimal.faireDuBruit();        // Affiche "Wouaf !" (le comportement du Chien est appelé)

monAnimal = new Chat();
monAnimal.faireDuBruit();        // Affiche "Miaou !"
```

La méthode appelée dépend du **type réel de l'objet**, pas du type de la référence.

---

## 2. L'annotation `@Override`

`@Override` indique au compilateur que vous avez l'intention de redéfinir une méthode de la classe parente. Si vous faites une faute de frappe dans le nom ou la signature, le compilateur génère une erreur. C'est une bonne pratique de toujours l'utiliser.

---

## 3. Le surchargement (overloading)

Le surchargement est différent du polymorphisme : c'est avoir **plusieurs méthodes avec le même nom mais des paramètres différents** dans la même classe.

```java
public class Calculatrice {
    public int additionner(int a, int b) {
        return a + b;
    }

    public double additionner(double a, double b) {
        return a + b;
    }

    public int additionner(int a, int b, int c) {
        return a + b + c;
    }
}
```

Java choisit la méthode à appeler en fonction des types et du nombre d'arguments passés.

---

## 4. `instanceof` et casting

### `instanceof`

L'opérateur `instanceof` teste si un objet est une instance d'une classe (ou d'une interface).

```java
Animal a = new Chien();

if (a instanceof Chien) {
    System.out.println("C'est un chien !");
}
```

### Casting

Si vous savez qu'un objet est d'un type spécifique, vous pouvez "caster" la référence pour accéder aux méthodes spécifiques de ce type.

```java
if (a instanceof Chien) {
    Chien monChien = (Chien) a; // cast descendant (downcasting)
    monChien.courir(); // méthode spécifique à Chien
}
```

> **Attention** : un cast invalide (l'objet n'est pas du type visé) lance une `ClassCastException`. Testez toujours avec `instanceof` avant de caster.

---

## 5. Tableau d'objets polymorphes

Vous pouvez stocker des objets de types différents dans un tableau de leur type commun :

```java
Animal[] animaux = {new Chien(), new Chat(), new Chien()};

for (Animal animal : animaux) {
    animal.faireDuBruit(); // chaque animal fait son propre bruit
}
```

---

## 6. Exemple complet : système d'animaux

```java
public class Animal {
    protected String nom;

    public Animal(String nom) {
        this.nom = nom;
    }

    public void faireDuBruit() {
        System.out.println(nom + " fait un bruit.");
    }

    public void deplacer() {
        System.out.println(nom + " se déplace.");
    }
}

public class Chien extends Animal {
    public Chien(String nom) {
        super(nom);
    }

    @Override
    public void faireDuBruit() {
        System.out.println(nom + " dit : Wouaf !");
    }

    public void rapporter() {
        System.out.println(nom + " rapporte la balle.");
    }
}

public class Chat extends Animal {
    public Chat(String nom) {
        super(nom);
    }

    @Override
    public void faireDuBruit() {
        System.out.println(nom + " dit : Miaou !");
    }

    public void griffer() {
        System.out.println(nom + " griffe le canapé.");
    }
}

public class TestPolymorphisme {
    public static void main(String[] args) {
        Animal[] animaux = {
            new Chien("Rex"),
            new Chat("Minou"),
            new Chien("Buddy")
        };

        for (Animal animal : animaux) {
            System.out.print(animal.getClass().getSimpleName() + " : ");
            animal.faireDuBruit();
        }

        System.out.println("\n--- Test instanceof et cast ---");
        Animal a = new Chien("Max");
        if (a instanceof Chien) {
            Chien chien = (Chien) a;
            chien.rapporter(); // spécifique au Chien
        }
    }
}
```

---

## 7. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Tableau d'animaux qui parlent, avec `instanceof` pour appeler des méthodes spécifiques.

### Exercice libre

Voir le dossier `exercice-libre/`. Formes géométriques (`Cercle`, `Rectangle`) avec calcul de surface polymorphique.

---