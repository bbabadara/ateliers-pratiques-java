# Cours Java — Des fondamentaux à Spring Boot

Progression pédagogique en **20 ateliers pratiques + projet final** pour apprendre la programmation en Java, de zéro jusqu'à une architecture professionnelle avec **Spring Boot**.

## Philosophie du cours

1. **Java pur d'abord** (ateliers 00 → 15) : aucun outil de build (ni Maven, ni Gradle), ni framework. On compile et exécute avec `javac` / `java` uniquement.
2. **Architecture par couches avant Spring** (ateliers 13 → 15) : on sépare Modèle, DAO/Repository, Service et Présentation (menu console) en Java pur, pour comprendre pourquoi Spring existe.
3. **Spring Boot ensuite** (ateliers 16 → 20) : Maven, conteneur IoC, Spring MVC, Spring Data JPA, API REST, Spring Security.
4. **Projet final** : application complète de gestion de bibliothèque numérique (fil rouge).

## Prérequis

- **JDK 21 ou supérieur** (OpenJDK, Oracle JDK, etc.)
- Un éditeur de texte ou un IDE (VS Code, IntelliJ IDEA Community, Eclipse)
- Un terminal (invite de commandes, PowerShell, bash)

Aucune installation de Maven n'est requise pour les 15 premiers ateliers.

## Comment utiliser ce cours

1. Ouvrez le **portail** : `index.html` dans votre navigateur.
2. Suivez les ateliers **dans l'ordre** (00 → 20).
3. Chaque atelier contient :
   - **`README.md`** : le cours détaillé avec des exemples de code Java commentés.
   - **`exercice-guide/`** : un énoncé pas à pas avec un squelette de code à compléter (`// TODO`).
   - **`exercice-libre/`** : un énoncé autonome, sans guide, pour pratiquer en solo.
4. Les ateliers 13 à 15 utilisent un **menu console** (`Scanner`) pour mettre en pratique l'architecture par couches sans Spring.
5. À partir de l'atelier 16, on introduit **Maven** et **Spring Boot**.

## Sommaire des ateliers

| # | Atelier | Thème | Outil |
|---|---------|-------|-------|
| 00 | Premier programme | JDK, Hello World, variables | Java pur |
| 01 | Opérateurs et saisie | Scanner, calculs, casts | Java pur |
| 02 | Structures de contrôle | if/else, switch, boucles | Java pur |
| 03 | Tableaux et méthodes | Tableaux, méthodes, surcharge | Java pur |
| 04 | Classes et objets | `class`, `new`, `this`, constructeurs | Java pur |
| 05 | Encapsulation | `private`, getters/setters, validation | Java pur |
| 06 | Héritage | `extends`, `protected`, `super` | Java pur |
| 07 | Polymorphisme | Surcharge, redéfinition, `instanceof` | Java pur |
| 08 | Classes abstraites | `abstract class`, méthode abstraite | Java pur |
| 09 | Interfaces | `interface`, `implements`, `default` | Java pur |
| 10 | Enums, Records | `enum`, `record`, `StringBuilder` | Java pur |
| 11 | Exceptions | `try/catch/finally`, exceptions métier | Java pur |
| 12 | Collections | `List`, `Set`, `Map`, `Comparator` | Java pur |
| 13 | **Architecture en couches (console)** | Modèle / DAO / Service / Menu | Java pur |
| 14 | Persistance fichier (console) | `java.nio.file`, CSV, sauvegarde | Java pur |
| 15 | Projet Bibliothèque (console) | Fil rouge complet en Java pur | Java pur |
| 16 | Initiation Spring Boot | Maven, `@SpringBootApplication`, IoC | Maven + Spring |
| 17 | Spring MVC + Thymeleaf | `@Controller`, vues Thymeleaf | Maven + Spring |
| 18 | Spring Data JPA | `@Entity`, `JpaRepository`, H2 | Maven + Spring |
| 19 | API REST Spring | `@RestController`, JSON, codes HTTP | Maven + Spring |
| 20 | Spring Security | Authentification, rôles, protection | Maven + Spring |

## Projet final

Le dossier `bibliotheque-spring/` contient l'application complète de gestion de bibliothèque :
authentification, rôles, CRUD livres/catégories/utilisateurs, emprunts avec règles métier,
API REST et interface web Thymeleaf.

## Compiler et exécuter un atelier Java pur

Dans le dossier d'un atelier (par exemple `atelier-00/exercice-guide`) :

```bash
javac Main.java
java Main
```

Pour les ateliers Spring (à partir du 16), utilisez Maven :

```bash
mvn spring-boot:run
```

---

## 🔗 Parcours et liens vers les autres cours

Ce cours fait partie d'un ensemble de 6 supports pédagogiques disponibles dans le dossier parent `cours-php/`.

| Cours | Dossier | Thème principal | Niveau |
|-------|---------|-----------------|--------|
| **PHP POO → Laravel** | `cours-php/` | POO, architecture type Laravel, API REST, projet bibliothèque | Débutant → Avancé |
| **PHP Fondamentaux** | `cours-php-fondamentaux/` | Syntaxe, console CLI, procédural, sessions, PDO, fichiers, sécurité, SPA, MVC maison | Débutant → Intermédiaire |
| **Python** | `cours-python/` | POO, architecture en couches console, Flask, SQLAlchemy, API REST, Django | Intermédiaire → Avancé |
| **UML** | `cours-uml/` | Cas d'utilisation, classes, séquences, activités, états, composants, déploiement (StarUML) | Conception |
| **MERISE** | `cours-merise/` | MCD, MLD, MPD, MCT, MLT, MOT | Conception |

### 🗺️ Parcours suggéré depuis ce cours

1. **Python** — pour découvrir Flask et Django après Spring Boot
2. **PHP Fondamentaux** — pour découvrir la programmation procédurale web
3. **UML / MERISE** — pour modéliser avant de coder (conception)

### 🏗️ Projet interconnecté

Un **projet transversal Médiathèque complète** assemble tous les cours :
- API REST Java (Spring Boot)
- Interface web PHP procédural (consomme l'API Java)
- Scripts Python d'automatisation
- Conception UML et MERISE

Voir : `../projet-intercours/README.md`