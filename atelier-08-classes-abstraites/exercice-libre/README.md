# Exercice libre — Produits abstraits

## Énoncé

Concevez un système de gestion de produits avec une classe abstraite, sans squelette fourni.

### Classe abstraite : `Produit`

**Attributs** (`protected`) :
- `String ref` (référence du produit)
- `String libelle`
- `double prixHt` (prix hors taxe)

**Constructeur** : `(String ref, String libelle, double prixHt)`

**Méthode abstraite** :
- `public abstract double calculerPrixTtc()` : retourne le prix toutes taxes comprises

**Méthode concrète** :
- `public void afficher()` : affiche la référence, le libellé, le prix HT et le prix TTC

### Classe concrète : `ProduitPhysique` (extends Produit)

**Attribut** (`private`) :
- `double poids` (en kg)

**Constructeur** : `(String ref, String libelle, double prixHt, double poids)`

**TVA** : 20% (constante `public static final double TVA = 0.20`)

**Implémentation** : `calculerPrixTtc()` retourne `prixHt * (1 + TVA)`

### Classe concrète : `ProduitNumerique` (extends Produit)

**Constructeur** : `(String ref, String libelle, double prixHt)`

**TVA** : 5,5% (constante `public static final double TVA = 0.055`)

**Implémentation** : `calculerPrixTtc()` retourne `prixHt * (1 + TVA)`

## Classe de test `Main`

1. Créez un tableau `Produit[]` avec au moins un `ProduitPhysique` et un `ProduitNumerique`.
2. Affichez les détails de chacun.
3. Calculez et affichez la valeur totale du stock (somme des prix TTC).

## Contraintes

- Aucun fichier n'est fourni : vous créez toutes les classes vous-même.
- `Produit` doit être abstraite et ne doit pas pouvoir être instanciée.
- Utilisez `@Override` pour `calculerPrixTtc()`.

## Exemple de sortie attendue

```
=== PRODUITS ===
Ref : P001 | Ordinateur portable | Prix HT : 1000.0 € | Prix TTC : 1200.0 €
Ref : P002 | Abonnement musique | Prix HT : 9.99 € | Prix TTC : 10.54 €

Valeur totale TTC : 1210.54 €
```

Bonne chance !