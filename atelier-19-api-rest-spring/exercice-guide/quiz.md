# Quiz — Atelier 19 : API REST Spring

## Questions

**Q1.** Quelle annotation transforme un contrôleur en contrôleur REST qui retourne du JSON ?
- [ ] `@Controller`
- [ ] `@RestController`
- [ ] `@Service`
- [ ] `@Component`

**Q2.** Quelle annotation récupère le corps d'une requête JSON et le convertit en objet Java ?
- [ ] `@PathVariable`
- [ ] `@RequestParam`
- [ ] `@RequestBody`
- [ ] `@RequestHeader`

**Q3.** Quelle annotation récupère une valeur dans l'URL (ex: `/livres/{id}`) ?
- [ ] `@RequestParam`
- [ ] `@PathVariable`
- [ ] `@RequestBody`
- [ ] `@Header`

**Q4.** Quel code HTTP indique qu'une ressource a été créée avec succès ?
- [ ] 200
- [ ] 201
- [ ] 204
- [ ] 404

**Q5.** Quel code HTTP indique qu'une ressource est introuvable ?
- [ ] 200
- [ ] 404
- [ ] 500
- [ ] 403

---

## Corrigé

| Question | Réponse | Explication |
|----------|---------|-------------|
| Q1 | **b)** `@RestController` | `@Controller` + `@ResponseBody`, retourne des données (JSON) directement |
| Q2 | **c)** `@RequestBody` | Désérialise le JSON du corps de requête en objet Java |
| Q3 | **b)** `@PathVariable` | Récupère une variable dans le chemin d'URL |
| Q4 | **b)** 201 | "Created" - ressource créée avec succès |
| Q5 | **b)** 404 | "Not Found" - ressource introuvable |

**Score :** 5/5 = Maîtrise de l'API REST Spring