# Exercice libre — Bibliothèque complète (console)

## Énoncé

Concevez entièrement, sans aucun squelette fourni, une application de gestion de bibliothèque en Java pur avec menu console.

## Spécifications fonctionnelles

### Entités
- Utilisateur (id, nom, prenom, email, role)
- Livre (id, isbn, titre, auteur, categorie, quantite)
- Categorie (id, libelle)
- Emprunt (id, utilisateurId, livreId, dateEmprunt, dateRetourPrevue, dateRetour, statut)

### Rôles
- **ADMIN** : gestion utilisateurs, livres, catégories, statistiques
- **BIBLIOTHECAIRE** : gestion livres, catégories, emprunts, retours
- **LECTEUR** : consulter livres, emprunter (max 3), retourner, historique

### Règles métier
- Max 3 emprunts simultanés par lecteur.
- Livre indisponible (quantité 0) ne peut pas être emprunté.
- Pas d'emprunt du même livre deux fois en simultané.
- Retour = remise en stock.

### Persistance
- Tous les fichiers de données doivent être persistés sur disque (CSV via `java.nio.file.Files`).
- Rechargement automatique au démarrage.

## Contraintes

- Aucun fichier n'est fourni : créez toutes les classes, packages et fichiers vous-même.
- Respectez strictement l'architecture en couches (Modèle / Repository / Service / Menu).
- Aucun framework (pas de Spring, pas de Maven) pour cet exercice.
- JDK 21+ uniquement.

## Livrable attendu

Un dossier contenant toutes les classes `.java`, compilables avec `javac *.java` (ou par package), et exécutables avec `java Main`.

Bonne chance !