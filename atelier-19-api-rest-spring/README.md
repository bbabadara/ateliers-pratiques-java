# Atelier 19 — API REST Spring (Maven, JDK 21)

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Créer une API REST avec `@RestController` ;
2. Utiliser `@RequestBody` pour recevoir du JSON ;
3. Utiliser `@PathVariable` et `@RequestParam` pour les paramètres d'URL et de requête ;
4. Retourner des codes HTTP appropriés avec `ResponseEntity` ;
5. Comprendre la sérialisation/désérialisation JSON automatique avec Jackson ;
6. Tester les endpoints avec `curl` ou un navigateur.

---

## 1. Dépendance Maven

Seul `spring-boot-starter-web` est nécessaire (Jackson est inclus automatiquement pour le JSON).

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
```

---

## 2. `@RestController` vs `@Controller`

- `@Controller` : retourne des noms de vues (Thymeleaf, JSP, etc.) — utilisé pour les pages web.
- `@RestController` : `@Controller` + `@ResponseBody`. Retourne des données directement (JSON par défaut) — utilisé pour les API REST.

---

## 3. Une ressource REST : `Livre`

```java
package com.example.atelier19;

public class Livre {
    private Long id;
    private String titre;
    private String auteur;

    // Constructeur, getters, setters (requis pour Jackson)
    public Livre() {}
    public Livre(Long id, String titre, String auteur) {
        this.id = id; this.titre = titre; this.auteur = auteur;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getAuteur() { return auteur; }
    public void setAuteur(String auteur) { this.auteur = auteur; }
}
```

Jackson convertit automatiquement cet objet en JSON :

```json
{"id":1,"titre":"1984","auteur":"George Orwell"}
```

---

## 4. Le contrôleur REST : `LivreController`

```java
package com.example.atelier19;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    private final Map<Long, Livre> livres = new HashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    // GET /api/livres — liste tous les livres
    @GetMapping
    public List<Livre> lister() {
        return new ArrayList<>(livres.values());
    }

    // GET /api/livres/{id} — un livre par ID
    @GetMapping("/{id}")
    public ResponseEntity<Livre> getParId(@PathVariable Long id) {
        Livre livre = livres.get(id);
        if (livre == null) {
            return ResponseEntity.notFound().build(); // 404
        }
        return ResponseEntity.ok(livre); // 200
    }

    // POST /api/livres — créer un livre
    @PostMapping
    public ResponseEntity<Livre> creer(@RequestBody Livre livre) {
        Long id = nextId.getAndIncrement();
        livre.setId(id);
        livres.put(id, livre);
        return ResponseEntity.status(HttpStatus.CREATED).body(livre); // 201
    }

    // PUT /api/livres/{id} — mettre à jour un livre
    @PutMapping("/{id}")
    public ResponseEntity<Livre> modifier(@PathVariable Long id, @RequestBody Livre livreModifie) {
        if (!livres.containsKey(id)) {
            return ResponseEntity.notFound().build(); // 404
        }
        livreModifie.setId(id);
        livres.put(id, livreModifie);
        return ResponseEntity.ok(livreModifie); // 200
    }

    // DELETE /api/livres/{id} — supprimer un livre
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        if (!livres.containsKey(id)) {
            return ResponseEntity.notFound().build(); // 404
        }
        livres.remove(id);
        return ResponseEntity.noContent().build(); // 204
    }

    // GET /api/livres/recherche?titre=... — recherche par paramètre
    @GetMapping("/recherche")
    public List<Livre> rechercher(@RequestParam(required = false) String titre) {
        if (titre == null || titre.isBlank()) {
            return lister();
        }
        return livres.values().stream()
                .filter(l -> l.getTitre().toLowerCase().contains(titre.toLowerCase()))
                .toList();
    }
}
```

### Annotations clés

| Annotation | Rôle |
|------------|------|
| `@RestController` | Contrôleur qui retourne du JSON (pas de vue) |
| `@RequestMapping("/api/livres")` | Préfixe d'URL pour toutes les méthodes du contrôleur |
| `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping` | Verbe HTTP et chemin |
| `@PathVariable` | Récupère une variable dans le chemin d'URL (`/livres/{id}`) |
| `@RequestParam` | Récupère un paramètre de requête (`?titre=1984`) |
| `@RequestBody` | Désérialise le JSON du corps de requête en objet Java |
| `ResponseEntity<T>` | Permet de contrôler le code HTTP et le corps de la réponse |

---

## 5. Codes HTTP principaux

| Code | Signification | Utilisation typique |
|------|---------------|---------------------|
| 200 OK | Succès | GET, PUT réussis |
| 201 Created | Créé | POST réussi |
| 204 No Content | Succès sans contenu | DELETE réussi |
| 400 Bad Request | Requête invalide | Données incorrectes |
| 404 Not Found | Ressource introuvable | ID inexistant |
| 500 Internal Server Error | Erreur serveur | Exception non gérée |

---

## 6. Tester avec `curl`

```bash
# Lister tous les livres
curl http://localhost:8080/api/livres

# Créer un livre (JSON)
curl -X POST http://localhost:8080/api/livres \
  -H "Content-Type: application/json" \
  -d '{"titre":"1984","auteur":"George Orwell"}'

# Récupérer un livre par ID
curl http://localhost:8080/api/livres/1

# Mettre à jour un livre
curl -X PUT http://localhost:8080/api/livres/1 \
  -H "Content-Type: application/json" \
  -d '{"titre":"1984 - Édition spéciale","auteur":"George Orwell"}'

# Supprimer un livre
curl -X DELETE http://localhost:8080/api/livres/1

# Rechercher par titre
curl "http://localhost:8080/api/livres/recherche?titre=1984"
```

---

## 7. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Créer une API REST complète pour les livres (CRUD + recherche).

### Exercice libre

Voir le dossier `exercice-libre/`. Créer une API REST pour une gestion de commande (commandes, articles, calcul du total) avec validation.

---