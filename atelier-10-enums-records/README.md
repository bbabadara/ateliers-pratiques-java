# Atelier 10 — Enums, Records et StringBuilder

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Déclarer et utiliser une `enum` (énumération) ;
2. Ajouter des méthodes et des champs à une enum ;
3. Utiliser un `record` pour créer une classe immuable concise (Java 14+) ;
4. Comprendre la différence entre `String`, `StringBuilder` et `StringBuffer` ;
5. Utiliser les classes wrappers (`Integer`, `Double`, `Boolean`) et l'auto-boxing.

---

## 1. Les énumérations (`enum`)

Une `enum` définit un **ensemble fini de constantes nommées**. C'est un type spécial de classe.

### Déclaration simple

```java
public enum JourSemaine {
    LUNDI, MARDI, MERCREDI, JEUDI, VENDREDI, SAMEDI, DIMANCHE
}
```

### Utilisation

```java
JourSemaine aujourdhui = JourSemaine.MARDI;

if (aujourdhui == JourSemaine.SAMEDI) {
    System.out.println("C'est le week-end !");
}

for (JourSemaine j : JourSemaine.values()) {
    System.out.println(j);
}
```

### Enum avec champs et méthodes

Une enum peut avoir des constructeurs (privés), des champs, et des méthodes.

```java
public enum CategorieLivre {
    ROMAN("Roman", 5.0),
    BD("Bande dessinée", 3.0),
    ESSAI("Essai", 7.0),
    MANGA("Manga", 4.0);

    private final String libelle;
    private final double fraisLocation;

    CategorieLivre(String libelle, double fraisLocation) {
        this.libelle = libelle;
        this.fraisLocation = fraisLocation;
    }

    public String getLibelle() {
        return libelle;
    }

    public double getFraisLocation() {
        return fraisLocation;
    }
}
```

Utilisation :

```java
CategorieLivre cat = CategorieLivre.ROMAN;
System.out.println(cat.getLibelle());        // "Roman"
System.out.println(cat.getFraisLocation());  // 5.0
```

---

## 2. Les `record` (Java 14+)

Un `record` est une classe concise et **immuable** destinée à transporter des données (équivalent des "data classes"). Le compilateur génère automatiquement :
- le constructeur,
- les accesseurs (getters nommés comme les champs, sans `get`),
- `equals()`, `hashCode()`, `toString()`.

### Déclaration

```java
public record Adresse(String rue, String ville, String codePostal) {}
```

### Utilisation

```java
Adresse a = new Adresse("10 rue de Paris", "Lyon", "69000");
System.out.println(a.rue());         // accesseur : a.rue() (pas de getRue())
System.out.println(a.ville());       // "Lyon"
System.out.println(a);               // toString() automatique : Adresse[rue=10 rue de Paris, ville=Lyon, codePostal=69000]
```

Un record ne peut pas avoir de setters (il est immuable par conception). Vous pouvez ajouter des méthodes personnalisées si nécessaire.

---

## 3. `String` vs `StringBuilder`

### `String` (immuable)

Chaque modification crée un nouvel objet en mémoire. Inefficace pour beaucoup de concaténations dans une boucle.

```java
String resultat = "";
for (int i = 0; i < 1000; i++) {
    resultat = resultat + i; // crée 1000 nouveaux objets String !
}
```

### `StringBuilder` (mutable)

Conçu pour construire une chaîne de caractères efficacement.

```java
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 1000; i++) {
    sb.append(i);
}
String resultat = sb.toString();
```

Méthodes courantes : `append()`, `insert()`, `delete()`, `reverse()`, `toString()`.

---

## 4. Classes wrappers et auto-boxing

Les types primitifs (`int`, `double`, `boolean`) ne sont pas des objets. Pour les manipuler comme tels (dans une collection par exemple), on utilise les **wrappers** : `Integer`, `Double`, `Boolean`, etc.

### Auto-boxing / Auto-unboxing

Java convertit automatiquement entre un type primitif et son wrapper :

```java
Integer nombre = 42;          // auto-boxing : int -> Integer
int valeur = nombre;          // auto-unboxing : Integer -> int
```

---

## 5. Exemple complet

```java
public record LivreInfo(String titre, CategorieLivre categorie, double prix) {}

public class TestEnumsRecords {
    public static void main(String[] args) {
        // Enum
        CategorieLivre cat = CategorieLivre.MANGA;
        System.out.println("Catégorie : " + cat.getLibelle() + " - Frais : " + cat.getFraisLocation() + " €");

        // Record
        LivreInfo livre = new LivreInfo("Naruto", CategorieLivre.MANGA, 7.50);
        System.out.println("Livre : " + livre.titre() + " - " + livre.categorie().getLibelle());

        // StringBuilder
        StringBuilder sb = new StringBuilder();
        sb.append("Titre: ").append(livre.titre()).append(" | Prix: ").append(livre.prix());
        System.out.println(sb.toString());

        // Wrapper
        Integer age = 25;
        int anneeNaissance = 2026 - age; // auto-unboxing
        System.out.println("Année de naissance : " + anneeNaissance);
    }
}
```

---

## 6. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Enum `CategorieLivre`, record `LivreInfo`, et construction d'un résumé avec `StringBuilder`.

### Exercice libre

Voir le dossier `exercice-libre/`. Enum `JourSemaine` avec méthode `estWeekend()`, record `Point`, et manipulation de `StringBuilder`.

---