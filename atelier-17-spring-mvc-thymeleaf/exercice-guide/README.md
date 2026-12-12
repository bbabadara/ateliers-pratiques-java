# Exercice guidé — Gestion de livres avec Thymeleaf

## Énoncé

Créez une application Spring Boot avec Thymeleaf permettant d'ajouter des livres et d'afficher la liste.

## Structure attendue

```
src/main/java/com/example/livres/
├── LivreApplication.java               (@SpringBootApplication)
├── model/
│   └── Livre.java                      (id, titre, auteur, getters/setters)
├── controller/
│   └── LivreController.java            (@Controller, @GetMapping/@PostMapping)
└── src/main/resources/templates/
    ├── livres.html                     (liste des livres, th:each)
    └── ajouter-livre.html              (formulaire, th:object, th:field)
```

## `Livre.java`

```java
package com.example.livres.model;

public class Livre {
    private Long id;
    private String titre;
    private String auteur;

    // TODO : Constructeur, getters, setters, toString()
}
```

## `LivreController.java`

```java
package com.example.livres.controller;

import com.example.livres.model.Livre;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/livres")
public class LivreController {

    private final List<Livre> livres = new ArrayList<>();
    private Long nextId = 1L;

    // TODO : GET /livres -> afficher la liste (ajouter "livres" au model)

    // TODO : GET /livres/ajouter -> afficher le formulaire (ajouter un Livre vide au model)

    // TODO : POST /livres -> recevoir le livre via @ModelAttribute, l'ajouter à la liste, rediriger vers /livres
}
```

## `pom.xml`

Utilisez `spring-boot-starter-thymeleaf` et `spring-boot-starter` (Java 21).

## Vues Thymeleaf

### `templates/livres.html`

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>Liste des livres</title>
</head>
<body>
    <h1>Liste des livres</h1>
    <a th:href="@{/livres/ajouter}">Ajouter un livre</a>

    <table border="1">
        <thead>
            <tr><th>ID</th><th>Titre</th><th>Auteur</th></tr>
        </thead>
        <tbody>
            <!-- TODO : boucle th:each sur les livres -->
        </tbody>
    </table>
</body>
</html>
```

### `templates/ajouter-livre.html`

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>Ajouter un livre</title>
</head>
<body>
    <h1>Ajouter un livre</h1>
    <form th:action="@{/livres}" th:object="${livre}" method="post">
        <label>Titre : <input type="text" th:field="*{titre}" /></label><br><br>
        <label>Auteur : <input type="text" th:field="*{auteur}" /></label><br><br>
        <button type="submit">Ajouter</button>
    </form>
    <a th:href="@{/livres}">Retour à la liste</a>
</body>
</html>
```

## Compilation et test

```bash
mvn spring-boot:run
```

Puis ouvrez `http://localhost:8080/livres` dans votre navigateur.

---