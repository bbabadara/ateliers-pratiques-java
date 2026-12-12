# Atelier 15 — Projet Bibliothèque complet (Console, Java pur)

## Objectifs

À la fin de cet atelier, vous aurez construit une **application complète de gestion de bibliothèque** en Java pur, avec :

1. Une architecture en couches propre (Modèle / Repository / Service / Menu) ;
2. La gestion des utilisateurs, rôles, livres, catégories et emprunts ;
3. Des règles métier (max 3 emprunts par lecteur, livre indisponible, pas de doublon) ;
4. Une persistance fichier (`livres.txt`, `utilisateurs.txt`, `emprunts.txt`) ;
5. Un menu console interactif avec authentification et contrôle d'accès par rôle.

C'est l'équivalent du dossier `bibliotheque/` du cours PHP, mais en **Java pur + console**, avant l'arrivée de Spring.

---

## 1. Modèle de données (Entités)

| Entité | Attributs |
|--------|-----------|
| `Utilisateur` | id, nom, prenom, email, password, role (ADMIN/BIBLIOTHECAIRE/LECTEUR) |
| `Livre` | id, isbn, titre, auteur, categorieId, quantite, disponible |
| `Categorie` | id, libelle, description |
| `Emprunt` | id, utilisateurId, livreId, dateEmprunt, dateRetourPrevue, dateRetour, statut (EN_COURS/RETOURNE) |

---

## 2. Règles métier (dans les Services)

- Un **lecteur** ne peut pas emprunter plus de 3 livres simultanément.
- On ne peut pas emprunter un livre indisponible.
- On ne peut pas emprunter le même livre deux fois en même temps.
- Lors d'un emprunt : la quantité disponible diminue.
- Lors d'un retour : la quantité disponible augmente.
- Seul un **ADMIN** peut gérer les utilisateurs.
- Seul un **ADMIN** ou **BIBLIOTHECAIRE** peut gérer les livres et catégories.

---

## 3. Architecture attendue

```
bibliotheque-console/
├── model/
│   ├── Utilisateur.java
│   ├── Role.java (enum)
│   ├── Livre.java
│   ├── Categorie.java
│   └── Emprunt.java
├── repository/
│   ├── UtilisateurRepository.java
│   ├── LivreRepository.java
│   ├── CategorieRepository.java
│   └── EmpruntRepository.java
├── service/
│   ├── UtilisateurService.java
│   ├── LivreService.java
│   ├── CategorieService.java
│   └── EmpruntService.java
├── menu/
│   ├── LibraryMenu.java (menu principal)
│   ├── MenuUtilisateur.java
│   ├── MenuLivre.java
│   └── MenuEmprunt.java
└── Main.java (point d'entrée)
```

Tous les Repository utilisent la persistance fichier (`java.nio.file.Files`, format CSV).

---

## 4. Menu principal

Au lancement, l'utilisateur doit s'authentifier (email). Selon son rôle, le menu affiche différentes options :

### Lecteur
1. Consulter les livres
2. Rechercher un livre
3. Emprunter un livre
4. Retourner un livre
5. Mon historique d'emprunts
0. Déconnexion

### Bibliothécaire
1. Gérer les livres (ajouter, modifier, supprimer, lister)
2. Gérer les catégories
3. Gérer les emprunts (lister, valider un retour)
4. Statistiques simples
0. Déconnexion

### Administrateur
1. Gérer les utilisateurs (ajouter, modifier, supprimer, lister)
2. Gérer les livres
3. Gérer les catégories
4. Statistiques complètes
0. Déconnexion

---

## 5. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Vous y trouverez un squelette partiel avec les classes principales et les TODO à compléter.

### Exercice libre

Voir le dossier `exercice-libre/`. Énoncé ouvert : vous devez concevoir l'application complète vous-même, avec persistance, règles métier et menu par rôle.

---