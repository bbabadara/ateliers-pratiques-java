# Atelier 16 — Initiation Spring Boot (Maven, JDK 21)

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Créer un projet Spring Boot avec **Maven** et **JDK 21** ;
2. Comprendre l'annotation `@SpringBootApplication` ;
3. Utiliser le conteneur IoC (Inversion de Contrôle) de Spring ;
4. Déclarer des beans avec `@Component` ;
5. Injecter des dépendances par constructeur avec `@Autowired` (ou injection automatique) ;
6. Lancer une application Spring Boot avec `mvn spring-boot:run`.

---

## 1. Qu'est-ce que Spring Boot ?

Spring Boot est un framework qui simplifie la création d'applications Java autonomes et prêtes à l'emploi. Il fournit :
- Un serveur embarqué (Tomcat) — pas besoin d'installer Tomcat séparément ;
- L'auto-configuration — Spring configure seul ce qu'il peut ;
- Le conteneur IoC — Spring gère la création et l'assemblage des objets (beans).

---

## 2. Structure d'un projet Maven Spring Boot

```
atelier-16/
├── pom.xml                      # Description du projet Maven (dépendances, build)
└── src/main/java/com/example/atelier16/
    ├── Application.java         # Classe principale avec @SpringBootApplication
    ├── BonjourService.java      # Un bean métier (@Component)
    └── MainRunner.java          # Composant qui s'exécute au démarrage (CommandLineRunner)
```

---

## 3. Le fichier `pom.xml`

C'est le fichier de configuration Maven. Il déclare les dépendances (ici Spring Boot) et la version de Java.

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.3.0</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>atelier-16</artifactId>
    <version>1.0.0</version>
    <packaging>jar</packaging>

    <properties>
        <java.version>21</java.version>
    </properties>

    <dependencies>
        <!-- Starteur de base Spring Boot -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

---

## 4. La classe principale : `Application.java`

```java
package com.example.atelier16;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
```

### Explication

- `@SpringBootApplication` combine trois annotations :
  - `@EnableAutoConfiguration` : active l'auto-configuration de Spring Boot.
  - `@ComponentScan` : scanne le package courant et ses sous-packages pour trouver les beans (`@Component`, `@Service`, etc.).
  - `@Configuration` : déclare la classe comme source de définition de beans.

- `SpringApplication.run(...)` démarre le contexte Spring et l'application.

---

## 5. Un bean métier : `BonjourService.java`

```java
package com.example.atelier16;

import org.springframework.stereotype.Component;

@Component
public class BonjourService {

    public String direBonjour(String nom) {
        return "Bonjour " + nom + " ! Bienvenue dans Spring Boot.";
    }
}
```

### Explication

- `@Component` dit à Spring : "Cette classe est un bean, crée une instance et gère-la dans le conteneur IoC."
- Spring va instancier cette classe automatiquement au démarrage.

---

## 6. Injection de dépendances : `MainRunner.java`

```java
package com.example.atelier16;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MainRunner implements CommandLineRunner {

    private final BonjourService bonjourService;

    // Injection par constructeur (recommandée depuis Spring 4.3+)
    public MainRunner(BonjourService bonjourService) {
        this.bonjourService = bonjourService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println(bonjourService.direBonjour("Alice"));
        System.out.println(bonjourService.direBonjour("Bob"));
    }
}
```

### Explication

- `CommandLineRunner` est une interface Spring qui permet d'exécuter du code au démarrage de l'application (via la méthode `run`).
- L'injection se fait par **constructeur** : Spring crée d'abord `BonjourService`, puis l'injecte dans `MainRunner`. C'est l'essence de l'**Inversion de Contrôle (IoC)** : ce n'est plus votre code qui crée les objets, c'est Spring qui les crée et les assemble.

---

## 7. Lancer l'application

Dans le dossier contenant le `pom.xml` :

```bash
# Lancer avec Maven
mvn spring-boot:run
```

Ou, après avoir construit le JAR :

```bash
mvn clean package
java -jar target/atelier-16-1.0.0.jar
```

Résultat attendu dans la console :

```
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v3.3.0)

Bonjour Alice ! Bienvenue dans Spring Boot.
Bonjour Bob ! Bienvenue dans Spring Boot.
```

---

## 8. Récapitulatif des concepts

| Concept | Explication |
|---------|-------------|
| `@SpringBootApplication` | Point d'entrée, auto-configuration, scan des composants |
| `@Component` | Marque une classe comme bean géré par Spring |
| `@Autowired` (ou constructeur) | Injection de dépendance : Spring fournit l'objet nécessaire |
| `CommandLineRunner` | Exécute du code au démarrage |
| `mvn spring-boot:run` | Compile et lance l'application |

---

## 9. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Créez une calculatrice Spring avec un service injecté dans un `CommandLineRunner`.

### Exercice libre

Voir le dossier `exercice-libre/`. Créez un service `MessageService` avec plusieurs implémentations et choisissez laquelle utiliser via Spring.

---