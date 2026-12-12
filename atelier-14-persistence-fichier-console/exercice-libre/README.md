# Exercice libre — Persistance complète (livres, utilisateurs, emprunts)

## Énoncé

Partant de l'exercice guidé, étendez la persistance à l'ensemble de l'application, sans squelette fourni.

## Besoins

1. **Livres** : déjà sauvegardés dans `livres.txt` (exercice guidé).
2. **Utilisateurs** : sauvegardés dans `utilisateurs.txt` avec le format `id;nom;prenom;email;role`.
3. **Emprunts** : sauvegardés dans `emprunts.txt` avec le format `id;utilisateurId;livreId;dateEmprunt;dateRetourPrevue;statut`.

## Fonctionnalités attendues

- Au démarrage, l'application charge les trois fichiers.
- Chaque ajout/modification/suppression met à jour le fichier correspondant immédiatement.
- Si un fichier n'existe pas encore, il est créé lors de la première sauvegarde.
- Gestion propre des `IOException` avec `try/catch`.

## Contraintes

- Aucun fichier n'est fourni : vous adaptez ou créez toutes les classes nécessaires.
- Respectez l'architecture en couches (Modèle / Repository / Service / Menu).
- Utilisez `java.nio.file.Files` pour la lecture/écriture.

## Exemple de structure attendue

```
livres.txt          -> 1;1984;George Orwell;true
utilisateurs.txt    -> 1;Dupont;Jean;jean@biblio.fr;LECTEUR
emprunts.txt        -> 1;1;1;2026-01-10;2026-01-24;EN_COURS
```

Bonne chance !