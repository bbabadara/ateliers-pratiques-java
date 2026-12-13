# Quiz — Atelier 14 : Persistance fichier (Console)

## Questions

**Q1.** Quel package Java permet de lire et écrire des fichiers de manière moderne ?
- [ ] `java.io` uniquement
- [ ] `java.nio.file`
- [ ] `java.net`
- [ ] `java.lang`

**Q2.** Quelle classe lit tout le contenu d'un fichier texte en une fois ?
- [ ] `Files.readAllLines()`
- [ ] `Files.write()`
- [ ] `Files.move()`
- [ ] `Files.delete()`

**Q3.** Quel format est souvent utilisé pour sauvegarder des objets sous forme de texte ligne par ligne ?
- [ ] XML
- [ ] CSV (valeurs séparées par des virgules)
- [ ] JSON uniquement
- [ ] HTML

**Q4.** Quelle exception est lancée en cas d'erreur d'entrée/sortie ?
- [ ] `NullPointerException`
- [ ] `IOException`
- [ ] `ArrayIndexOutOfBoundsException`
- [ ] `ClassCastException`

**Q5.** Quel est l'avantage de remplacer un Repository en mémoire par un Repository fichier ?
- [ ] Les données sont persistantes (conservées après l'arrêt du programme)
- [ ] Le programme s'exécute plus vite
- [ ] Le code est plus court
- [ ] Il n'y a pas d'avantage

---

## Corrigé

| Question | Réponse | Explication |
|----------|---------|-------------|
| Q1 | **b)** `java.nio.file` | L'API moderne pour manipuler les fichiers en Java |
| Q2 | **a)** `Files.readAllLines()` | Lit tout le contenu d'un fichier texte ligne par ligne |
| Q3 | **b)** CSV (valeurs séparées par des virgules) | Format texte simple pour sauvegarder des objets |
| Q4 | **b)** `IOException` | Exception levée en cas d'erreur d'entrée/sortie |
| Q5 | **a)** Les données sont persistantes (conservées après l'arrêt du programme) | L'avantage principal de la persistance fichier |

**Score :** 5/5 = Maîtrise de la persistance fichier