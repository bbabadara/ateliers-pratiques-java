# Exercice libre — Factoriel et suite de Fibonacci

## Énoncé

Écrivez un programme Java qui propose un petit menu à l'utilisateur avec deux options :

1. Calculer le factoriel d'un nombre
2. Afficher les N premiers termes de la suite de Fibonacci

Le programme doit :

1. Afficher `=== MATH UTILS ===` ;
2. Afficher le menu avec les deux options ;
3. Lire le choix de l'utilisateur ;
4. Selon le choix :
   - **Factoriel** : demander un entier `n` (≥ 0), calculer `n!` et afficher le résultat. Gérer le cas `n = 0` (résultat : 1).
   - **Fibonacci** : demander un entier `n` (≥ 1), afficher les `n` premiers termes de la suite : 0, 1, 1, 2, 3, 5, 8, ...
5. Afficher `=== FIN ===`.

## Contraintes

- Aucun squelette n'est fourni.
- Utilisez une boucle `for` ou `while` pour le calcul.
- Pour le factoriel, utilisez `long` au lieu de `int` pour supporter des nombres plus grands.
- Aucune méthode de la classe `Math` n'est autorisée pour le calcul lui-même (vous devez écrire la boucle).

## Exemple d'exécution (option 1)

```
=== MATH UTILS ===
1. Factoriel d'un nombre
2. Suite de Fibonacci
Votre choix : 1
Entrez un nombre (n >= 0) : 5
5! = 120
=== FIN ===
```

## Exemple d'exécution (option 2)

```
=== MATH UTILS ===
1. Factoriel d'un nombre
2. Suite de Fibonacci
Votre choix : 2
Combien de termes voulez-vous afficher ? : 8
0 1 1 2 3 5 8 13
=== FIN ===
```

Bonne chance !