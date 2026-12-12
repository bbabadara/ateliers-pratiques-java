# Atelier 20 — Spring Security (Maven, JDK 21)

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Ajouter le starter `spring-boot-starter-security` à un projet Maven ;
2. Configurer une authentification simple (in-memory) avec des utilisateurs et des rôles ;
3. Protéger des endpoints API REST selon les rôles (`ROLE_ADMIN`, `ROLE_USER`) ;
4. Comprendre le filtre de sécurité Spring Security ;
5. Tester une API sécurisée avec `curl` et l'authentification Basic ;
6. (Optionnel) Configurer une page de login Thymeleaf.

---

## 1. Dépendance Maven

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
```

Quand ce starter est présent, Spring Security sécurise **tous** les endpoints par défaut avec un mot de passe généré automatiquement (affiché dans la console au démarrage).

---

## 2. Configuration de sécurité : `SecurityConfig.java`

### Spring Boot 3 (Security 6+) — configuration lambda

```java
package com.example.atelier20;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // désactivé pour tester l'API facilement
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/public/**").permitAll()      // accessible sans authentification
                .requestMatchers("/api/admin/**").hasRole("ADMIN")  // réservé ADMIN
                .requestMatchers("/api/user/**").hasAnyRole("USER", "ADMIN") // USER ou ADMIN
                .anyRequest().authenticated()                        // tout le reste nécessite d'être connecté
            )
            .httpBasic(httpBasic -> httpBasic); // authentification Basic

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.builder()
            .username("admin")
            .password("{noop}admin123") // {noop} = pas de hachage, uniquement pour les tests
            .roles("ADMIN")
            .build();

        UserDetails user = User.builder()
            .username("user")
            .password("{noop}user123")
            .roles("USER")
            .build();

        return new InMemoryUserDetailsManager(admin, user);
    }
}
```

### Explication

- `InMemoryUserDetailsManager` : gère les utilisateurs en mémoire (pas de base de données pour cet atelier).
- `{noop}password` : indique à Spring de ne pas hacher le mot de passe (à n'utiliser qu'en développement/test).
- `.hasRole("ADMIN")` : Spring ajoute automatiquement le préfixe `ROLE_`, donc cela vérifie `ROLE_ADMIN`.
- `.httpBasic()` : active l'authentification Basic (nom d'utilisateur + mot de passe dans l'en-tête `Authorization`).

---

## 3. Contrôleurs protégés

```java
@RestController
@RequestMapping("/api/public")
public class PublicController {

    @GetMapping("/bonjour")
    public String bonjour() {
        return "Bonjour, tout le monde !";
    }
}

@RestController
@RequestMapping("/api/user")
public class UserController {

    @GetMapping("/profil")
    public String profil() {
        return "Accès utilisateur autorisé.";
    }
}

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/stats")
    public String stats() {
        return "Statistiques réservées à l'administrateur.";
    }
}
```

---

## 4. Tester avec `curl` (Authentification Basic)

```bash
# Endpoint public (pas d'authentification nécessaire)
curl http://localhost:8080/api/public/bonjour

# Endpoint utilisateur (nécessite USER ou ADMIN)
curl -u user:user123 http://localhost:8080/api/user/profil

# Endpoint admin (nécessite ADMIN uniquement)
curl -u admin:admin123 http://localhost:8080/api/admin/stats

# Accès refusé (user tente d'accéder à /admin — retour 403)
curl -u user:user123 http://localhost:8080/api/admin/stats

# Sans authentification sur une route protégée (retour 401)
curl http://localhost:8080/api/user/profil
```

### En-tête Authorization manuel

```bash
# Encodage Base64 de "admin:admin123"
curl -H "Authorization: Basic YWRtaW46YWRtaW4xMjM=" \
  http://localhost:8080/api/admin/stats
```

---

## 5. Désactiver la sécurité pour certains endpoints (actuateur, etc.)

Si vous voulez qu'un endpoint soit totalement public même quand Spring Security est présent :

```java
.requestMatchers("/api/public/**").permitAll()
```

---

## 6. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Sécuriser une API REST de livres avec Spring Security : lecture publique, écriture réservée à ADMIN.

### Exercice libre

Voir le dossier `exercice-libre/`. Ajouter une page de login Thymeleaf, un formulaire de connexion, et protéger des pages web (pas seulement des endpoints API).

---