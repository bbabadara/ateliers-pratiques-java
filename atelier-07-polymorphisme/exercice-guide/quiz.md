# Quiz — Atelier 07 : Polymorphisme

## Questions

**Q1.** Quelle annotation indique qu'une méthode redéfinit une méthode de la classe parente ?
- [ ] `@New`
- [ ] `@Override`
- [ ] `@Parent`
- [ ] `@Inherit`

**Q2.** Quelle est la différence entre surcharge et redéfinition ?
- [ ] Aucune, ce sont des synonymes
- [ ] Surcharge = même nom, paramètres différents ; Redéfinition = même nom, mêmes paramètres, comportement différent
- [ ] Surcharge = même nom, mêmes paramètres ; Redéfinition = même nom, paramètres différents
- [ ] Seule la surcharge existe en Java

**Q3.** Quel opérateur teste si un objet est une instance d'une classe ?
- [ ] `==`
- [ ] `equals()`
- [ ] `instanceof`
- [ ] `is()`

**Q4.** Qu'est-ce qu'un cast descendant (downcasting) ?
- [ ] Convertir une référence de type enfant vers le type parent
- [ ] Convertir une référence de type parent vers le type enfant
- [ ] Supprimer une classe enfant
- [ ] Créer une nouvelle classe

**Q5.** Dans un tableau de type parent, peut-on stocker des objets de types enfants ?
- [ ] Non
- [ ] Oui, grâce au polymorphisme
- [ ] Uniquement si les classes sont abstraites
- [ ] Uniquement si elles sont interfaces

---

## Corrigé

| Question | Réponse | Explication |
|----------|---------|-------------|
| Q1 | **b)** `@Override` | Indique qu'une méthode redéfinit une méthode de la classe parente |
| Q2 | **b)** Surcharge = même nom, paramètres différents ; Redéfinition = même nom, mêmes paramètres, comportement différent | Définitions distinctes |
| Q3 | **c)** `instanceof` | Teste si un objet est une instance d'une classe |
| Q4 | **b)** Convertir une référence de type parent vers le type enfant | Le downcasting requiert une vérification `instanceof` avant |
| Q5 | **b)** Oui, grâce au polymorphisme | Un tableau de type parent peut contenir des objets de types enfants |

**Score :** 5/5 = Maîtrise du polymorphisme Java