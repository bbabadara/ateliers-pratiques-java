# Exercice guidé — Livre affichable et sauvegardable

## Énoncé

Créez deux interfaces et une classe `Livre` qui les implémente toutes les deux.

### Interface `Affichable`

- Méthode abstraite : `void afficher()`
- Méthode `default` : `void afficherAvecSeparateur()` qui affiche une ligne de séparateur, puis appelle `afficher()`, puis une ligne de séparateur.

```java
public interface Affichable {
    void afficher();

    default void afficherAvecSeparateur() {
        System.out.println("------------------------");
        afficher();
        System.out.println("------------------------");
    }
}
```

### Interface `Sauvegardable`

- Méthode abstraite : `String sauvegarder()` qui retourne une chaîne représentant l'objet sous forme texte (ex: CSV).

### Classe `Livre implements Affichable, Sauvegardable`

**Attributs** (`private`) :
- `String titre`
- `String auteur`
- `int annee`

**Constructeur** : `(String titre, String auteur, int annee)`

**Implémentations** :
- `afficher()` : affiche `Titre: [titre] - Auteur: [auteur] - Année: [annee]`
- `sauvegarder()` : retourne `titre;auteur;annee`

## Classe de test `Main`

1. Créez un `Livre`.
2. Appelez `afficher()`.
3. Appelez `afficherAvecSeparateur()` (méthode default de l'interface).
4. Affichez le résultat de `sauvegarder()`.
5. Testez le polymorphisme par interface : `Affichable a = monLivre; a.afficher();`

## Compilation et test

```bash
javac Affichable.java Sauvegardable.java Livre.java Main.java
java Main
```

Exemple de sortie attendue :

```
=== AFFICHAGE SIMPLE ===
Titre: 1984 - Auteur: George Orwell - Année: 1949

=== AFFICHAGE AVEC SÉPARATEUR ===
------------------------
Titre: 1984 - Auteur: George Orwell - Année: 1949
------------------------

=== SAUVEGARDE ===
1984;George Orwell;1949

=== POLYMORPHISME PAR INTERFACE ===
Titre: 1984 - Auteur: George Orwell - Année: 1949
```

---