# Exercice guidé — Bibliothèque en couches (console)

## Énoncé

Complétez une application de bibliothèque organisée en quatre couches, avec un menu console.

## Structure des couches

| Fichier | Couche | Rôle |
|---------|--------|------|
| `Livre.java` | Modèle | Entité Livre |
| `LivreRepository.java` | DAO / Repository | Stockage en mémoire (`ArrayList`) |
| `LivreService.java` | Service | Logique métier (ajout, emprunt, retour) |
| `LibraryMenu.java` | Présentation | Menu texte avec `Scanner` |
| `Main.java` | Point d'entrée | Assemble les couches |

## Squelette de `Livre.java`

```java
public class Livre {
    private int id;
    private String titre;
    private String auteur;
    private boolean disponible;

    // TODO 1 : Constructeur (int id, String titre, String auteur)

    // TODO 2 : Getters (getId, getTitre, getAuteur, isDisponible)

    // TODO 3 : Setter setDisponible(boolean)

    // TODO 4 : toString()
}
```

## Squelette de `LivreRepository.java`

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LivreRepository {
    private final List<Livre> livres = new ArrayList<>();
    private int nextId = 1;

    // TODO 1 : Méthode ajouter(Livre livre) qui assigne un id et ajoute à la liste

    // TODO 2 : Méthode listerTous() retournant une copie de la liste

    // TODO 3 : Méthode trouverParId(int id) retournant Optional<Livre>

    // TODO 4 : Méthode supprimer(int id) retournant boolean
}
```

## Squelette de `LivreService.java`

```java
import java.util.List;
import java.util.Optional;

public class LivreService {
    private final LivreRepository repository;

    // TODO 1 : Constructeur prenant LivreRepository en paramètre

    // TODO 2 : Méthode ajouterLivre(String titre, String auteur) avec validation (titre non vide)

    // TODO 3 : Méthode listerLivres() retournant List<Livre>

    // TODO 4 : Méthode emprunterLivre(int id) avec vérification de disponibilité

    // TODO 5 : Méthode retournerLivre(int id)
}
```

## Squelette de `LibraryMenu.java`

```java
import java.util.List;
import java.util.Scanner;

public class LibraryMenu {
    private final LivreService service;
    private final Scanner sc = new Scanner(System.in);

    // TODO 1 : Constructeur prenant LivreService

    // TODO 2 : Méthode demarrer() avec boucle while et switch (choix 1-5, 0 pour quitter)

    // TODO 3 : Méthode privée afficherMenu()

    // TODO 4 : Méthode privée ajouterLivre() (saisie titre + auteur)

    // TODO 5 : Méthode privée listerLivres() (afficher la liste)

    // TODO 6 : Méthode privée emprunterLivre() (saisie ID)

    // TODO 7 : Méthode privée retournerLivre() (saisie ID)

    // TODO 8 : Méthode privée supprimerLivre() (saisie ID, appel service)

    // TODO 9 : Méthode privée lireEntier() avec gestion d'erreur de saisie
}
```

## Squelette de `Main.java`

```java
public class Main {
    public static void main(String[] args) {
        // TODO 1 : Instancier LivreRepository

        // TODO 2 : Instancier LivreService avec le repository

        // TODO 3 : Instancier LibraryMenu avec le service

        // TODO 4 : Ajouter 2 livres de test via le service

        // TODO 5 : Lancer menu.demarrer()
    }
}
```

## Compilation et test

Tous les fichiers sont dans le même dossier. Compilez tout :

```bash
javac *.java
java Main
```

Exemple de session attendue :

```
=== BIBLIOTHÈQUE (Menu Console) ===
1. Ajouter un livre
2. Lister les livres
3. Emprunter un livre
4. Retourner un livre
5. Supprimer un livre
0. Quitter
Votre choix : 2

--- Liste des livres ---
1 - 1984 par George Orwell (Disponible)
2 - Le Petit Prince par Antoine de Saint-Exupéry (Disponible)

Votre choix : 3
ID du livre à emprunter : 1
Livre emprunté avec succès !

Votre choix : 0
Au revoir !
```

---