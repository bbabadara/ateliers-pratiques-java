# Exercice libre — Gestionnaire de nombres

## Énoncé

Écrivez un programme Java qui permet de gérer dynamiquement une liste de nombres entiers via un menu texte.

Le programme doit proposer les options suivantes :

1. Ajouter un nombre à la liste
2. Afficher tous les nombres
3. Afficher la moyenne
4. Afficher le maximum
5. Afficher le minimum
6. Quitter

## Contraintes

- Aucun squelette n'est fourni.
- Vous devez utiliser un **tableau de taille fixe** (par exemple `int[] nombres = new int[100]`) et une variable pour suivre le nombre d'éléments actuellement stockés. Vous n'avez pas le droit d'utiliser `java.util.ArrayList` dans cet exercice libre.
- Utilisez une boucle `while` pour le menu principal (tant que l'utilisateur ne choisit pas "Quitter").
- Pour chaque option, créez une méthode dédiée (par exemple `afficherMoyenne(int[] t, int taille)`, `trouverMaximum(int[] t, int taille)`, etc.).
- Gérer le cas où la liste est vide (afficher `Liste vide` au lieu de planter).

## Exemple d'exécution

```
=== GESTIONNAIRE DE NOMBRES ===
1. Ajouter un nombre
2. Afficher tous les nombres
3. Afficher la moyenne
4. Afficher le maximum
5. Afficher le minimum
6. Quitter
Votre choix : 1
Entrez un nombre : 10
Nombre ajouté avec succès.

1. Ajouter un nombre
2. Afficher tous les nombres
3. Afficher la moyenne
4. Afficher le maximum
5. Afficher le minimum
6. Quitter
Votre choix : 1
Entrez un nombre : 25
Nombre ajouté avec succès.

1. Ajouter un nombre
2. Afficher tous les nombres
3. Afficher la moyenne
4. Afficher le maximum
5. Afficher le minimum
6. Quitter
Votre choix : 2
Nombres : 10, 25

1. Ajouter un nombre
...
Votre choix : 6
=== FIN ===
```

Bonne chance !