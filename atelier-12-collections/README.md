# Atelier 12 — Collections Framework

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Utiliser `List` / `ArrayList` pour une liste ordonnée d'objets ;
2. Utiliser `Set` / `HashSet` pour une collection sans doublons ;
3. Utiliser `Map` / `HashMap` pour des associations clé → valeur ;
4. Parcourir des collections avec la boucle `for-each` ;
5. Trier des objets avec `Comparable` et `Comparator`.

---

## 1. `List` et `ArrayList`

Une `List` est une collection ordonnée qui autorise les doublons. `ArrayList` est son implémentation la plus courante (tableau dynamique).

```java
import java.util.ArrayList;
import java.util.List;

List<String> noms = new ArrayList<>();
noms.add("Alice");
noms.add("Bob");
noms.add("Charlie");

System.out.println(noms.get(0)); // "Alice"
System.out.println(noms.size()); // 3

noms.remove(1); // retire "Bob"
```

### Parcourir une List

```java
for (String nom : noms) {
    System.out.println(nom);
}
```

---

## 2. `Set` et `HashSet`

Un `Set` est une collection qui n'autorise **pas les doublons**. `HashSet` est l'implémentation la plus courante.

```java
import java.util.HashSet;
import java.util.Set;

Set<String> villes = new HashSet<>();
villes.add("Paris");
villes.add("Lyon");
villes.add("Paris"); // ignoré, déjà présent

System.out.println(villes.size()); // 2
```

> Pour les objets personnalisés, `HashSet` utilise `equals()` et `hashCode()` pour détecter les doublons.

---

## 3. `Map` et `HashMap`

Une `Map` associe des **clés** à des **valeurs**. Chaque clé est unique.

```java
import java.util.HashMap;
import java.util.Map;

Map<String, Integer> ages = new HashMap<>();
ages.put("Alice", 25);
ages.put("Bob", 30);
ages.put("Charlie", 22);

System.out.println(ages.get("Alice")); // 25
ages.put("Alice", 26); // met à jour la valeur associée à "Alice"
ages.remove("Bob");

// Parcourir les entrées
for (Map.Entry<String, Integer> entry : ages.entrySet()) {
    System.out.println(entry.getKey() + " a " + entry.getValue() + " ans");
}
```

---

## 4. `Comparable` et `Comparator` (tri)

### `Comparable`

Une classe implémente `Comparable<T>` pour définir son ordre naturel.

```java
public class Livre implements Comparable<Livre> {
    private String titre;
    private int annee;

    // constructeur, getters...

    @Override
    public int compareTo(Livre autre) {
        return Integer.compare(this.annee, autre.annee); // tri par année
    }
}
```

### `Comparator`

Permet de définir un ordre de tri personnalisé sans modifier la classe.

```java
import java.util.Comparator;

Comparator<Livre> parTitre = Comparator.comparing(Livre::getTitre);
Collections.sort(livres, parTitre);
```

### Utilisation avec `Collections.sort`

```java
import java.util.Collections;

Collections.sort(livres); // utilise compareTo (Comparable)
Collections.sort(livres, Comparator.comparing(Livre::getTitre)); // utilise un Comparator
```

---

## 5. Exemple complet : gestion d'une bibliothèque

```java
import java.util.*;

public class Livre {
    private String titre;
    private String auteur;
    private int annee;

    public Livre(String titre, String auteur, int annee) {
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
    }

    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public int getAnnee() { return annee; }

    @Override
    public String toString() {
        return titre + " (" + auteur + ", " + annee + ")";
    }
}

public class TestCollections {
    public static void main(String[] args) {
        // List
        List<Livre> livres = new ArrayList<>();
        livres.add(new Livre("1984", "Orwell", 1949));
        livres.add(new Livre("Le Petit Prince", "Saint-Exupéry", 1943));
        livres.add(new Livre("Fondation", "Asimov", 1951));

        // Tri par année (Comparable si implémenté, sinon Comparator)
        Collections.sort(livres, Comparator.comparingInt(Livre::getAnnee));

        System.out.println("Livres triés par année :");
        for (Livre l : livres) {
            System.out.println("- " + l);
        }

        // Set de titres (sans doublons)
        Set<String> titres = new HashSet<>();
        for (Livre l : livres) {
            titres.add(l.getTitre());
        }

        // Map auteur → nombre de livres
        Map<String, Integer> livresParAuteur = new HashMap<>();
        for (Livre l : livres) {
            String auteur = l.getAuteur();
            livresParAuteur.put(auteur, livresParAuteur.getOrDefault(auteur, 0) + 1);
        }

        System.out.println("Nombre de livres par auteur : " + livresParAuteur);
    }
}
```

---

## 6. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Gestion d'une liste de produits avec `ArrayList`, recherche et suppression.

### Exercice libre

Voir le dossier `exercice-libre/`. Panier d'achat avec `HashMap` (produit → quantité).

---