# Exercice guidé — Véhicules

## Énoncé

Créez une hiérarchie de classes pour gérer différents types de véhicules.

### Classe parente : `Vehicule`

**Attributs** (`protected`) :
- `String marque`
- `String modele`
- `int annee`

**Constructeur** : `(String marque, String modele, int annee)`

**Méthodes** :
- `public void afficherInfos()` : affiche marque, modèle et année.
- `public void demarrer()` : affiche "Le véhicule démarre."

### Classe enfant : `Voiture` (extends Vehicule)

**Attribut supplémentaire** (`private`) :
- `int nbPortes`

**Constructeur** : `(String marque, String modele, int annee, int nbPortes)` qui appelle `super`.

**Méthodes** :
- `@Override public void afficherInfos()` : appelle `super.afficherInfos()` puis affiche le nombre de portes.
- `public void ouvrirCoffre()` : affiche "Ouverture du coffre."

### Classe enfant : `Camion` (extends Vehicule)

**Attribut supplémentaire** (`private`) :
- `double chargeMax` (en tonnes)

**Constructeur** : `(String marque, String modele, int annee, double chargeMax)` qui appelle `super`.

**Méthodes** :
- `@Override public void afficherInfos()` : appelle `super.afficherInfos()` puis affiche la charge max.
- `public void chargerMarchandise()` : affiche "Chargement de marchandise (max " + chargeMax + " tonnes)."

## Classe de test `Main`

Créez une classe `Main` qui :
1. Instancie une `Voiture` et un `Camion`.
2. Appelle `afficherInfos()` sur chacun.
3. Appelle `demarrer()` sur chacun.
4. Appelle les méthodes spécifiques (`ouvrirCoffre`, `chargerMarchandise`).

## Compilation et test

```bash
javac Vehicule.java Voiture.java Camion.java Main.java
java Main
```

Exemple de sortie attendue :

```
=== VOITURE ===
Marque : Toyota, Modèle : Corolla, Année : 2020
Portes : 4
Le véhicule démarre.
Ouverture du coffre.

=== CAMION ===
Marque : Renault, Modèle : Master, Année : 2018
Charge max : 3.5 tonnes
Le véhicule démarre.
Chargement de marchandise (max 3.5 tonnes).
```

---