# 🏛️ Projet final — Bibliothèque numérique (Spring Boot)

C'est l'application complète de gestion de bibliothèque, développée avec **Spring Boot**, **Maven**, **Spring Data JPA**, **Spring MVC + Thymeleaf**, **API REST** et **Spring Security**. C'est l'aboutissement des 20 ateliers de ce cours.

## Architecture

Le projet suit l'architecture en couches apprise tout au long du cours :

```
bibliotheque-spring/
├── src/main/java/com/example/bibliotheque/
│   ├── BibliothequeApplication.java      (@SpringBootApplication)
│   ├── model/                            (Entités JPA)
│   │   ├── Utilisateur.java
│   │   ├── Role.java                     (enum: ADMIN, BIBLIOTHECAIRE, LECTEUR)
│   │   ├── Livre.java
│   │   ├── Categorie.java
│   │   └── Emprunt.java
│   ├── repository/                       (Spring Data JPA Repositories)
│   │   ├── UtilisateurRepository.java
│   │   ├── LivreRepository.java
│   │   ├── CategorieRepository.java
│   │   └── EmpruntRepository.java
│   ├── service/                          (Logique métier)
│   │   ├── UtilisateurService.java
│   │   ├── LivreService.java
│   │   ├── CategorieService.java
│   │   └── EmpruntService.java
│   ├── controller/                       (Contrôleurs MVC + API REST)
│   │   ├── LivreController.java          (@Controller, vues Thymeleaf)
│   │   ├── ApiLivreController.java       (@RestController, endpoints JSON)
│   │   ├── EmpruntController.java
│   │   └── AuthController.java
│   ├── config/                           (Configuration Spring Security)
│   │   └── SecurityConfig.java
│   └── security/                         (Détails sécurité)
│       └── UserDetailsServiceImpl.java
├── src/main/resources/
│   ├── application.properties            (H2 / MySQL, JPA, Thymeleaf)
│   ├── templates/                        (Vues Thymeleaf)
│   │   ├── accueil.html
│   │   ├── livres.html
│   │   ├── emprunts.html
│   │   └── login.html
│   └── data.sql                          (Données de démarrage)
├── pom.xml                               (Maven)
└── README.md
```

## Fonctionnalités

| Rôle | Fonctionnalités |
|------|-----------------|
| **Lecteur** | Consulter les livres, rechercher, emprunter (max 3), retourner, consulter son historique |
| **Bibliothécaire** | Gérer les livres et catégories, gérer les emprunts et retours |
| **Administrateur** | Gérer les utilisateurs et rôles, consulter les statistiques |

## Règles métier

- Un lecteur ne peut pas emprunter plus de 3 livres simultanément.
- Un livre indisponible (quantité = 0) ne peut pas être emprunté.
- Un lecteur ne peut pas emprunter le même livre deux fois en même temps.
- Lors d'un emprunt : la quantité disponible diminue.
- Lors d'un retour : la quantité disponible augmente.

## Technologies

- **JDK 21+**
- **Maven** (gestion de dépendances et build)
- **Spring Boot 3.x**
- **Spring Data JPA** + base H2 (ou MySQL en production)
- **Spring MVC + Thymeleaf** (interface web)
- **Spring Security** (authentification, rôles, protection d'endpoints)
- **API REST** (`@RestController`, JSON, codes HTTP)

## Lancement

```bash
# 1. Se placer dans le dossier
cd bibliotheque-spring

# 2. Lancer l'application
mvn spring-boot:run

# 3. Accéder à l'application web
# http://localhost:8080/

# 4. Accéder à l'API REST
# http://localhost:8080/api/livres
```

## Comptes de test (données de démarrage)

| Email | Mot de passe | Rôle |
|-------|--------------|------|
| admin@biblio.fr | admin123 | ADMIN |
| biblio@biblio.fr | biblio123 | BIBLIOTHECAIRE |
| lecteur@biblio.fr | lecteur123 | LECTEUR |

## Relation avec les ateliers

Ce projet final met en pratique tout ce qui a été vu dans le cours :

- **Ateliers 00-12** : Java pur, POO, collections, exceptions, architecture en couches
- **Ateliers 13-15** : Architecture en couches et menu console (préparation à Spring)
- **Atelier 16** : Conteneur IoC et injection de dépendances
- **Atelier 17** : Spring MVC + Thymeleaf (interface web)
- **Atelier 18** : Spring Data JPA (entités, repositories, base de données)
- **Atelier 19** : API REST (endpoints JSON)
- **Atelier 20** : Spring Security (authentification, rôles, protection)

C'est l'équivalent du dossier `bibliotheque/` du cours PHP, mais en **Java + Spring Boot**.

---