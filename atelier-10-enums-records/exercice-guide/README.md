# Exercice guidé — Catalogue de livres avec Enum et Record

## Énoncé

Créez une enum `CategorieLivre`, un record `LivreInfo`, et utilisez `StringBuilder` pour construire un résumé.

### Enum `CategorieLivre`

Déclarez une enum avec les constantes suivantes, chacune ayant un `libelle` et un `tauxTva` :

- `ROMAN("Roman", 0.055)`
- `BD("Bande dessinée", 0.055)`
- `ESSAI("Essai", 0.20)`
- `MANGA("Manga", 0.055)`

Chaque constante a :
- un champ `private final String libelle`
- un champ `private final double tauxTva`
- un constructeur privé
- des getters `getLibelle()` et `getTauxTva()`

### Record `LivreInfo`

Déclarez un record avec :
- `String titre`
- `CategorieLivre categorie`
- `double prixHt`

### Classe de test `Main`

1. Créez un `LivreInfo` avec des valeurs de votre choix.
2. Calculez le prix TTC : `prixHt * (1 + categorie.getTauxTva())`.
3. Utilisez un `StringBuilder` pour construire une chaîne de résumé :
   ```
   Titre: [titre]
   Catégorie: [libelle]
   Prix HT: [prixHt] €
   Prix TTC: [prixTtc] €
   ```
4. Affichez le résumé.

## Compilation et test

```bash
javac CategorieLivre.java LivreInfo.java Main.java
java Main
```

Exemple de sortie attendue :

```
=== RÉSUMÉ DU LIVRE ===
Titre: 1984
Catégorie: Roman
Prix HT: 12.00 €
Prix TTC: 12.66 €
=======================
```

---