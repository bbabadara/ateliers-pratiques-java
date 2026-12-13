# Quiz — Atelier 11 : Exceptions

## Questions

**Q1.** Quel bloc permet de protéger du code susceptible de lever une exception ?
- [ ] `catch`
- [ ] `try`
- [ ] `finally`
- [ ] `throw`

**Q2.** Quel bloc est toujours exécuté, qu'une exception ait été levée ou non ?
- [ ] `try`
- [ ] `catch`
- [ ] `finally`
- [ ] `throw`

**Q3.** Quel mot-clé lève une exception manuellement ?
- [ ] `throws`
- [ ] `throw`
- [ ] `throwsException`
- [ ] `raise`

**Q4.** Quel mot-clé déclare qu'une méthode peut lancer une exception vérifiée ?
- [ ] `throw`
- [ ] `throws`
- [ ] `catch`
- [ ] `finally`

**Q5.** Quelle est la classe parente de toutes les exceptions en Java ?
- [ ] `Throwable`
- [ ] `Exception`
- [ ] `Error`
- [ ] `RuntimeException`

---

## Corrigé

| Question | Réponse | Explication |
|----------|---------|-------------|
| Q1 | **b)** `try` | Le bloc `try` protège le code susceptible de lever une exception |
| Q2 | **c)** `finally` | Le bloc `finally` est toujours exécuté |
| Q3 | **b)** `throw` | Le mot-clé `throw` lève une exception manuellement |
| Q4 | **b)** `throws` | Le mot-clé `throws` déclare qu'une méthode peut lancer une exception |
| Q5 | **a)** `Throwable` | Toutes les exceptions et erreurs héritent de `Throwable` |

**Score :** 5/5 = Maîtrise des exceptions Java