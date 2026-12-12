# Atelier 13 — Architecture en couches (Console, Java pur)

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Comprendre le principe de l'**architecture en couches** (Modèle / DAO / Service / Présentation) ;
2. Séparer les responsabilités : accès aux données, logique métier, interface utilisateur ;
3. Construire un **menu console** avec `Scanner` et une boucle `while` ;
4. Faire communiquer les couches entre elles sans aucun framework (pas de Spring, pas de Maven) ;
5. Comprendre pourquoi cette séparation prépare l'arrivée de Spring (IoC, injection de dépendances).

---

## 1. Pourquoi une architecture en couches ?

Sans séparation, tout le code est mélangé dans une seule classe `Main` : saisie utilisateur, calculs, accès aux données. Cela devient rapidement impossible à maintenir.

L'architecture en couches divise l'application en quatre couches distinctes :

| Couche | Rôle | Exemple de classe |
|--------|------|-------------------|
| **Modèle (Entités)** | Représente les données métier | `Livre`, `Utilisateur` |
| **DAO / Repository** | Accès aux données (ici en mémoire) | `LivreRepository` |
| **Service** | Logique métier, règles, orchestration | `LivreService` |
| **Présentation (Menu)** | Saisie utilisateur, affichage, `Scanner` | `LibraryMenu` |

**Règles d'or :**
- Le **Menu** ne parle qu'au **Service** (jamais directement au Repository).
- Le **Service** ne parle qu'au **Repository** (pour les données) et contient la logique.
- Le **Repository** ne connaît ni le Service ni le Menu.

---

## 2. Détail des couches avec un exemple : Livre

### Couche Modèle : `Livre.java`

```java
public class Livre {
    private int id;
    private String titre;
    private String auteur;
    private boolean disponible;

    public Livre(int id, String titre, String auteur) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.disponible = true;
    }

    // Getters et setters
    public int getId() { return id; }
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return id + " - " + titre + " par " + auteur + " (" + (disponible ? "Disponible" : "Indisponible") + ")";
    }
}
```

### Couche DAO / Repository : `LivreRepository.java`

Le Repository stocke les données en mémoire (un `ArrayList`). Il sait **ajouter, lister, chercher par ID, et supprimer**.

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LivreRepository {
    private final List<Livre> livres = new ArrayList<>();
    private int nextId = 1;

    public void ajouter(Livre livre) {
        livre = new Livre(nextId++, livre.getTitre(), livre.getAuteur());
        livres.add(livre);
    }

    public List<Livre> listerTous() {
        return new ArrayList<>(livres); // retourne une copie pour protéger la liste interne
    }

    public Optional<Livre> trouverParId(int id) {
        return livres.stream()
                     .filter(l -> l.getId() == id)
                     .findFirst();
    }

    public boolean supprimer(int id) {
        return livres.removeIf(l -> l.getId() == id);
    }
}
```

> `Optional<Livre>` est utilisé pour exprimer explicitement qu'un livre peut ne pas être trouvé.

### Couche Service : `LivreService.java`

Le Service contient la **logique métier**. Il utilise le Repository pour accéder aux données.

```java
import java.util.List;
import java.util.Optional;

public class LivreService {
    private final LivreRepository repository;

    // Injection de dépendance manuelle via le constructeur (préparation à Spring)
    public LivreService(LivreRepository repository) {
        this.repository = repository;
    }

    public void ajouterLivre(String titre, String auteur) {
        if (titre == null || titre.trim().isEmpty()) {
            throw new IllegalArgumentException("Le titre ne peut pas être vide.");
        }
        Livre livre = new Livre(0, titre, auteur);
        repository.ajouter(livre);
        System.out.println("Livre ajouté avec succès (ID attribué automatiquement).");
    }

    public List<Livre> listerLivres() {
        return repository.listerTous();
    }

    public boolean emprunterLivre(int id) {
        Optional<Livre> opt = repository.trouverParId(id);
        if (opt.isEmpty()) {
            System.out.println("Livre introuvable.");
            return false;
        }
        Livre livre = opt.get();
        if (!livre.isDisponible()) {
            System.out.println("Ce livre est déjà emprunté.");
            return false;
        }
        livre.setDisponible(false);
        System.out.println("Livre emprunté avec succès !");
        return true;
    }

    public boolean retournerLivre(int id) {
        Optional<Livre> opt = repository.trouverParId(id);
        if (opt.isEmpty()) {
            System.out.println("Livre introuvable.");
            return false;
        }
        Livre livre = opt.get();
        livre.setDisponible(true);
        System.out.println("Livre retourné avec succès !");
        return true;
    }
}
```

### Couche Présentation : `LibraryMenu.java`

Le Menu fait la saisie utilisateur avec `Scanner` et appelle le Service. Il ne connaît pas le Repository.

```java
import java.util.List;
import java.util.Scanner;

