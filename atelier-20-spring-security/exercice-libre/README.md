# Exercice libre — Application web sécurisée avec login

## Énoncé

Concevez, sans squelette fourni, une application Spring Boot avec :
- Spring Security (authentification formulaire, pas seulement Basic) ;
- Une page de login Thymeleaf ;
- Des pages web protégées par rôle (ADMIN, USER) ;
- Un contrôleur MVC avec `@Controller` et des vues Thymeleaf.

## Fonctionnalités attendues

1. Page d'accueil publique.
2. Page de login (`/login`) avec formulaire Thymeleaf.
3. Page `/admin` accessible uniquement aux utilisateurs avec le rôle `ADMIN`.
4. Page `/user` accessible aux utilisateurs avec le rôle `USER` ou `ADMIN`.
5. Déconnexion (`/logout`).
6. Utilisateurs définis en mémoire (ou en base H2 si vous souhaitez aller plus loin).

## Contraintes

- Aucun fichier n'est fourni : créez le projet Maven, `pom.xml`, `SecurityConfig`, les contrôleurs, les vues Thymeleaf vous-même.
- JDK 21 + Spring Boot 3.x + Thymeleaf + Spring Security.
- Configurez un `SecurityFilterChain` avec `.formLogin()` et `.logout()`.

## Lancement

```bash
mvn spring-boot:run
```

Puis ouvrez `http://localhost:8080/`.

Bonne chance !