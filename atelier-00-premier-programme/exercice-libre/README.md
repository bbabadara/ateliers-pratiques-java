# Exercice libre — Calculatrice simple

## Énoncé

Écrivez un programme Java qui fonctionne comme une calculatrice de base.

Le programme doit :

1. Afficher `=== CALCULATRICE ===` ;
2. Demander le premier nombre (décimal possible) ;
3. Demander l'opération souhaitée parmi `+`, `-`, `*`, `/` ;
4. Demander le deuxième nombre ;
5. Calculer et afficher le résultat ;
6. Si l'utilisateur choisit `/` et que le deuxième nombre est `0`, afficher `Erreur : division par zéro impossible` au lieu du résultat ;
7. Afficher `=== FIN ===`.

## Contraintes

- Aucun squelette n'est fourni : vous devez créer la classe et la méthode `main` vous-même.
- Utilisez `double` pour les nombres afin de supporter les décimales.
- Utilisez un `switch` ou des `if/else` pour choisir l'opération.
- Aucune bibliothèque extérieure n'est autorisée (seul `java.util.Scanner` pour la saisie).

## Exemple d'exécution

```
=== CALCULATRICE ===
Premier nombre : 10
Opération (+, -, *, /) : /
Deuxième nombre : 0
Erreur : division par zéro impossible
=== FIN ===
```

```
=== CALCULATRICE ===
Premier nombre : 7.5
Opération (+, -, *, /) : *
Deuxième nombre : 2
Résultat : 15.0
=== FIN ===
```

Bonne chance !