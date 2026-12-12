# Exercice libre — Commandes avec relation JPA

## Énoncé

Concevez, sans squelette fourni, une application Spring Boot + Spring Data JPA avec base H2.

## Entités

1. `Utilisateur` (id, nom, email, role)
2. `Commande` (id, date, montant, utilisateur) avec une relation `@ManyToOne` vers `Utilisateur`

## Repositories

- `UtilisateurRepository extends JpaRepository<Utilisateur, Long>`
- `CommandeRepository extends JpaRepository<Commande, Long>` avec au moins :
  - `List<Commande> findByUtilisateurId(Long utilisateurId)`
  - `List<Commande> findByMontantGreaterThan(Double montant)`

## Classe de test

Un `CommandLineRunner` qui :
1. Crée 2 utilisateurs et 4 commandes (liées aux utilisateurs).
2. Affiche toutes les commandes d'un utilisateur donné.
3. Affiche toutes les commandes d'un montant supérieur à un seuil.

## Contraintes

- Aucun fichier n'est fourni.
- JDK 21 + Spring Boot 3.x + `jakarta.persistence.*`.
- Relations JPA correctement annotées (`@ManyToOne`, `@OneToMany` optionnel).
- `application.properties` configuré pour H2.

## Lancement

```bash
mvn spring-boot:run
```

Bonne chance !