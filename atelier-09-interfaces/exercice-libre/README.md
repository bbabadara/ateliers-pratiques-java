# Exercice libre — Moyens de paiement

## Énoncé

Concevez un système de paiement basé sur des interfaces, sans squelette fourni.

### Interface `Paiement`

- Méthode abstraite : `void payer(double montant)`
- Méthode abstraite : `String getType()`
- Méthode `default` : `void afficherRecu(double montant)` qui affiche `--- REÇU ---`, le type, le montant, puis `--- FIN ---`.

### Interface `Remboursable` (optionnel, pour les moyens qui le permettent)

- Méthode abstraite : `void rembourser(double montant)`
- Méthode `default` : `boolean peutEtreRembourse()` retournant `true`

### Classes concrètes

1. `CarteBancaire implements Paiement, Remboursable`
   - Attribut : `String numeroCarte`
   - `payer()` : affiche le paiement par carte
   - `rembourser()` : affiche le remboursement sur la carte

2. `Especes implements Paiement`
   - `payer()` : affiche le paiement en espèces
   - N'implémente pas `Remboursable`

3. `Cheque implements Paiement, Remboursable`
   - Attribut : `String numeroCheque`
   - `payer()` : affiche le paiement par chèque
   - `rembourser()` : affiche le remboursement par chèque

## Classe de test `Main`

1. Créez un tableau `Paiement[]` contenant les trois types.
2. Pour chacun, appelez `payer(100.0)` puis `afficherRecu(100.0)`.
3. Pour ceux qui sont `instanceof Remboursable`, castez et appelez `rembourser(30.0)`.

## Contraintes

- Aucun fichier n'est fourni.
- Utilisez `@Override` partout où nécessaire.
- Testez `instanceof` avant de caster vers `Remboursable`.

## Exemple de sortie attendue

```
=== PAIEMENT PAR CARTE ===
Paiement de 100.0 € par carte 1234-5678-9012
--- REÇU ---
Type : Carte bancaire | Montant : 100.0 €
--- FIN ---

Remboursement de 30.0 € sur la carte 1234-5678-9012

=== PAIEMENT EN ESPÈCES ===
Paiement de 100.0 € en espèces.
--- REÇU ---
Type : Espèces | Montant : 100.0 €
--- FIN ---

(Non remboursable)

=== PAIEMENT PAR CHÈQUE ===
Paiement de 100.0 € par chèque n° 55555
--- REÇU ---
Type : Chèque | Montant : 100.0 €
--- FIN ---

Remboursement de 30.0 € par chèque n° 55555
```

Bonne chance !