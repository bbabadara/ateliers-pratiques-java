# Atelier 09 — Interfaces

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Déclarer une interface avec le mot-clé `interface` ;
2. Faire implémenter une interface par une classe avec `implements` ;
3. Comprendre qu'une classe peut implémenter plusieurs interfaces (héritage multiple) ;
4. Utiliser les méthodes `default` et `static` dans une interface (Java 8+) ;
5. Différencier interface et classe abstraite.

---

## 1. Qu'est-ce qu'une interface ?

Une **interface** définit un **contrat** : une liste de méthodes qu'une classe s'engage à implémenter. Elle ne dit pas *comment* faire, mais *quoi* faire.

```java
public interface Affichable {
    void afficher(); // méthode abstraite implicite (pas de public abstract nécessaire, mais recommandé)
}
```

Depuis Java 8, une interface peut aussi contenir :
- Des méthodes `default` avec implémentation ;
- Des méthodes `static` ;
- Des constantes (`public static final` implicite).

---

## 2. Implémenter une interface

Une classe utilise le mot-clé `implements` pour implémenter une interface et doit fournir le corps de toutes ses méthodes abstraites.

```java
public class Livre implements Affichable {
    private String titre;

    public Livre(String titre) {
        this.titre = titre;
    }

    @Override
    public void afficher() {
        System.out.println("Livre : " + titre);
    }
}
```

---

## 3. Héritage multiple via interfaces

Une classe ne peut hériter que d'**une seule classe**, mais elle peut implémenter **plusieurs interfaces** :

```java
public class Livre implements Affichable, Imprimable {
    // implémenter afficher() et imprimer()
}
```

```java
public interface Imprimable {
    void imprimer();
}
```

---

## 4. Méthodes `default` et `static`

### Méthode `default`

Permet d'ajouter une implémentation par défaut dans l'interface. Les classes qui l'implémentent peuvent l'utiliser telle quelle ou la redéfinir.

```java
public interface Affichable {
    void afficher();

    default void afficherAvecTitre() {
        System.out.println("=== Affichage ===");
        afficher();
        System.out.println("=================");
    }
}
```

### Méthode `static`

Appelable directement sur l'interface, sans instance.

```java
public interface Affichable {
    static void afficherSeparateur() {
        System.out.println("------------------");
    }
}

// Appel :
Affichable.afficherSeparateur();
```

---

## 5. Constantes dans une interface

Tous les attributs d'une interface sont implicitement `public static final` (constantes).

```java
public interface Constantes {
    double TVA = 0.20; // équivalent à public static final double TVA = 0.20;
}
```

---

## 6. Différence avec la classe abstraite

| Caractéristique | Classe abstraite | Interface |
|-----------------|------------------|-----------|
| Constructeur | Oui | Non |
| Attributs d'instance | Oui | Non (seules les constantes) |
| Héritage | Une seule classe | Plusieurs interfaces (`implements A, B`) |
| Méthodes concrètes | Oui | Oui (`default`, `static` depuis Java 8) |
| But | Partage de code entre classes liées | Définition d'un contrat (comportement) |

**Règle d'or** : utilisez une classe abstraite quand il y a une relation "est-un" forte et du code à partager. Utilisez une interface pour définir une capacité ou un contrat que des classes sans lien peuvent implémenter.

---

## 7. Exemple complet : système de paiement

```java
public interface Paiement {
    void payer(double montant);
    String getType();
}

public interface Remboursable {
    void rembourser(double montant);
    default boolean estRemboursable() {
        return true;
    }
}

public class PaiementCarte implements Paiement, Remboursable {
    private String numeroCarte;

    public PaiementCarte(String numeroCarte) {
        this.numeroCarte = numeroCarte;
    }

    @Override
    public void payer(double montant) {
        System.out.println("Paiement de " + montant + " € par carte " + numeroCarte);
    }

    @Override
    public String getType() {
        return "Carte bancaire";
    }

    @Override
    public void rembourser(double montant) {
        System.out.println("Remboursement de " + montant + " € sur la carte " + numeroCarte);
    }
}

public class PaiementEspeces implements Paiement {
    @Override
    public void payer(double montant) {
        System.out.println("Paiement de " + montant + " € en espèces.");
    }

    @Override
    public String getType() {
        return "Espèces";
    }
    // Note : PaiementEspeces n'implémente pas Remboursable
}

public class TestInterfaces {
    public static void main(String[] args) {
        Paiement p1 = new PaiementCarte("1234-5678");
        Paiement p2 = new PaiementEspeces();

        p1.payer(100.0);
        p2.payer(50.0);

        // Polymorphisme par interface
        Paiement[] paiements = {p1, p2};
        for (Paiement p : paiements) {
            System.out.println("Type : " + p.getType());
        }

        // Test d'interface supplémentaire
        if (p1 instanceof Remboursable) {
            Remboursable r = (Remboursable) p1;
            r.rembourser(30.0);
        }
    }
}
```

---

## 8. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Interfaces `Affichable` et `Sauvegardable` implémentées par `Livre`.

### Exercice libre

Voir le dossier `exercice-libre/`. Interface `Paiement` implémentée par `CarteBancaire`, `Especes`, `Cheque`.

---