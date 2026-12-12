# Exercice guidé — API REST Livres

## Énoncé

Créez une API REST complète pour gérer des livres avec Spring Boot.

## Structure attendue

```
src/main/java/com/example/api/
├── ApiApplication.java              (@SpringBootApplication)
├── model/
│   └── Livre.java                   (id, isbn, titre, auteur, quantite)
└── controller/
    └── LivreController.java         (@RestController, @RequestMapping("/api/livres"))
```

## `Livre.java`

```java
package com.example.api.model;

public class Livre {
    private Long id;
    private String isbn;
    private String titre;
    private String auteur;
    private int quantite;

    // TODO : Constructeur vide, constructeur paramétré, getters, setters, toString()
}
```

## `LivreController.java`

```java
package com.example.api.controller;

import com.example.api.model.Livre;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    private final Map<Long, Livre> livres = new HashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    // TODO : GET /api/livres -> retourner la liste de tous les livres

    // TODO : GET /api/livres/{id} -> retourner le livre ou 404 (ResponseEntity)

    // TODO : POST /api/livres -> recevoir un Livre via @RequestBody, attribuer un ID, le stocker, retourner 201

    // TODO : PUT /api/livres/{id} -> mettre à jour un livre existant ou retourner 404

    // TODO : DELETE /api/livres/{id} -> supprimer un livre ou retourner 404, retourner 204

    // TODO : GET /api/livres/recherche?titre=... -> filtrer les livres par titre (optionnel)
}
```

## `pom.xml`

Utilisez `spring-boot-starter-web`, Java 21.

## Test avec curl

Après avoir lancé l'application (`mvn spring-boot:run`) :

```bash
# Créer un livre
curl -X POST http://localhost:8080/api/livres \
  -H "Content-Type: application/json" \
  -d '{"isbn":"978-2-07-041057-3","titre":"LÉtranger","auteur":"Albert Camus","quantite":5}'

# Lister
curl http://localhost:8080/api/livres

# Rechercher
curl "http://localhost:8080/api/livres/recherche?titre=Camus"
```

---