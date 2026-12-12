# Exercice guidé — Calculatrice Spring

## Énoncé

Créez une petite application Spring Boot qui propose une calculatrice via un service injecté.

## Structure attendue

```
src/main/java/com/example/calculatrice/
├── CalculatriceApplication.java   (@SpringBootApplication)
├── service/
│   └── CalculatriceService.java   (@Component, méthodes add/soustraire/multiplier/diviser)
└── runner/
    └── CalculatriceRunner.java    (@Component, implements CommandLineRunner)
```

## `CalculatriceService.java`

```java
package com.example.calculatrice.service;

import org.springframework.stereotype.Component;

@Component
public class CalculatriceService {

    // TODO : Méthode double add(double a, double b)
    // TODO : Méthode double soustraire(double a, double b)
    // TODO : Méthode double multiplier(double a, double b)
    // TODO : Méthode double diviser(double a, double b) avec gestion de division par zéro
}
```

## `CalculatriceRunner.java`

```java
package com.example.calculatrice.runner;

import com.example.calculatrice.service.CalculatriceService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CalculatriceRunner implements CommandLineRunner {

    private final CalculatriceService calculatrice;

    // TODO : Constructeur avec injection de CalculatriceService

    @Override
    public void run(String... args) throws Exception {
        // TODO : Appeler les méthodes de la calculatrice et afficher les résultats
        // Exemple : 10 + 5 = 15, 10 / 2 = 5, etc.
    }
}
```

## `CalculatriceApplication.java`

```java
package com.example.calculatrice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CalculatriceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CalculatriceApplication.class, args);
    }
}
```

## `pom.xml`

Utilisez le même `pom.xml` que dans le cours (spring-boot-starter, Java 21).

## Compilation et test

```bash
mvn spring-boot:run
```

Résultat attendu dans la console Spring Boot :

```
10 + 5 = 15.0
10 - 5 = 5.0
10 * 5 = 50.0
10 / 2 = 5.0
```

---