# Exercice libre — Personne encapsulée

## Énoncé

Concevez une classe `Personne` entièrement par vous-même, sans squelette fourni.

### Attributs privés
- `String nom`
- `String prenom`
- `int age`
- `String email`

### Constructeurs
1. Constructeur par défaut.
2. Constructeur paramétré avec les quatre attributs (utilisant les setters pour validation).

### Getters et setters avec validation

| Attribut | Règles de validation |
|----------|---------------------|
| `nom` | Pas null, pas vide après trim. Sinon "Inconnu". |
| `prenom` | Pas null, pas vide après trim. Sinon "Inconnu". |
| `age` | Entre 0 et 120. Sinon 0. |
| `email` | Doit contenir un `@` et un `.`. Sinon "email@invalide.fr". |

### Méthodes supplémentaires
- `public void afficherInfos()` : affiche toutes les informations.
- `public boolean estMajeur()` : retourne true si age >= 18.

## Classe de test

Créez une classe `Main` qui :
- Crée une personne avec des données valides.
- Tente de modifier chaque attribut avec des données invalides (vérifier que le setter rejette).
- Affiche les informations avant et après.
- Teste `estMajeur()`.

## Contraintes

- Aucun fichier n'est fourni : vous créez `Personne.java` et `Main.java` vous-même.
- Tous les attributs doivent être `private`.

## Exemple de sortie attendue

```
=== PERSONNE ===
Nom : Dupont
Prénom : Jean
Âge : 25 ans
Email : jean.dupont@example.com
Majeur : true

Tentatives de modification avec des valeurs invalides...
Nom invalide -> rejeté.
Âge invalide (-5) -> rejeté.
Email invalide -> rejeté.

=== PERSONNE (après tentatives) ===
Nom : Dupont
Prénom : Jean
Âge : 25 ans
Email : jean.dupont@example.com
Majeur : true
```

Bonne chance !