public class LibraryMenu {
    private final LivreService service;
    private final Scanner sc = new Scanner(System.in);

    public LibraryMenu(LivreService service) {
        this.service = service;
    }

    public void demarrer() {
        int choix = -1;
        while (choix != 0) {
            afficherMenu();
            System.out.print("Votre choix : ");
            choix = lireEntier();

            switch (choix) {
                case 1 -> ajouterLivre();
                case 2 -> listerLivres();
                case 3 -> emprunterLivre();
                case 4 -> retournerLivre();
                case 5 -> supprimerLivre();
                case 0 -> System.out.println("Au revoir !");
                default -> System.out.println("Choix invalide.");
            }
        }
        sc.close();
    }

    private void afficherMenu() {
        System.out.println("\n=== BIBLIOTHÈQUE (Menu Console) ===");
        System.out.println("1. Ajouter un livre");
        System.out.println("2. Lister les livres");
        System.out.println("3. Emprunter un livre");
        System.out.println("4. Retourner un livre");
        System.out.println("5. Supprimer un livre");
        System.out.println("0. Quitter");
    }

    private void ajouterLivre() {
        System.out.print("Titre : ");
        String titre = sc.nextLine();
        System.out.print("Auteur : ");
        String auteur = sc.nextLine();
        service.ajouterLivre(titre, auteur);
    }

    private void listerLivres() {
        List<Livre> livres = service.listerLivres();
        if (livres.isEmpty()) {
            System.out.println("Aucun livre dans la bibliothèque.");
        } else {
            System.out.println("\n--- Liste des livres ---");
            for (Livre l : livres) {
                System.out.println(l);
            }
        }
    }

    private void emprunterLivre() {
        System.out.print("ID du livre à emprunter : ");
        int id = lireEntier();
        service.emprunterLivre(id);
    }

    private void retournerLivre() {
        System.out.print("ID du livre à retourner : ");
        int id = lireEntier();
        service.retournerLivre(id);
    }

    private void supprimerLivre() {
        System.out.print("ID du livre à supprimer : ");
        int id = lireEntier();
        if (service.supprimerLivre(id)) { // à ajouter dans LivreService si nécessaire
            System.out.println("Livre supprimé.");
        } else {
            System.out.println("Livre introuvable.");
        }
    }

    private int lireEntier() {
        while (!sc.hasNextInt()) {
            System.out.print("Veuillez entrer un nombre entier : ");
            sc.next(); // vide le token invalide
        }
        int valeur = sc.nextInt();
        sc.nextLine(); // consomme le retour à la ligne
        return valeur;
    }
}
```

### Point d'entrée : `Main.java`

```java
public class Main {
    public static void main(String[] args) {
        // Instanciation des couches (ordre inverse des dépendances)
        LivreRepository repository = new LivreRepository();
        LivreService service = new LivreService(repository);
        LibraryMenu menu = new LibraryMenu(service);

        // Données de test
        service.ajouterLivre("1984", "George Orwell");
        service.ajouterLivre("Le Petit Prince", "Antoine de Saint-Exupéry");

        // Lancement du menu
        menu.demarrer();
    }
}
```

---

## 3. Flux de données

```
Utilisateur
     ↓ (saisie)
LibraryMenu (Présentation)
     ↓ (appel de méthode)
LivreService (Logique métier)
     ↓ (appel de méthode)
LivreRepository (Données en mémoire)
     ↓ (retour)
LivreService → LibraryMenu → Utilisateur (affichage)
```

---

## 4. Préparation à Spring

Remarquez que dans `LivreService` et `LibraryMenu`, les dépendances sont injectées via le **constructeur** :

```java
public LivreService(LivreRepository repository) { ... }
public LibraryMenu(LivreService service) { ... }
```

C'est exactement ce que fait **Spring** avec `@Autowired` ou l'injection par constructeur. À l'atelier 16, vous verrez que Spring crée ces objets automatiquement et injecte les dépendances pour vous.

---

## 5. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Vous devez compléter les quatre couches (Livre, LivreRepository, LivreService, LibraryMenu) avec un squelette déjà préparé.

### Exercice libre

Voir le dossier `exercice-libre/`. Ajoutez la gestion des utilisateurs et des rôles (Admin, Bibliothécaire, Lecteur) avec vérification des droits dans le menu.

---