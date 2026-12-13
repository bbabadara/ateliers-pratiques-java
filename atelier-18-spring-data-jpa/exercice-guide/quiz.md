# Quiz — Atelier 18 : Spring Data JPA

## Questions

**Q1.** Quelle annotation marque une classe comme entité JPA ?
- [ ] `@Table`
- [ ] `@Entity`
- [ ] `@Column`
- [ ] `@Id`

**Q2.** Quelle interface étend un repository pour bénéficier des méthodes CRUD automatiques ?
- [ ] `Repository`
- [ ] `JpaRepository`
- [ ] `DataRepository`
- [ ] `CrudRepository` (également valide, mais `JpaRepository` est plus spécifique)

**Q3.** Quelle annotation définit la clé primaire d'une entité ?
- [ ] `@Column`
- [ ] `@Id`
- [ ] `@GeneratedValue`
- [ ] `@Entity`

**Q4.** Qu'est-ce qu'une requête dérivée dans Spring Data JPA ?
- [ ] Une requête SQL écrite à la main
- [ ] Une requête générée automatiquement à partir du nom de la méthode (ex: `findByTitre`)
- [ ] Une requête JPQL
- [ ] Une requête native

**Q5.** Quelle base de données est souvent utilisée pour les tests avec Spring Boot ?
- [ ] MySQL uniquement
- [ ] H2 (base embarquée)
- [ ] Oracle uniquement
- [ ] PostgreSQL uniquement

---

## Corrigé

| Question | Réponse | Explication |
|----------|---------|-------------|
| Q1 | **b)** `@Entity` | Marque une classe comme entité persistable en JPA |
| Q2 | **b)** `JpaRepository` | Fournit les méthodes CRUD automatiques (`save`, `findAll`, `findById`, `delete`, etc.) |
| Q3 | **b)** `@Id` | Marque l'attribut comme clé primaire |
| Q4 | **b)** Une requête générée automatiquement à partir du nom de la méthode | Spring Data JPA génère le SQL à partir du nom de la méthode (ex: `findByTitreContaining`) |
| Q5 | **b)** H2 (base embarquée) | Base de données légère et embarquée, idéale pour les tests et le développement |

**Score :** 5/5 = Maîtrise de Spring Data JPA