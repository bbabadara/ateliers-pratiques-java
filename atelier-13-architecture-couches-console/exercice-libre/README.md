# Exercice libre — Utilisateurs et rôles (console)

## Énoncé

Partant de l'application de bibliothèque en couches (atelier guidé), ajoutez la gestion des utilisateurs et des rôles, sans squelette fourni.

## Nouveaux besoins

### Utilisateur

Un utilisateur possède :
- `id`, `nom`, `prenom`, `email`, `role` (ADMIN, BIBLIOTHECAIRE, LECTEUR)

### Rôles et droits

| Rôle | Peut ajouter un livre | Peut emprunter | Peut supprimer |
|------|----------------------|----------------|----------------|
| ADMIN | ✅ | ✅ | ✅ |
| BIBLIOTHECAIRE | ✅ | ✅ | ❌ |
| LECTEUR | ❌ | ✅ | ❌ |

### Authentification simple

Au démarrage du menu, l'utilisateur doit saisir son email. L'application cherche l'utilisateur correspondant dans un `UtilisateurRepository` (en mémoire). Si trouvé, le menu affiche les options selon son rôle. Sinon, message d'erreur.

## Contraintes

- Aucun fichier n'est fourni : vous créez `Utilisateur.java`, `UtilisateurRepository.java`, `UtilisateurService.java` (ou modifiez les existants) et adaptez `LibraryMenu.java`.
- Respectez l'architecture en couches : le menu ne parle qu'au service, le service au repository.
- Utilisez une `enum Role { ADMIN, BIBLIOTHECAIRE, LECTEUR }`.
- Seul un ADMIN peut supprimer un livre.
- Un LECTEUR ne peut pas ajouter de livre.

## Exemple de session attendue

```
Email : admin@biblio.fr
Connexion réussie (ADMIN).

=== BIBLIOTHÈQUE ===
1. Ajouter un livre
2. Lister les livres
3. Emprunter un livre
4. Retourner un livre
5. Supprimer un livre (réservé ADMIN)
0. Quitter
Votre choix : ...
```

Bonne chance !