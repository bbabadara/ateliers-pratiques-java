# Quiz — Atelier 15 : Projet Bibliothèque complet (Console)

## Questions

**Q1.** Quelle règle métier limite un lecteur à 3 emprunts simultanés ?
- [ ] Règle de disponibilité du livre
- [ ] Règle de nombre maximum d'emprunts par lecteur
- [ ] Règle de date de retour
- [ ] Règle de catégorie de livre

**Q2.** Que se passe-t-il lors d'un retour de livre ?
- [ ] La quantité disponible diminue
- [ ] La quantité disponible augmente
- [ ] Rien ne change
- [ ] Le livre est supprimé

**Q3.** Quel rôle peut gérer les utilisateurs (créer, modifier, supprimer) ?
- [ ] Lecteur
- [ ] Bibliothécaire
- [ ] Administrateur
- [ ] Invité

**Q4.** Quelle architecture est utilisée dans ce projet console ?
- [ ] Tout dans une seule classe `Main`
- [ ] Architecture en couches (Modèle / DAO / Service / Présentation)
- [ ] Architecture client-serveur
- [ ] Architecture microservices

**Q5.** Pourquoi persister les données dans des fichiers ?
- [ ] Pour les afficher plus joliment
- [ ] Pour les conserver après l'arrêt du programme
- [ ] Pour les chiffrer automatiquement
- [ ] Pour les envoyer par email

---

## Corrigé

| Question | Réponse | Explication |
|----------|---------|-------------|
| Q1 | **b)** Règle de nombre maximum d'emprunts par lecteur | Un lecteur ne peut pas avoir plus de 3 emprunts en cours |
| Q2 | **b)** La quantité disponible augmente | Le livre redevient disponible pour d'autres lecteurs |
| Q3 | **c)** Administrateur | Seul l'admin peut gérer les utilisateurs |
| Q4 | **b)** Architecture en couches (Modèle / DAO / Service / Présentation) | Séparation des responsabilités |
| Q5 | **b)** Pour les conserver après l'arrêt du programme | La persistance permet de retrouver les données au redémarrage |

**Score :** 5/5 = Maîtrise du projet Bibliothèque console Java