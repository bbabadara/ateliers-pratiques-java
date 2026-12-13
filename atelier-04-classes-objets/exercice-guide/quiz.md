# Quiz — Atelier 04 : Classes et objets

## Questions

**Q1.** Quel mot-clé crée une instance d'une classe en Java ?
- [ ] `create`
- [ ] `new`
- [ ] `instance`
- [ ] `object`

**Q2.** Quel mot-clé fait référence à l'instance courante dans une classe ?
- [ ] `self`
- [ ] `this`
- [ ] `that`
- [ ] `current`

**Q3.** Quel est le rôle d'un constructeur ?
- [ ] Détruire un objet
- [ ] Initialiser un objet lors de sa création
- [ ] Copier un objet
- [ ] Comparer deux objets

**Q4.** Peut-on avoir plusieurs constructeurs dans une même classe ?
- [ ] Non
- [ ] Oui, s'ils ont des paramètres différents
- [ ] Oui, s'ils ont des types de retour différents
- [ ] Uniquement si la classe est abstraite

**Q5.** Quel modificateur d'accès rend un attribut accessible uniquement dans la classe ?
- [ ] `public`
- [ ] `protected`
- [ ] `private`
- [ ] `default`

---

## Corrigé

| Question | Réponse | Explication |
|----------|---------|-------------|
| Q1 | **b)** `new` | Le mot-clé `new` alloue de la mémoire et appelle le constructeur |
| Q2 | **b)** `this` | Fait référence à l'instance courante de la classe |
| Q3 | **b)** Initialiser un objet lors de sa création | Le constructeur est appelé automatiquement avec `new` |
| Q4 | **b)** Oui, s'ils ont des paramètres différents | C'est la surcharge de constructeurs |
| Q5 | **c)** `private` | Rendre un attribut `private` le rend accessible uniquement dans la classe |

**Score :** 5/5 = Maîtrise des classes et objets Java