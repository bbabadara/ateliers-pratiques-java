# Atelier 04 — Classes et objets

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Définir une classe avec des attributs et des méthodes ;
2. Instancier des objets avec le mot-clé `new` ;
3. Utiliser le mot-clé `this` pour faire référence à l'instance courante ;
4. Écrire des constructeurs (par défaut et paramétrés) ;
5. Manipuler plusieurs instances d'une même classe dans un programme.

---

## 1. Qu'est-ce qu'une classe ?

Une classe est un **modèle** (ou "moule") qui définit les caractéristiques (attributs) et les comportements (méthodes) d'un type d'objet.

```java
public class Livre {
    // Attributs (état de l'objet)
    String titre;
    String auteur;
    int anneeParution;

    // Méthode (comportement)
    public void afficherInfos() {
        System.out.println(titre + " par " + auteur + " (" + anneeParution + ")");
    }
}
```

---

## 2. Instancier un objet avec `new`

Pour utiliser une classe, on crée une **instance** (objet) en mémoire avec le mot-clé `new` :

```java
Livre livre1 = new Livre();
livre1.titre = "1984";
livre1.auteur = "George Orwell";
livre1.anneeParution = 1949;

livre1.afficherInfos(); // Affiche : 1984 par George Orwell (1949)

Livre livre2 = new Livre();
livre2.titre = "Le Petit Prince";
livre2.auteur = "Antoine de Saint-Exupéry";
livre2.anneeParution = 1943;

livre2.afficherInfos(); // Affiche : Le Petit Prince par Antoine de Saint-Exupéry (1943)
```

Chaque objet a sa propre copie des attributs en mémoire. Modifier `livre1` n'affecte pas `livre2`.

---

## 3. Le mot-clé `this`

`this` fait référence à l'**instance courante** de l'objet. Il sert à distinguer un attribut d'un paramètre de méthode ou de constructeur qui porte le même nom.

```java
public class Livre {
    String titre;

    public void setTitre(String titre) {
        this.titre = titre; // this.titre = l'attribut, titre = le paramètre
    }
}
```

Sans `this`, Java ne saurait pas lequel des deux `titre` on modifie.

---

## 4. Les constructeurs

Un constructeur est une méthode spéciale appelée automatiquement lors de l'instanciation (`new`). Il a le **même nom que la classe** et **aucun type de retour** (même pas `void`).

### Constructeur par défaut

Si vous n'écrivez aucun constructeur, Java fournit un constructeur par défaut qui ne prend aucun argument et initialise les attributs à leurs valeurs par défaut (`0`, `false`, `null`, etc.).

### Constructeur paramétré

```java
public class Livre {
    String titre;
    String auteur;
    int anneeParution;

    // Constructeur paramétré
    public Livre(String titre, String auteur, int anneeParution) {
        this.titre = titre;
        this.auteur = auteur;
        this.anneeParution = anneeParution;
    }
}
```

Utilisation :

```java
Livre livre1 = new Livre("1984", "George Orwell", 1949);
Livre livre2 = new Livre("Le Petit Prince", "Antoine de Saint-Exupéry", 1943);
```

C'est plus concis et garanti que l'objet est initialisé dès sa création.

---

## 5. Constructeur par défaut + constructeur paramétré

On peut avoir les deux dans la même classe :

```java
public class Livre {
    String titre;
    String auteur;
    int anneeParution;

    public Livre() {
        // constructeur par défaut explicite
    }

    public Livre(String titre, String auteur, int anneeParution) {
        this.titre = titre;
        this.auteur = auteur;
        this.anneeParution = anneeParution;
    }
}
```

---

## 6. Exemple complet : gestion d'une bibliothèque (modèle simple)

```java
public class Livre {
    String titre;
    String auteur;
    int anneeParution;
    boolean estDisponible;

    // Constructeur par défaut
    public Livre() {
        this.estDisponible = true;
    }

    // Constructeur paramétré
    public Livre(String titre, String auteur, int anneeParution) {
        this.titre = titre;
        this.auteur = auteur;
        this.anneeParution = anneeParution;
        this.estDisponible = true;
    }

    public void afficherInfos() {
        String disponibilite = estDisponible ? "Disponible" : "Indisponible";
        System.out.println(titre + " - " + auteur + " (" + anneeParution + ") - " + disponibilite);
    }

    public void emprunter() {
        if (estDisponible) {
            estDisponible = false;
            System.out.println("Livre emprunté avec succès.");
        } else {
            System.out.println("Ce livre est déjà emprunté.");
        }
    }

    public void retourner() {
        estDisponible = true;
        System.out.println("Livre retourné.");
    }
}

public class TestLivre {
    public static void main(String[] args) {
        Livre l1 = new Livre("1984", "George Orwell", 1949);
        Livre l2 = new Livre(); // constructeur par défaut
        l2.titre = "Le Petit Prince";
        l2.auteur = "Saint-Exupéry";
        l2.anneeParution = 1943;

        l1.afficherInfos();
        l1.emprunter();
        l1.emprunter(); // essai d'emprunter deux fois
        l1.afficherInfos();

        l2.afficherInfos();
    }
}
```

---

## 7. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Créer une classe `Produit` avec constructeurs et méthodes, puis l'utiliser dans un `main`.

### Exercice libre

Voir le dossier `exercice-libre/`. Créer une classe `CompteBancaire` avec dépôt, retrait et consultation de solde.

---