# Exercice libre — Services de messages avec Spring

## Énoncé

Concevez, sans squelette fourni, une application Spring Boot qui propose plusieurs services de messages.

## Besoins

1. Une interface `MessageService` avec une méthode `String getMessage()`.
2. Trois implémentations :
   - `MessageServiceFr` (retourne "Bonjour !")
   - `MessageServiceEn` (retourne "Hello !")
   - `MessageServiceEs` (retourne "¡Hola !")
3. Toutes annotées `@Component`.
4. Un `CommandLineRunner` qui injecte **un** des services (votre choix) et affiche son message.
5. Bonus : utilisez `@Primary` ou `@Qualifier` pour préciser quel service Spring doit injecter par défaut.

## Contraintes

- Aucun fichier n'est fourni : créez le projet Maven, le `pom.xml`, les packages et les classes vous-même.
- JDK 21 + Spring Boot 3.x.
- Injection par constructeur.

## Lancement

```bash
mvn spring-boot:run
```

Le message choisi doit s'afficher dans la console au démarrage.

Bonne chance !