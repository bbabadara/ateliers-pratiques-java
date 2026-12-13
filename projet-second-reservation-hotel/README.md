# 🏨 Projet Second — Système de réservation d'hôtel (Java POO → Spring Boot)

Ce projet est une application complète de gestion de réservation d'hôtel, indépendante du projet bibliothèque. Elle met en pratique la POO Java, l'architecture en couches, Spring Boot, Spring Data JPA et Spring Security.

## Fonctionnalités attendues

| Domaine | Entités | Fonctionnalités |
|---------|---------|-----------------|
| **Chambres** | Chambre, Type chambre, Etage | Gérer le catalogue des chambres, rechercher par disponibilité/prix |
| **Réservations** | Réservation, Client, Chambre | Réserver une chambre, annuler, modifier les dates |
| **Clients** | Client, Profil | Créer un compte, gérer son profil, historique des réservations |
| **Utilisateurs** | Utilisateur, Rôle (Client, Réceptionniste, Admin) | Authentification, gestion de compte, droits d'accès |

## Rôles et permissions

| Rôle | Peut créer une chambre | Peut réserver | Peut gérer les clients | Peut voir les stats |
|------|----------------------|---------------|------------------------|---------------------|
| Client | ❌ | ✅ | ❌ | ❌ (uniquement les siennes) |
| Réceptionniste | ✅ | ✅ | ✅ | ✅ (partielles) |
| Admin | ✅ | ✅ | ✅ | ✅ (complètes) |

## Règles métier

- Une chambre ne peut pas être réservée si elle est déjà occupée aux dates demandées.
- Un client ne peut pas avoir plus de 5 réservations actives simultanément.
- Le paiement doit être validé avant que la réservation soit confirmée.
- Une annulation de réservation libère la chambre selon les conditions d'annulation.

## Architecture attendue

```
reservation-hotel/
├── src/main/java/
│   ├── modeles/
│   │   ├── Chambre.java
│   │   ├── Reservation.java
│   │   ├── Client.java
│   │   └── Utilisateur.java
│   ├── controleurs/
│   │   ├── ChambreControleur.java
│   │   ├── ReservationControleur.java
│   │   ├── ClientControleur.java
│   │   └── UtilisateurControleur.java
│   ├── repositories/
│   │   ├── ChambreRepository.java
│   │   ├── ReservationRepository.java
│   │   ├── ClientRepository.java
│   │   └── UtilisateurRepository.java
│   └── services/
│       ├── ChambreService.java
│       ├── ReservationService.java
│       └── UtilisateurService.java
├── src/main/resources/
│   ├── application.properties
│   └── data.sql
└── pom.xml
```

## Exercices associés

Cet exercice peut être réalisé en parallèle des ateliers 00 à 20 du cours Java. Chaque atelier peut être appliqué à ce projet au lieu (ou en complément) du projet bibliothèque.

---

*Ce projet est un exercice d'application indépendant. Il n'est pas lié au projet bibliothèque du cours principal.*