# Atelier 14 — Persistance fichier (Console, Java pur)

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Lire et écrire un fichier texte avec `java.nio.file.Files` et `Paths` ;
2. Sauvegarder et charger des objets sous forme de texte (format CSV simple) ;
3. Intégrer la persistance dans l'architecture en couches (Repository fichier au lieu de Repository en mémoire) ;
4. Gérer les exceptions d'entrée/sortie (`IOException`) avec `try/catch` ou `throws`.

---

## 1. Lire et écrire un fichier avec `java.nio.file`

Depuis Java 7, l'API `java.nio.file` est la manière moderne de manipuler les fichiers.

### Écrire dans un fichier

```java
import java.nio.file.*;
import java.io.IOException;
import java.util.List;

Path chemin = Paths.get("livres.txt");
List<String> lignes = List.of("1984;George Orwell", "Le Petit Prince;Saint-Exupéry");
Files.write(chemin, lignes); // écrase le fichier s'il existe
```

### Lire un fichier

```java
List<String> lignes = Files.readAllLines(chemin);
for (String ligne : lignes) {
    System.out.println(ligne);
}
```

> `Files.readAllLines` et `Files.write` lancent une `IOException` (exception vérifiée). Vous devez l'attraper avec `try/catch` ou la déclarer avec `throws`.

---

## 2. Format CSV simple

Pour sauvegarder des objets, on peut utiliser un format texte simple avec un séparateur (par exemple `;`).

Exemple de fichier `livres.txt` :

```
1;1984;George Orwell;true
2;Le Petit Prince;Antoine de Saint-Exupéry;true
```

Chaque ligne représente un livre : `id;titre;auteur;disponible`.

---

## 3. Repository fichier : `LivreRepositoryFichier.java`

Au lieu de stocker les livres en mémoire (`ArrayList`), ce Repository les lit et les écrit dans un fichier.

```java
import java.nio.file.*;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class LivreRepositoryFichier {
    private final Path chemin;
    private int nextId = 1;

    public LivreRepositoryFichier(String nomFichier) {
        this.chemin = Paths.get(nomFichier);
        chargerDepuisFichier();
    }

    private void chargerDepuisFichier() {
        if (!Files.exists(chemin)) {
            return; // pas de fichier, on commence vide
        }
        try {
            List<String> lignes = Files.readAllLines(chemin);
            for (String ligne : lignes) {
                String[] parties = ligne.split(";");
                if (parties.length == 4) {
                    int id = Integer.parseInt(parties[0]);
                    String titre = parties[1];
                    String auteur = parties[2];
                    boolean disponible = Boolean.parseBoolean(parties[3]);
                    // On pourrait reconstruire un objet Livre ici
                    nextId = Math.max(nextId, id + 1);
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur de lecture du fichier : " + e.getMessage());
        }
    }

    public void sauvegarder(List<String> lignes) {
        try {
            Files.write(chemin, lignes);
        } catch (IOException e) {
            System.err.println("Erreur d'écriture du fichier : " + e.getMessage());
        }
    }

    public int getNextId() {
        return nextId++;
    }
}
```

---

## 4. Intégration dans l'architecture en couches

L'avantage de l'architecture en couches est que vous pouvez **remplacer le Repository en mémoire par un Repository fichier** sans modifier le Service ni le Menu.

| Avant | Après |
|-------|-------|
| `LivreRepository repository = new LivreRepository();` | `LivreRepository repository = new LivreRepositoryFichier("livres.txt");` |

Le Service continue d'appeler `repository.ajouter(livre)`, `repository.listerTous()`, etc. Seul l'implémentation interne change (fichier au lieu de liste en mémoire).

---

## 5. Exemple complet : service avec sauvegarde automatique

```java
public class LivreService {
    private final LivreRepository repository;

    public LivreService(LivreRepository repository) {
        this.repository = repository;
    }

    public void ajouterLivre(String titre, String auteur) {
        Livre livre = new Livre(repository.getNextId(), titre, auteur);
        repository.ajouter(livre);
        // Ici, le Repository fichier pourrait sauvegarder automatiquement après chaque ajout
    }
}
```

---

## 6. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Créer un `LivreRepositoryFichier` qui lit/écrit les livres dans un fichier `livres.txt`.

### Exercice libre

Voir le dossier `exercice-libre/`. Sauvegarder et charger les utilisateurs et les emprunts dans des fichiers séparés.

---