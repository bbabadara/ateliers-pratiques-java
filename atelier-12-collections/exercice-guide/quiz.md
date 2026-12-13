# Quiz — Atelier 12 : Collections

## Questions

**Q1.** Quelle collection autorise les doublons et maintient l'ordre d'insertion ?
- [ ] `HashSet`
- [ ] `ArrayList`
- [ ] `HashMap`
- [ ] `TreeSet`

**Q2.** Quelle collection n'autorise pas les doublons ?
- [ ] `ArrayList`
- [ ] `HashSet`
- [ ] `LinkedList`
- [ ] `Vector`

**Q3.** Quelle collection associe des clés uniques à des valeurs ?
- [ ] `ArrayList`
- [ ] `HashSet`
- [ ] `HashMap`
- [ ] `LinkedList`

**Q4.** Quelle interface permet de définir un ordre naturel pour les objets d'une classe ?
- [ ] `Comparable`
- [ ] `Comparator`
- [ ] `Cloneable`
- [ ] `Serializable`

**Q5.** Quelle méthode permet de parcourir une collection avec une boucle `for-each` ?
- [ ] `iterator()`
- [ ] `forEach()`
- [ ] `iterable()`
- [ ] Aucune, la boucle `for-each` fonctionne directement sur les collections

---

## Corrigé

| Question | Réponse | Explication |
|----------|---------|-------------|
| Q1 | **b)** `ArrayList` | Autorise les doublons et maintient l'ordre d'insertion |
| Q2 | **b)** `HashSet` | N'autorise pas les doublons |
| Q3 | **c)** `HashMap` | Associe des clés uniques à des valeurs |
| Q4 | **a)** `Comparable` | Définit l'ordre naturel d'une classe via `compareTo()` |
| Q5 | **d)** Aucune | La boucle `for-each` fonctionne directement sur toute implémentation de `Iterable` |

**Score :** 5/5 = Maîtrise des collections Java