# Quiz — Atelier 16 : Initiation Spring Boot

## Questions

**Q1.** Quel outil permet de générer un projet Spring Boot rapidement ?
- [ ] Maven uniquement
- [ ] Gradle uniquement
- [ ] Spring Initializr
- [ ] Eclipse uniquement

**Q2.** Quelle annotation marque une classe comme point d'entrée de l'application Spring Boot ?
- [ ] `@Component`
- [ ] `@Service`
- [ ] `@SpringBootApplication`
- [ ] `@Controller`

**Q3.** Quelle annotation indique qu'une classe est un bean géré par le conteneur IoC ?
- [ ] `@Autowired`
- [ ] `@Component`
- [ ] `@RequestMapping`
- [ ] `@Entity`

**Q4.** Quelle annotation injecte une dépendance par constructeur ?
- [ ] `@Autowired` (sur le constructeur)
- [ ] `@Component`
- [ ] `@Service`
- [ ] `@RestController`

**Q5.** Quelle commande lance une application Spring Boot avec Maven ?
- [ ] `mvn run`
- [ ] `mvn spring-boot:run`
- [ ] `mvn start`
- [ ] `java -jar app.jar` (uniquement après build)

---

## Corrigé

| Question | Réponse | Explication |
|----------|---------|-------------|
| Q1 | **c)** Spring Initializr | Site officiel pour générer un projet Spring Boot avec les dépendances choisies |
| Q2 | **c)** `@SpringBootApplication` | Marque la classe principale et active l'auto-configuration + scan des composants |
| Q3 | **b)** `@Component` | Marque une classe comme bean géré par Spring |
| Q4 | **a)** `@Autowired` (sur le constructeur) | Injecte une dépendance via le constructeur |
| Q5 | **b)** `mvn spring-boot:run` | Compile et lance l'application Spring Boot |

**Score :** 5/5 = Maîtrise de l'initiation Spring Boot