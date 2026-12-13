# Quiz — Atelier 17 : Spring MVC + Thymeleaf

## Questions

**Q1.** Quelle annotation marque une classe comme contrôleur web MVC ?
- [ ] `@RestController`
- [ ] `@Controller`
- [ ] `@Service`
- [ ] `@Component`

**Q2.** Quelle annotation mappe une URL GET sur une méthode de contrôleur ?
- [ ] `@PostMapping`
- [ ] `@GetMapping`
- [ ] `@PutMapping`
- [ ] `@DeleteMapping`

**Q3.** Quel moteur de templates est utilisé par défaut dans Spring Boot ?
- [ ] JSP
- [ ] Thymeleaf
- [ ] Freemarker
- [ ] Velocity

**Q4.** Quel attribut Thymeleaf affiche le contenu d'une variable ?
- [ ] `th:href`
- [ ] `th:text`
- [ ] `th:object`
- [ ] `th:field`

**Q5.** Quel est l'avantage du pattern Post/Redirect/Get ?
- [ ] Éviter la resoumission du formulaire lors du rafraîchissement de la page
- [ ] Accélérer le chargement
- [ ] Réduire l'utilisation de mémoire
- [ ] Améliorer le design

---

## Corrigé

| Question | Réponse | Explication |
|----------|---------|-------------|
| Q1 | **b)** `@Controller` | Marque une classe comme contrôleur MVC qui retourne des noms de vues |
| Q2 | **b)** `@GetMapping` | Mappe une requête HTTP GET sur une méthode |
| Q3 | **b)** Thymeleaf | Moteur de templates par défaut de Spring Boot |
| Q4 | **b)** `th:text` | Affiche le contenu d'une expression Thymeleaf |
| Q5 | **a)** Éviter la resoumission du formulaire lors du rafraîchissement de la page | Le pattern PRG évite le double envoi du formulaire |

**Score :** 5/5 = Maîtrise de Spring MVC + Thymeleaf