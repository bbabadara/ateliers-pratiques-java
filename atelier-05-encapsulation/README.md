# Atelier 05 — Encapsulation

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Comprendre le principe d'encapsulation (cacher les données internes) ;
2. Utiliser les modificateurs de visibilité `private` et `public` ;
3. Écrire des getters et des setters pour accéder aux attributs privés ;
4. Ajouter de la validation dans les setters (protection de l'intégrité des données) ;
5. Comprendre l'intérêt de l'immutabilité partielle ou totale.

---

## 1. Le problème sans encapsulation

Si tous les attributs sont `public`, n'importe quel code peut les modifier librement, même avec des valeurs aberrantes :

```java
public class Personne {
    public int age; // n'importe qui peut mettre -5 ou 200
}

Personne p = new Personne();
p.age = -5; // autorisé, mais absurde
```

L'encapsulation consiste à **rendre les attributs privés** et à fournir des **méthodes publiques contrôlées** pour y accéder.

---

## 2. Modificateurs de visibilité

| Modificateur | Visible dans la classe | Visible dans le package | Visible partout |
|--------------|------------------------|-------------------------|-----------------|
| `private` | ✅ | ❌ | ❌ |
| (aucun, "default") | ✅ | ✅ | ❌ |
| `protected` | ✅ | ✅ | ✅ (uniquement via héritage) |
| `public` | ✅ | ✅ | ✅ |

Pour l'encapsulation, on utilise principalement :
- `private` pour les attributs ;
- `public` pour les méthodes (getters/setters, services).

---

## 3. Getters et setters

Un **getter** permet de lire un attribut privé. Un **setter** permet de le modifier avec contrôle.

### Convention de nommage

- Getter : `getNomAttribut()` (ou `isNomAttribut()` pour un `boolean`)
- Setter : `setNomAttribut(type valeur)`

### Exemple

```java
public class Livre {
    private String titre;
    private double prix;
    private int quantite;

    // Getter
    public String getTitre() {
        return titre;
    }

    // Setter
    public void setTitre(String titre) {
        this.titre = titre;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
}
```

Utilisation :

```java
Livre livre = new Livre();
livre.setTitre("1984");
livre.setPrix(12.50);
livre.setQuantite(5);

System.out.println(livre.getTitre()); // "1984"
```

---

## 4. Validation dans les setters

L'intérêt majeur de l'encapsulation est de pouvoir **valider** les données avant de les enregistrer.

```java
public void setPrix(double prix) {
    if (prix < 0) {
        System.out.println("Erreur : le prix ne peut pas être négatif.");
        return; // on ne modifie pas l'attribut
    }
    this.prix = prix;
}

public void setQuantite(int quantite) {
    if (quantite < 0) {
        this.quantite = 0; // valeur par défaut de sécurité
    } else {
        this.quantite = quantite;
    }
}
```

---

## 5. Immutabilité (objet immuable)

Un objet **immuable** ne peut pas être modifié après sa création. On y parvient en :

1. Rendant les attributs `private` et `final` ;
2. Ne fournissant **aucun setter** ;
3. Initialisant tous les attributs via le constructeur.

```java
public class CompteBancaire {
    private final String titulaire;
    private final double solde; // final = ne peut pas changer après construction

    public CompteBancaire(String titulaire, double solde) {
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public double getSolde() {
        return solde;
    }

    // Aucun setter : l'objet est immuable
}
```

---

## 6. Exemple complet : classe `Produit` encapsulée

```java
public class Produit {
    private String nom;
    private double prix;
    private int quantite;

    public Produit() {
        this.quantite = 0;
    }

    public Produit(String nom, double prix, int quantite) {
        setNom(nom);
        setPrix(prix);
        setQuantite(quantite);
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public double getPrix() {
        return prix;
    }

    public int getQuantite() {
        return quantite;
    }

    // Setters avec validation
    public void setNom(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            this.nom = "Produit sans nom";
        } else {
            this.nom = nom;
        }
    }

    public void setPrix(double prix) {
        if (prix < 0) {
            this.prix = 0;
        } else {
            this.prix = prix;
        }
    }

    public void setQuantite(int quantite) {
        if (quantite < 0) {
            this.quantite = 0;
        } else {
            this.quantite = quantite;
        }
    }

    public double calculerValeurTotale() {
        return prix * quantite;
    }
}
```

---

## 7. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Encapsuler une classe `Livre` avec validation du prix et de l'ISBN.

### Exercice libre

Voir le dossier `exercice-libre/`. Encapsuler une classe `Personne` avec validation de l'email et de l'âge.

---