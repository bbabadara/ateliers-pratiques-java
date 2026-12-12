# Exercice guidé — Projet Bibliothèque console (partiel)

## Énoncé

Cet exercice vous donne un squelette partiel de l'application bibliothèque. Vous devez compléter les classes suivantes avec les `// TODO` :

### 1. `model/Role.java` (enum)
```java
public enum Role {
    ADMIN, BIBLIOTHECAIRE, LECTEUR
}
```

### 2. `model/Utilisateur.java`
```java
public class Utilisateur {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private Role role;

    // TODO : Constructeur, getters, setters, toString()
}
```

### 3. `model/Livre.java`
```java
public class Livre {
    private int id;
    private String isbn;
    private String titre;
    private String auteur;
    private int categorieId;
    private int quantite;
    private boolean disponible;

    // TODO : Constructeur, getters, setters, toString()
}
```

### 4. `repository/LivreRepositoryFichier.java`
```java
import java.nio.file.*;
import java.io.IOException;
import java.util.*;

public class LivreRepositoryFichier {
    private final Path chemin;
    private List<Livre> livres = new ArrayList<>();
    private int nextId = 1;

    // TODO : Constructeur, chargerDepuisFichier(), sauvegarderDansFichier(),
    //        ajouter(), listerTous(), trouverParId(), supprimer(), modifier()
}
```

### 5. `service/LivreService.java`
```java
public class LivreService {
    private final LivreRepositoryFichier repository;

    // TODO : Constructeur, ajouterLivre(), listerLivres(), emprunterLivre(),
    //        retournerLivre(), rechercherParTitre()
}
```

### 6. `menu/LibraryMenu.java`
```java
public class LibraryMenu {
    // TODO : Authentification, menu principal par rôle, sous-menus livres/utilisateurs/emprunts
}
```

### 7. `Main.java`
```java
public class Main {
    public static void main(String[] args) {
        // TODO : Assembler repository, services, menu et lancer
    }
}
```

## Règles métier à implémenter

- Un lecteur ne peut pas avoir plus de 3 emprunts `EN_COURS`.
- Un livre dont `quantite == 0` n'est pas empruntable.
- Lors d'un retour, remettre `disponible = true` si la quantité remonte.

## Compilation

Tous les fichiers sont dans le même dossier (ou sous-dossiers `model/`, `repository/`, `service/`, `menu/`). Compilez avec :

```bash
javac model/*.java repository/*.java service/*.java menu/*.java Main.java
java Main
```

---