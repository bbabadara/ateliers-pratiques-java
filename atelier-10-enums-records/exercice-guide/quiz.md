# Quiz — Atelier 10 : Enums, Records et StringBuilder

## Questions

**Q1.** Quel mot-clé déclare une énumération en Java ?
- [ ] `enum`
- [ ] `enumclass`
- [ ] `enumeration`
- [ ] `list`

**Q2.** Qu'est-ce qu'un `record` en Java (Java 14+) ?
- [ ] Une classe avec des méthodes abstraites
- [ ] Une classe concise et immuable pour transporter des données
- [ ] Une interface avec des méthodes statiques
- [ ] Une classe abstraite

**Q3.** Quelle classe est mutable et destinée à construire des chaînes de caractères efficacement ?
- [ ] `String`
- [ ] `StringBuilder`
- [ ] `StringBuffer`
- [ ] `CharSequence`

**Q4.** Quelle est la différence entre `String` et `StringBuilder` ?
- [ ] `String` est mutable, `StringBuilder` est immuable
- [ ] `String` est immuable, `StringBuilder` est mutable
- [ ] Il n'y a pas de différence
- [ ] `StringBuilder` ne peut pas stocker du texte

**Q5.** Quelle méthode retourne une représentation textuelle d'un `StringBuilder` ?
- [ ] `toString()`
- [ ] `toStringBuffer()`
- [ ] `getString()`
- [ ] `build()`

---

## Corrigé

| Question | Réponse | Explication |
|----------|---------|-------------|
| Q1 | **a)** `enum` | Le mot-clé `enum` déclare une énumération en Java |
| Q2 | **b)** Une classe concise et immuable pour transporter des données | Les records génèrent automatiquement constructeur, getters, equals, hashCode, toString |
| Q3 | **b)** `StringBuilder` | Conçu pour construire efficacement des chaînes de caractères |
| Q4 | **b)** `String` est immuable, `StringBuilder` est mutable | `String` ne peut pas être modifié après création, `StringBuilder` peut l'être |
| Q5 | **a)** `toString()` | Retourne la représentation texte d'un `StringBuilder` |

**Score :** 5/5 = Maîtrise des Enums, Records et StringBuilder