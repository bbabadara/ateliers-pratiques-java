# Exercice guidé — Repository fichier pour les livres

## Énoncé

Créez un `LivreRepositoryFichier` qui persiste les livres dans un fichier texte `livres.txt`, et intégrez-le dans l'architecture en couches.

## Format du fichier

Chaque ligne du fichier `livres.txt` représente un livre au format CSV :

```
id;titre;auteur;disponible
```

Exemple :

```
1;1984;George Orwell;true
2;Le Petit Prince;Antoine de Saint-Exupéry;true
```

## Classes à créer

### `LivreRepositoryFichier.java`

Doit implémenter (ou remplacer) la même interface que `LivreRepository` :

- `ajouter(Livre livre)` : ajoute le livre et sauvegarde immédiatement dans le fichier.
- `listerTous()` : lit le fichier et retourne la liste des livres.
- `trouverParId(int id)` : lit le fichier et cherche le livre.
- `supprimer(int id)` : lit le fichier, retire le livre, réécrit le fichier.

### Méthodes privées utiles

- `chargerDepuisFichier()` : lit toutes les lignes, les parse en objets `Livre`.
- `sauvegarderDansFichier(List<Livre> livres)` : écrit tous les livres dans le fichier (écrase l'ancien contenu).

## Classe de test `Main.java`

1. Instanciez un `LivreRepositoryFichier("livres.txt")`.
2. Instanciez un `LivreService` avec ce repository.
3. Instanciez un `LibraryMenu` avec ce service.
4. Ajoutez des livres via le menu.
5. Quittez le programme, relancez-le : les livres doivent encore être là (persistance).

## Compilation et test

```bash
javac Livre.java LivreRepositoryFichier.java LivreService.java LibraryMenu.java Main.java
java Main
```

## Vérification

Après avoir ajouté des livres et quitté, ouvrez le fichier `livres.txt` avec un éditeur de texte : vous devez y voir vos livres au format CSV.

---