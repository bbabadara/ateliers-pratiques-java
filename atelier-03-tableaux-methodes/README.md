# Atelier 03 — Tableaux et méthodes

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Déclarer, initialiser et parcourir des tableaux en Java ;
2. Écrire des méthodes avec ou sans retour (`void` ou un type) ;
3. Comprendre le passage d'arguments (par valeur) ;
4. Surcharger des méthodes (même nom, paramètres différents) ;
5. Manipuler des tableaux d'objets (pas seulement de primitives).

---

## 1. Les tableaux en Java

Un tableau est une collection de taille fixe d'éléments du même type.

### Déclaration et initialisation

```java
// Déclaration + création avec taille fixe
int[] notes = new int[5];

// Déclaration + initialisation directe
int[] notes = {12, 15, 8, 19, 11};

// Autre syntaxe valide (moins courante)
int[] notes;
notes = new int[]{12, 15, 8, 19, 11};
```

### Accès et modification

```java
notes[0] = 14; // modifie le premier élément (index 0)
int premiereNote = notes[0]; // lit le premier élément
```

> **Attention** : les indices commencent à `0`. Accéder à `notes[5]` sur un tableau de 5 éléments lance une `ArrayIndexOutOfBoundsException`.

### Parcourir un tableau

```java
// Avec une boucle for classique (index)
for (int i = 0; i < notes.length; i++) {
    System.out.println("Note " + (i + 1) + " : " + notes[i]);
}

// Avec une boucle for-each (plus lisible, en lecture seule)
for (int note : notes) {
    System.out.println(note);
}
```

`notes.length` donne la taille du tableau (ce n'est pas une méthode, c'est une propriété).

---

## 2. Les méthodes

Une méthode encapsule une portion de code réutilisable.

### Syntaxe

```java
[visibilité] [static] typeRetour nomMethode(liste des paramètres) {
    // corps de la méthode
    return valeur; // obligatoire si typeRetour != void
}
```

### Méthode sans retour (`void`)

```java
public static void afficherMessage(String message) {
    System.out.println("Message : " + message);
}
```

Appel :

```java
afficherMessage("Bonjour");
```

### Méthode avec retour

```java
public static int additionner(int a, int b) {
    return a + b;
}
```

Appel :

```java
int resultat = additionner(5, 3); // resultat vaut 8
```

---

## 3. Passage d'arguments (par valeur)

En Java, les arguments sont passés **par valeur**. Pour les types primitifs, une copie de la valeur est transmise. Pour les objets, une copie de la **référence** est transmise.

```java
public static void modifier(int x) {
    x = 99; // modifie seulement la copie locale
}

int nombre = 10;
modifier(nombre);
System.out.println(nombre); // affiche toujours 10
```

---

## 4. Surcharge de méthodes (overloading)

On peut définir plusieurs méthodes avec le même nom, à condition que leurs **paramètres diffèrent** (nombre, type ou ordre).

```java
public static double calculerSurface(double cote) {
    return cote * cote; // carré
}

public static double calculerSurface(double longueur, double largeur) {
    return longueur * largeur; // rectangle
}
```

Appels :

```java
double s1 = calculerSurface(5);         // appelle la version 1 paramètre
double s2 = calculerSurface(4, 6);      // appelle la version 2 paramètres
```

Le type de retour ne suffit pas à différencier deux méthodes surchargées.

---

## 5. Tableaux d'objets

On peut créer des tableaux qui contiennent des objets (pas seulement des nombres).

```java
String[] noms = new String[3];
noms[0] = "Alice";
noms[1] = "Bob";
noms[2] = "Charlie";
```

Plus tard, dans les ateliers POO, nous ferons des tableaux d'objets métier (`Livre[]`, `Utilisateur[]`, etc.).

---

## 6. Exemple complet : gestion de notes

```java
public class GestionNotes {
    public static void main(String[] args) {
        int[] notes = {12, 15, 8, 19, 11};

        double moyenne = calculerMoyenne(notes);
        int maximum = trouverMaximum(notes);

        System.out.println("Notes : ");
        afficherTableau(notes);

        System.out.println("Moyenne : " + moyenne);
        System.out.println("Note maximale : " + maximum);
    }

    // Affiche tous les éléments d'un tableau
    public static void afficherTableau(int[] tableau) {
        for (int note : tableau) {
            System.out.println("- " + note);
        }
    }

    // Calcule la moyenne d'un tableau d'entiers
    public static double calculerMoyenne(int[] tableau) {
        int somme = 0;
        for (int valeur : tableau) {
            somme += valeur;
        }
        return (double) somme / tableau.length;
    }

    // Trouve la valeur maximale dans un tableau
    public static int trouverMaximum(int[] tableau) {
        int max = tableau[0];
        for (int i = 1; i < tableau.length; i++) {
            if (tableau[i] > max) {
                max = tableau[i];
            }
        }
        return max;
    }
}
```

---

## 7. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Recherche du maximum et calcul de moyenne dans un tableau de notes.

### Exercice libre

Voir le dossier `exercice-libre/`. Gestion d'un tableau de nombres avec menu (ajouter, afficher, moyenne, max, min).

---