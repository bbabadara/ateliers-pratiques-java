# Exercice libre — Employés et salaires

## Énoncé

Concevez une hiérarchie de classes pour gérer les employés d'une entreprise.

### Classe parente : `Employe`

**Attributs** (`protected`) :
- `String nom`
- `double salaireBase`

**Constructeur** : `(String nom, double salaireBase)`

**Méthodes** :
- `public double calculerSalaireTotal()` : retourne `salaireBase` (à redéfinir dans les enfants).
- `public void afficherInfos()` : affiche le nom et le salaire total.

### Classe enfant : `Technicien` (extends Employe)

**Attribut supplémentaire** (`private`) :
- `double primeTechnique`

**Constructeur** : `(String nom, double salaireBase, double primeTechnique)`

**Redéfinition** : `calculerSalaireTotal()` retourne `salaireBase + primeTechnique`.

### Classe enfant : `Vendeur` (extends Employe)

**Attribut supplémentaire** (`private`) :
- `double ventes` (montant total des ventes en €)

**Constructeur** : `(String nom, double salaireBase, double ventes)`

**Redéfinition** : `calculerSalaireTotal()` retourne `salaireBase + (ventes * 0.05)` (5% de commission sur les ventes).

## Classe de test `Main`

Créez une classe `Main` qui :
1. Instancie un `Technicien` et un `Vendeur`.
2. Affiche les informations de chacun (nom, salaire total).
3. Compare qui gagne le plus.

## Contraintes

- Aucun fichier n'est fourni : vous créez `Employe.java`, `Technicien.java`, `Vendeur.java` et `Main.java` vous-même.
- Utilisez `protected` pour les attributs de `Employe`.
- Utilisez `@Override` pour la redéfinition de `calculerSalaireTotal()`.

## Exemple de sortie attendue

```
=== TECHNICIEN ===
Nom : Alice
Salaire total : 2800.0 €

=== VENDEUR ===
Nom : Bob
Salaire total : 3250.0 €

Le vendeur gagne plus que le technicien.
```

Bonne chance !