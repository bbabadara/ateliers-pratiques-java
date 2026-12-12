# Exercice libre — Division sécurisée

## Énoncé

Écrivez un programme qui effectue une division de deux nombres saisis par l'utilisateur, avec gestion complète des erreurs.

Le programme doit :

1. Afficher `=== DIVISION SÉCURISÉE ===` ;
2. Demander le numérateur (entier) ;
3. Demander le dénominateur (entier) ;
4. Effectuer la division et afficher le résultat ;
5. Gérer les cas d'erreur suivants :
   - Si l'utilisateur saisit quelque chose qui n'est pas un entier : `Erreur : saisie invalide, veuillez entrer un nombre entier.` (attrapez `InputMismatchException`)
   - Si le dénominateur est zéro : `Erreur : division par zéro impossible.` (attrapez `ArithmeticException`)
6. Dans un bloc `finally`, afficher `Opération terminée.` et fermer le scanner.
7. Le programme doit continuer à fonctionner après une erreur (pas de crash).

## Contraintes

- Aucun squelette n'est fourni.
- Utilisez `Scanner` avec `nextInt()`.
- Attrapez séparément `InputMismatchException` et `ArithmeticException`.
- Après une erreur, consommez la saisie erronée avec `sc.nextLine()` pour vider le buffer du scanner avant de redemander (optionnel mais recommandé).

## Exemple d'exécution

```
=== DIVISION SÉCURISÉE ===
Numérateur : 10
Dénominateur : 0
Erreur : division par zéro impossible.
Opération terminée.

=== DIVISION SÉCURISÉE ===
Numérateur : abc
Erreur : saisie invalide, veuillez entrer un nombre entier.
Opération terminée.

=== DIVISION SÉCURISÉE ===
Numérateur : 15
Dénominateur : 3
Résultat : 5
Opération terminée.
```

Bonne chance !