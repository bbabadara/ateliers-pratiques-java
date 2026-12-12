# Exercice guidé — API REST de livres sécurisée

## Énoncé

Créez une API REST de livres où :
- La **lecture** des livres est publique (tout le monde peut y accéder).
- L'**écriture** (ajout, modification, suppression) est réservée aux utilisateurs avec le rôle `ADMIN`.

## Structure attendue

```
src/main/java/com/example/securite/
├── SecuriteApplication.java             (@SpringBootApplication)
├── config/
│   └── SecurityConfig.java              (@Configuration, filtres de sécurité)
├── model/
│   └── Livre.java                       (id, titre, auteur)
└── controller/
    └── LivreController.java             (@RestController, /api/livres)
```

## `SecurityConfig.java`

```java
package com.example.securite.config;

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
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/livres/**").permitAll()   // lecture publique
                .requestMatchers("/api/livres/ajouter").hasRole("ADMIN")  // écriture réservée
                .requestMatchers("/api/livres/**").hasRole("ADMIN")       // PUT/DELETE réservés
                .anyRequest().authenticated()
            )
            .httpBasic(httpBasic -> httpBasic);

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.builder()
            .username("admin")
            .password("{noop}admin123")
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

> **Note importante** : avec Spring Security 6, l'ordre des `requestMatchers` compte. Les règles plus spécifiques doivent venir avant les plus générales. Mettez `/api/livres/ajouter` avant `/api/livres/**`.

## `LivreController.java`

```java
package com.example.securite.controller;

import com.example.securite.model.Livre;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    private final Map<Long, Livre> livres = new HashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    // TODO : GET /api/livres -> liste (public)

    // TODO : GET /api/livres/{id} -> détail (public)

    // TODO : POST /api/livres -> ajouter (réservé ADMIN via @PreAuthorize ou config)

    // TODO : PUT /api/livres/{id} -> modifier (réservé ADMIN)

    // TODO : DELETE /api/livres/{id} -> supprimer (réservé ADMIN)
}
```

> Pour restreindre au niveau méthode, vous pouvez aussi ajouter `@PreAuthorize("hasRole('ADMIN')")` sur les méthodes d'écriture (nécessite `@EnableMethodSecurity` sur la classe de configuration).

## `pom.xml`

Utilisez `spring-boot-starter-web` + `spring-boot-starter-security`, Java 21.

## Test avec curl

```bash
# Lister (public)
curl http://localhost:8080/api/livres

# Ajouter sans auth (doit échouer 403)
curl -X POST http://localhost:8080/api/livres/ajouter \
  -H "Content-Type: application/json" \
  -d '{"titre":"Test","auteur":"A"}'

# Ajouter avec admin (doit réussir 201)
curl -u admin:admin123 -X POST http://localhost:8080/api/livres/ajouter \
  -H "Content-Type: application/json" \
  -d '{"titre":"Test","auteur":"A"}'
```

---