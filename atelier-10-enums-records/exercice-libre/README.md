# Exercice libre — Agenda hebdomadaire

## Énoncé

Concevez un petit programme d'agenda hebdomadaire, sans squelette fourni.

### Enum `JourSemaine`

Déclarez une enum avec les 7 jours de la semaine. Chaque jour doit avoir :
- un champ `private final String nomFr` (ex: "Lundi")
- un champ `private final boolean estWeekend`
- un constructeur privé
- des getters `getNomFr()` et `isWeekend()`
- une méthode `public String getTypeJour()` retournant "Jour ouvré" ou "Week-end" selon `estWeekend`

### Record `RendezVous`

Déclarez un record avec :
- `String titre`
- `JourSemaine jour`
- `String heure` (ex: "14h00")

### Classe de test `Main`

1. Créez une liste (tableau ou `ArrayList`) de `RendezVous` avec plusieurs entrées sur différents jours.
2. Affichez tous les rendez-vous classés par jour.
3. Comptez et affichez combien de rendez-vous tombent le week-end.
4. Utilisez un `StringBuilder` pour construire un récapitulatif texte de la semaine.

## Contraintes

- Aucun fichier n'est fourni : vous créez tout vous-même.
- Utilisez `JourSemaine.values()` pour itérer sur tous les jours si vous le souhaitez.

## Exemple de sortie attendue

```
=== AGENDA ===
Lundi : Réunion d'équipe à 09h00
Mardi : Dentiste à 14h00
Mercredi : (aucun)
Jeudi : (aucun)
Vendredi : Rendez-vous client à 11h00
Samedi : Cinéma à 20h00
Dimanche : (aucun)

Nombre de rendez-vous le week-end : 1

=== RÉCAPITULATIF ===
Lundi: Réunion d'équipe (09h00)
Mardi: Dentiste (14h00)
Vendredi: Rendez-vous client (11h00)
Samedi: Cinéma (20h00)
==================
```

Bonne chance !