# Atelier 17 — Spring MVC + Thymeleaf (Maven, JDK 21)

## Objectifs

À la fin de cet atelier, vous serez capable de :

1. Ajouter le starter `spring-boot-starter-thymeleaf` à un projet Maven ;
2. Créer un contrôleur web avec `@Controller` ;
3. Mapper des URLs avec `@GetMapping` et `@PostMapping` ;
4. Transmettre des données au contrôleur via `Model` ;
5. Créer des vues Thymeleaf (`.html`) avec `th:text`, `th:object`, `th:field`, `th:each` ;
6. Lier un formulaire HTML à un objet Java (form backing object) ;
7. Rediriger après un POST (pattern Post/Redirect/Get).

---

## 1. Dépendance Maven : Thymeleaf

Ajoutez dans le `pom.xml` :

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-thymeleaf</artifactId>
</dependency>
```

Thymeleaf est le moteur de templates par défaut de Spring Boot. Les fichiers HTML se placent dans :

```
src/main/resources/templates/
```

---

## 2. Le contrôleur : `@Controller`

```java
package com.example.atelier17;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AccueilController {

    @GetMapping("/")
    public String accueil(Model model) {
        model.addAttribute("message", "Bienvenue sur le site !");
        return "accueil"; // retourne le nom de la vue (sans .html)
    }

    @GetMapping("/bonjour")
    public String bonjour(@RequestParam(name = "nom", defaultValue = "Invité") String nom, Model model) {
        model.addAttribute("nom", nom);
        return "bonjour";
    }
}
```

### Explication

- `@Controller` : marque la classe comme contrôleur web Spring MVC.
- `@GetMapping("/")` : associe l'URL `/` à cette méthode.
- `Model` : permet d'ajouter des données accessibles dans la vue Thymeleaf.
- La valeur de retour (`"accueil"`) est le nom logique de la vue. Spring résout `src/main/resources/templates/accueil.html`.
- `@RequestParam` : récupère un paramètre de requête (`?nom=Alice`).

---

## 3. Une vue Thymeleaf : `accueil.html`

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>Accueil</title>
</head>
<body>
    <h1 th:text="${message}">Message par défaut</h1>
    <p><a th:href="@{/bonjour?nom=Alice}">Dire bonjour à Alice</a></p>
</body>
</html>
```

### Attributs Thymeleaf courants

| Attribut | Rôle | Exemple |
|----------|------|---------|
| `th:text` | Affiche le texte d'une expression | `th:text="${message}"` |
| `th:href` | Construit une URL | `th:href="@{/bonjour}")` |
| `th:each` | Boucle sur une collection | `th:each="item : ${liste}"` |
| `th:if` | Condition d'affichage | `th:if="${estConnecte}"` |
| `th:object` | Lie un objet au formulaire | `th:object="${produit}"` |
| `th:field` | Lie un champ d'un objet | `th:field="*{nom}"` |

---

## 4. Formulaire et binding d'objet

### Classe formulaire (form backing object)

```java
package com.example.atelier17;

public class ProduitForm {
    private String nom;
    private double prix;

    // Getters et setters obligatoires pour le binding
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }
}
```

### Contrôleur avec formulaire

```java
@Controller
@RequestMapping("/produits")
public class ProduitController {

    @GetMapping("/formulaire")
    public String afficherFormulaire(Model model) {
        model.addAttribute("produit", new ProduitForm());
        return "produit-formulaire";
    }

    @PostMapping("/enregistrer")
    public String enregistrer(@ModelAttribute ProduitForm produit, Model model) {
        model.addAttribute("produit", produit);
        return "produit-confirmation";
    }
}
```

### Vue `produit-formulaire.html`

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>Ajouter un produit</title>
</head>
<body>
    <h2>Ajouter un produit</h2>
    <form th:action="@{/produits/enregistrer}" th:object="${produit}" method="post">
        <label for="nom">Nom :</label><br>
        <input type="text" id="nom" th:field="*{nom}" /><br><br>

        <label for="prix">Prix :</label><br>
        <input type="number" id="prix" step="0.01" th:field="*{prix}" /><br><br>

        <button type="submit">Enregistrer</button>
    </form>
</body>
</html>
```

### Vue `produit-confirmation.html`

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>Confirmation</title>
</head>
<body>
    <h2>Produit enregistré</h2>
    <p th:text="|Nom : ${produit.nom}|"></p>
    <p th:text="|Prix : ${produit.prix} €|"></p>
    <a th:href="@{/}">Retour à l'accueil</a>
</body>
</html>
```

---

## 5. `application.properties`

Dans `src/main/resources/application.properties` :

```properties
spring.thymeleaf.prefix=classpath:/templates/
spring.thymeleaf.suffix=.html
spring.thymeleaf.cache=false
```

`cache=false` est utile en développement pour voir les modifications sans redémarrer.

---

## 6. Exemple complet : liste de livres

```java
@Controller
@RequestMapping("/livres")
public class LivreController {

    private final List<Livre> livres = new ArrayList<>();

    @GetMapping
    public String lister(Model model) {
        model.addAttribute("livres", livres);
        return "livres-liste";
    }

    @GetMapping("/ajouter")
    public String ajouterForm(Model model) {
        model.addAttribute("livre", new Livre());
        return "livre-formulaire";
    }

    @PostMapping
    public String ajouter(@ModelAttribute Livre livre) {
        livres.add(livre);
        return "redirect:/livres"; // Post/Redirect/Get
    }
}
```

Vue `livres-liste.html` :

```html
<table>
    <thead>
        <tr><th>Titre</th><th>Auteur</th></tr>
    </thead>
    <tbody>
        <tr th:each="livre : ${livres}">
            <td th:text="${livre.titre}"></td>
            <td th:text="${livre.auteur}"></td>
        </tr>
    </tbody>
</table>
```

---

## 7. Exercices

### Exercice guidé

Voir le dossier `exercice-guide/`. Créer un contrôleur `LivreController` avec formulaire d'ajout et liste affichée en Thymeleaf.

### Exercice libre

Voir le dossier `exercice-libre/`. Créer une application de gestion de contacts (nom, email, téléphone) avec liste, ajout, suppression, et affichage détaillé.

---