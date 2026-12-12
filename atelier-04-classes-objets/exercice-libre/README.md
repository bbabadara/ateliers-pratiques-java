# Exercice libre — Compte bancaire

## Énoncé

Concevez une classe `CompteBancaire` entièrement par vous-même, sans squelette fourni.

La classe doit gérer un compte bancaire avec les fonctionnalités suivantes :

### Attributs (à choisir avec des visibilités appropriées)
- `String titulaire` : nom du propriétaire du compte
- `double solde` : solde actuel du compte

### Constructeurs
1. Un constructeur par défaut : solde initialisé à 0.
2. Un constructeur paramétré : `(String titulaire, double soldeInitial)`.

### Méthodes
1. `public void deposer(double montant)` : ajoute le montant au solde (si montant > 0).
2. `public boolean retirer(double montant)` : retire le montant si le solde est suffisant et si montant > 0. Retourne `true` si le retrait a réussi, `false` sinon.
3. `public void afficherSolde()` : affiche le solde actuel.
4. `public String getTitulaire()` : retourne le nom du titulaire.

## Classe de test

Créez également une classe `Main` qui :
- Crée deux comptes (un avec le constructeur par défaut, un avec le constructeur paramétré).
- Effectue plusieurs dépôts et retraits.
- Affiche les soldes après chaque opération.
- Tente un retrait supérieur au solde pour vérifier qu'il est refusé.

## Contraintes

- Aucun fichier n'est fourni : vous créez `CompteBancaire.java` et `Main.java` vous-même.
- Aucune méthode de lecture clavier n'est obligatoire (vous pouvez coder en dur dans `main`).

## Exemple de sortie attendue

```
=== COMPTE DE Alice ===
Solde initial : 1000.0 €
Dépôt de 500.0 € effectué.
Solde après dépôt : 1500.0 €
Retrait de 200.0 € effectué.
Solde après retrait : 1300.0 €
Tentative de retrait de 2000.0 € : refusée (solde insuffisant).
Solde final : 1300.0 €

=== COMPTE DE Bob ===
Solde initial : 0.0 €
Dépôt de 100.0 € effectué.
Solde final : 100.0 €
```

Bonne chance !