# Quiz — Atelier 20 : Spring Security

## Questions

**Q1.** Quel starter Maven ajoute Spring Security à un projet ?
- [ ] `spring-boot-starter-web`
- [ ] `spring-boot-starter-security`
- [ ] `spring-boot-starter-data-jpa`
- [ ] `spring-boot-starter-thymeleaf`

**Q2.** Quelle authentification est activée par défaut avec `httpBasic()` ?
- [ ] Authentification formulaire
- [ ] Authentification Basic (en-tête Authorization)
- [ ] Authentification OAuth2
- [ ] Authentification JWT

**Q3.** Quelle méthode restreint l'accès à une URL selon un rôle ?
- [ ] `.permitAll()`
- [ ] `.hasRole("ADMIN")`
- [ ] `.authenticated()`
- [ ] `.denyAll()`

**Q4.** Quelle annotation Spring Security restreint l'accès au niveau d'une méthode ?
- [ ] `@Secured` ou `@PreAuthorize`
- [ ] `@Controller`
- [ ] `@Service`
- [ ] `@Entity`

**Q5.** Quel préfixe Spring Security ajoute-t-il automatiquement aux rôles ?
- [ ] `USER_`
- [ ] `ROLE_`
- [ ] `AUTH_`
- [ ] `PERM_`

---

## Corrigé

| Question | Réponse | Explication |
|----------|---------|-------------|
| Q1 | **b)** `spring-boot-starter-security` | Le starter dédié à Spring Security |
| Q2 | **b)** Authentification Basic (en-tête Authorization) | `httpBasic()` active l'authentification Basic |
| Q3 | **b)** `.hasRole("ADMIN")` | Restreint l'accès aux utilisateurs ayant le rôle ADMIN |
| Q4 | **a)** `@Secured` ou `@PreAuthorize` | Annotations de sécurité au niveau des méthodes |
| Q5 | **b)** `ROLE_` | Spring Security ajoute automatiquement le préfixe `ROLE_` aux rôles |

**Score :** 5/5 = Maîtrise de Spring Security