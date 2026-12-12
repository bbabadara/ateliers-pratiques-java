# Exercice libre — Gestion de contacts (Thymeleaf)

## Énoncé

Concevez, sans squelette fourni, une application Spring Boot + Thymeleaf de gestion de contacts.

## Fonctionnalités attendues

1. **Liste des contacts** : afficher tous les contacts (nom, email, téléphone) dans un tableau HTML.
2. **Ajout de contact** : formulaire Thymeleaf pour ajouter un contact (nom, email, téléphone).
3. **Détail d'un contact** : page affichant les informations d'un contact sélectionné (par ID dans l'URL).
4. **Suppression** : possibilité de supprimer un contact depuis la liste.

## Contraintes

- Aucun fichier n'est fourni : créez le projet Maven, `pom.xml`, les classes Java (entité Contact, contrôleur, application), et les vues Thymeleaf vous-même.
- Utilisez une `ArrayList` en mémoire (pas de base de données pour cet exercice).
- Respectez l'architecture MVC : `@Controller`, `Model`, vues `.html` dans `src/main/resources/templates/`.
- JDK 21 + Spring Boot 3.x + Thymeleaf.

## Lancement

```bash
mvn spring-boot:run
```

Puis ouvrez `http://localhost:8080/contacts`.

Bonne chance !