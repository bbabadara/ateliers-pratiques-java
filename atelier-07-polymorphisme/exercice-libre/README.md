# Exercice libre — Formes géométriques

## Énoncé

Concevez un programme de calcul de surface basé sur le polymorphisme, sans squelette fourni.

### Classe abstraite (ou classe parente) : `Forme`

**Attribut** (`protected`) :
- `String nom`

**Constructeur** : `(String nom)`

**Méthode abstraite ou à redéfinir** :
- `public double calculerSurface()` : retourne la surface (à implémenter dans chaque enfant)

**Méthode** :
- `public void afficher()` : affiche le nom et la surface

### Classe enfant : `Cercle` (extends Forme)

**Attribut** (`private`) :
- `double rayon`

**Constructeur** : `(double rayon)`

**Redéfinition** : `calculerSurface()` retourne `Math.PI * rayon * rayon`

### Classe enfant : `Rectangle` (extends Forme)

**Attributs** (`private`) :
- `double largeur`
- `double hauteur`

**Constructeur** : `(double largeur, double hauteur)`

**Redéfinition** : `calculerSurface()` retourne `largeur * hauteur`

## Classe de test `Main`

1. Créez un tableau `Forme[]` contenant un `Cercle(5)` et un `Rectangle(4, 6)`.
2. Parcourez le tableau et appelez `afficher()` sur chaque élément.
3. Calculez la surface totale de toutes les formes.
4. Affichez le résultat.

## Contraintes

- Aucun fichier n'est fourni : vous créez toutes les classes vous-même.
- Utilisez `@Override` pour `calculerSurface()`.
- Utilisez `Math.PI` pour le cercle.

## Exemple de sortie attendue

```
=== FORMES GÉOMÉTRIQUES ===
Cercle : surface = 78.54
Rectangle : surface = 24.00

Surface totale : 102.54
```

Bonne chance !