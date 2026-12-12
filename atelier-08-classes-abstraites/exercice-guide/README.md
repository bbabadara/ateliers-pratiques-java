# Exercice guidé — Employés abstraits

## Énoncé

Créez une hiérarchie avec une classe abstraite `Employe` et deux classes concrètes.

### Classe abstraite : `Employe`

**Attributs** (`protected`) :
- `String nom`
- `double salaireBase`

**Constructeur** : `(String nom, double salaireBase)`

**Méthode abstraite** :
- `public abstract double calculerSalaireTotal()`

**Méthode concrète** :
- `public void afficherInfos()` : affiche le nom et le salaire total (en appelant `calculerSalaireTotal()`)

### Classe concrète : `Technicien` (extends Employe)

**Attribut** (`private`) :
- `double primeTechnique`

**Constructeur** : `(String nom, double salaireBase, double primeTechnique)`

**Implémentation** : `calculerSalaireTotal()` retourne `salaireBase + primeTechnique`

### Classe concrète : `Vendeur` (extends Employe)

**Attribut** (`private`) :
- `double ventes` (montant des ventes en €)

**Constructeur** : `(String nom, double salaireBase, double ventes)`

**Implémentation** : `calculerSalaireTotal()` retourne `salaireBase + (ventes * 0.05)`

## Classe de test `Main`

1. Créez un tableau `Employe[]` contenant un `Technicien` et un `Vendeur`.
2. Parcourez le tableau et appelez `afficherInfos()` sur chaque élément.
3. Essayez d'instancier `new Employe(...)` : le compilateur doit refuser.

## Compilation et test

```bash
javac Employe.java Technicien.java Vendeur.java Main.java
java Main
```

Exemple de sortie attendue :

```
=== EMPLOYÉS ===
Technicien - Alice - Salaire total : 2800.0 €
Vendeur - Bob - Salaire total : 3250.0 €
```

---