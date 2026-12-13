# Quiz — Atelier 06 : Héritage

## Questions

**Q1.** Quel mot-clé permet à une classe d'hériter d'une autre en Java ?
- [ ] `implements`
- [ ] `extends`
- [ ] `inherits`
- [ ] `subclass`

**Q2.** Quel mot-clé fait référence à la classe parente ?
- [ ] `this`
- [ ] `super`
- [ ] `parent`
- [ ] `base`

**Q3.** Quelle visibilité permet aux classes enfants d'accéder aux attributs de la parente ?
- [ ] `private`
- [ ] `public`
- [ ] `protected`
- [ ] `default`

**Q4.** Une classe Java peut-elle hériter de plusieurs classes ?
- [ ] Oui
- [ ] Non (héritage simple)
- [ ] Uniquement si elles sont interfaces
- [ ] Uniquement si elles sont abstraites

**Q5.** Quelle méthode est appelée automatiquement avant le constructeur de l'enfant ?
- [ ] `this()`
- [ ] `super()`
- [ ] `parent()`
- [ ] `init()`

---

## Corrigé

| Question | Réponse | Explication |
|----------|---------|-------------|
| Q1 | **b)** `extends` | Le mot-clé `extends` permet l'héritage de classe en Java |
| Q2 | **b)** `super` | Fait référence à la classe parente |
| Q3 | **c)** `protected` | Rend accessible dans la classe, le package et les sous-classes |
| Q4 | **b)** Non (héritage simple) | Java ne permet l'héritage que d'une seule classe par classe |
| Q5 | **b)** `super()` | Appelle le constructeur de la classe parente |

**Score :** 5/5 = Maîtrise de l'héritage Java