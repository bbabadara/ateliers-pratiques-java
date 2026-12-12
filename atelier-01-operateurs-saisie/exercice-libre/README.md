# Exercice libre — Calculatrice avec opérateurs logiques

## Énoncé

Écrivez un programme Java qui agit comme une calculatrice avancée en ligne de commande.

Le programme doit :

1. Afficher `=== CALCULATRICE AVANCÉE ===` ;
2. Demander le premier nombre (entier) ;
3. Demander le deuxième nombre (entier) ;
4. Demander l'opération parmi : `+`, `-`, `*`, `/`, `%` ;
5. Calculer le résultat selon l'opération ;
6. Pour la division `/`, vérifier que le diviseur n'est pas zéro. Si c'est le cas, afficher `Erreur : division par zéro` ;
7. Afficher si le résultat est pair ou impair (uniquement si l'opération est valide et que le résultat est un entier) ;
8. Afficher si le résultat est positif, négatif ou nul ;
9. Afficher `=== FIN ===`.

## Contraintes

- Aucun squelette n'est fourni.
- Utilisez `int` pour les nombres entiers.
- Utilisez un `switch` pour choisir l'opération.
- Utilisez des opérateurs logiques et de comparaison pour déterminer pair/impair et signe du résultat.
- Pour la division, effectuez une division entière (`/` entre deux `int` donne un `int`).

## Exemple d'exécution

```
=== CALCULATRICE AVANCÉE ===
Premier nombre : 10
Deuxième nombre : 3
Opération (+, -, *, /, %) : %
Résultat : 1
Le résultat est impair.
Le résultat est positif.
=== FIN ===
```

```
=== CALCULATRICE AVANCÉE ===
Premier nombre : 8
Deuxième nombre : 0
Opération (+, -, *, /, %) : /
Erreur : division par zéro
=== FIN ===
```

Bonne chance !