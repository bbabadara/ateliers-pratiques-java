# Exercice guidé — Utilisateurs avec Spring Data JPA

## Énoncé

Créez une application Spring Boot avec Spring Data JPA et base H2 pour gérer des utilisateurs.

## Structure attendue

```
src/main/java/com/example/utilisateurs/
├── UtilisateursApplication.java       (@SpringBootApplication)
├── model/
│   └── Utilisateur.java               (@Entity, id, nom, email, role)
├── repository/
│   └── UtilisateurRepository.java     (extends JpaRepository)
└── src/main/resources/
    └── application.properties         (H2, show-sql, etc.)
```

## `Utilisateur.java`

```java
package com.example.utilisateurs.model;

import jakarta.persistence.*;

@Entity
@Table(name = "utilisateurs")
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String role; // ADMIN, BIBLIOTHECAIRE, LECTEUR

    // TODO : Constructeur vide (requis JPA), constructeur paramétré, getters, setters, toString()
}
```

## `UtilisateurRepository.java`

```java
package com.example.utilisateurs.repository;

import com.example.utilisateurs.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    // TODO : Méthode Optional<Utilisateur> findByEmail(String email)

    // TODO : Méthode List<Utilisateur> findByRole(String role)
}
```

## `UtilisateursApplication.java`

```java
package com.example.utilisateurs;

import com.example.utilisateurs.model.Utilisateur;
import com.example.utilisateurs.repository.UtilisateurRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class UtilisateursApplication {

    public static void main(String[] args) {
        SpringApplication.run(UtilisateursApplication.class, args);
    }

    @Bean
    CommandLineRunner init(UtilisateurRepository repository) {
        return args -> {
            // TODO : Sauvegarder 3 utilisateurs (rôles variés)

            // TODO : Afficher tous les utilisateurs

            // TODO : Rechercher un utilisateur par email (findByEmail)

            // TODO : Lister les utilisateurs par rôle (findByRole)
        };
    }
}
```

## `pom.xml`

Utilisez `spring-boot-starter-data-jpa` + `h2` (runtime), Java 21.

## `application.properties`

```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.h2.console.enabled=true
```

## Compilation et test

```bash
mvn spring-boot:run
```

Vous devez voir dans la console les requêtes SQL générées par Hibernate et les utilisateurs affichés.

---