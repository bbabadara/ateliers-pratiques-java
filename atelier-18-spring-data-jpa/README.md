# Atelier 18 — Spring Data JPA (Maven, JDK 21, Base H2 embarquée)

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Ajouter les starters `spring-boot-starter-data-jpa` et H2 à un projet Maven ;
2. Créer une entité JPA avec `@Entity`, `@Id`, `@GeneratedValue` ;
3. Créer un Repository étendant `JpaRepository` ;
4. Utiliser des requêtes dérivées (`findBy...`, `findBy...OrderBy...`) ;
5. Configurer une base de données H2 embarquée pour les tests ;
6. Insérer des données de démarrage avec `data.sql` ou un `CommandLineRunner`.

---

## 1. Dépendances Maven

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
```

---

## 2. Configuration `application.properties`

```properties
# Base H2 embarquée
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect

# Console H2 (optionnel, accessible à http://localhost:8080/h2-console)
spring.h2.console.enabled=true
```

---

## 3. Une entité JPA : `Livre.java`

```java
package com.example.atelier18;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "livres")
public class Livre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String isbn;

    @Column(nullable = false)
    private String titre;

    @Column(nullable = false)
    private String auteur;

    private int quantite;

    // Constructeur requis par JPA
    protected Livre() {}

    public Livre(String isbn, String titre, String auteur, int quantite) {
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
        this.quantite = quantite;
    }

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public String getAuteur() { return auteur; }
    public void setAuteur(String auteur) { this.auteur = auteur; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    @Override
    public String toString() {
        return "Livre{id=" + id + ", titre='" + titre + "', auteur='" + auteur + "', quantite=" + quantite + "}";
    }
}
```

### Annotations clés

| Annotation | Rôle |
|------------|------|
| `@Entity` | Marque la classe comme entité persistable (table en base) |
| `@Table(name = "...")` | Nom de la table (optionnel) |
| `@Id` | Clé primaire |
| `@GeneratedValue` | Génération automatique de l'ID |
| `@Column` | Détails sur la colonne (nullable, longueur, etc.) |

> Depuis Jakarta EE 9 (Spring Boot 3), on utilise `jakarta.persistence.*` (pas `javax.persistence.*`).

---

## 4. Le Repository : `LivreRepository.java`

```java
package com.example.atelier18;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LivreRepository extends JpaRepository<Livre, Long> {

    // Requête dérivée : trouver par titre (insensible à la casse)
    List<Livre> findByTitreContainingIgnoreCase(String titre);

    // Requête dérivée : trouver par auteur
    List<Livre> findByAuteur(String auteur);

    // Requête dérivée avec tri
    List<Livre> findByQuantiteGreaterThanOrderByTitreAsc(int quantite);
}
```

### Explication

- `JpaRepository<Livre, Long>` fournit automatiquement les méthodes CRUD : `save()`, `findAll()`, `findById()`, `deleteById()`, etc.
- Les méthodes comme `findByTitreContainingIgnoreCase` sont des **requêtes dérivées** : Spring Data JPA génère la requête SQL automatiquement à partir du nom de la méthode. Vous n'écrivez aucun SQL.

---

## 5. Utilisation dans un `CommandLineRunner`

```java
package com.example.atelier18;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Atelier18Application {

    public static void main(String[] args) {
        SpringApplication.run(Atelier18Application.class, args);
    }

    @Bean
    CommandLineRunner init(LivreRepository livreRepository) {
        return args -> {
            livreRepository.save(new Livre("978-2-07-041057-3", "L'Étranger", "Albert Camus", 5));
            livreRepository.save(new Livre("978-2-07-036802-5", "Les Misérables", "Victor Hugo", 3));
            livreRepository.save(new Livre("978-2-253-14114-4", "1984", "George Orwell", 7));

            System.out.println("=== Tous les livres ===");
            livreRepository.findAll().forEach(System.out::println);

            System.out.println("=== Livres de Orwell ===");
            livreRepository.findByAuteur("George Orwell").forEach(System.out::println);

            System.out.println("=== Livres contenant 'Les' ===");
            livreRepository.findByTitreContainingIgnoreCase("Les").forEach(System.out::println);
        };
    }
}
```

---

## 7. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Créer une entité `Utilisateur`, un `UtilisateurRepository`, et tester avec un `CommandLineRunner` + base H2.

### Exercice libre

Voir le dossier `exercice-libre/`. Créer une entité `Commande` avec une relation `@ManyToOne` vers `Utilisateur`, et des requêtes dérivées complexes.

---