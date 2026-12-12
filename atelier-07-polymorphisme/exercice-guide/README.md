# Exercice guidé — Animaux polymorphes

## Énoncé

Créez un programme qui manipule un tableau d'animaux de types différents via le polymorphisme.

### Classe `Animal`

**Attributs** (`protected`) :
- `String nom`

**Constructeur** : `(String nom)`

**Méthodes** :
- `public void faireDuBruit()` : affiche `nom + " fait un bruit générique."`
- `public void deplacer()` : affiche `nom + " se déplace."`

### Classe `Chien` (extends Animal)

**Constructeur** : `(String nom)` appelant `super`

**Redéfinition** :
- `@Override public void faireDuBruit()` : affiche `nom + " dit : Wouaf !"`

**Méthode spécifique** :
- `public void rapporter()` : affiche `nom + " rapporte la balle."`

### Classe `Chat` (extends Animal)

**Constructeur** : `(String nom)` appelant `super`

**Redéfinition** :
- `@Override public void faireDuBruit()` : affiche `nom + " dit : Miaou !"`

**Méthode spécifique** :
- `public void griffer()` : affiche `nom + " griffe le canapé."`

## Classe de test `Main`

1. Créez un tableau `Animal[] animaux` contenant : un `Chien("Rex")`, un `Chat("Minou")`, un `Chien("Buddy")`.
2. Parcourez le tableau et appelez `faireDuBruit()` sur chaque élément (polymorphisme).
3. Pour chaque élément, testez avec `instanceof` :
   - Si c'est un `Chien`, castez et appelez `rapporter()`.
   - Si c'est un `Chat`, castez et appelez `griffer()`.
4. Testez aussi un casting direct sur un objet `Animal` qui est en réalité un `Chien`.

## Compilation et test

```bash
javac Animal.java Chien.java Chat.java Main.java
java Main
```

Exemple de sortie attendue :

```
=== POLYMORPHISME ===
Rex dit : Wouaf !
Minou dit : Miaou !
Buddy dit : Wouaf !

=== INSTANCIATION ET CAST ===
Rex rapporte la balle.
Minou griffe le canapé.
Buddy rapporte la balle.

Test cast direct :
Max dit : Wouaf !
Max rapporte la balle.
```

---