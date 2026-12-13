# Quiz — Atelier 13 : Architecture en couches (Console)

## Questions

**Q1.** Quelle couche contient la logique métier (règles, validation) ?
- [ ] Modèle (Entités)
- [ ] DAO / Repository
- [ ] Service
- [ ] Présentation (Menu)

**Q2.** Quelle couche accède directement aux données (fichier, base de données) ?
- [ ] Modèle (Entités)
- [ ] DAO / Repository
- [ ] Service
- [ ] Présentation (Menu)

**Q3.** Quelle couche fait la saisie utilisateur avec `Scanner` et affiche les résultats ?
- [ ] Modèle (Entités)
- [ ] DAO / Repository
- [ ] Service
- [ ] Présentation (Menu)

**Q4.** Quelle règle d'or sépare les couches ?
- [ ] Le Menu parle directement au Repository
- [ ] Le Service parle directement à l'interface utilisateur
- [ ] Le Menu ne parle qu'au Service, le Service parle qu'au Repository
- [ ] Toutes les couches peuvent communiquer entre elles

**Q5.** Quel est l'avantage de l'architecture en couches ?
- [ ] Plus de code à écrire
- [ ] Séparation des responsabilités, facilite la maintenance et les tests
- [ ] Exécution plus rapide
- [ ] Moins de classes

---

## Corrigé

| Question | Réponse | Explication |
|----------|---------|-------------|
| Q1 | **c)** Service | Contient la logique métier et les règles de validation |
| Q2 | **b)** DAO / Repository | Accède directement aux données (fichier, base de données) |
| Q3 | **d)** Présentation (Menu) | Fait la saisie utilisateur et affiche les résultats |
| Q4 | **c)** Le Menu ne parle qu'au Service, le Service parle qu'au Repository | Règle d'or de séparation des couches |
| Q5 | **b)** Séparation des responsabilités, facilite la maintenance et les tests | Principal avantage de l'architecture en couches |

**Score :** 5/5 = Maîtrise de l'architecture en couches