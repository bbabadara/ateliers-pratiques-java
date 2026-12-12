package com.example.api.controller;

import com.example.api.model.Livre;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    private final Map<Long, Livre> livres = new HashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    // TODO : GET /api/livres -> retourner la liste de tous les livres

    // TODO : GET /api/livres/{id} -> retourner le livre ou 404

    // TODO : POST /api/livres -> recevoir un Livre, attribuer un ID, stocker, retourner 201

    // TODO : PUT /api/livres/{id} -> mettre à jour ou retourner 404

    // TODO : DELETE /api/livres/{id} -> supprimer ou retourner 404, retourner 204

    // TODO : GET /api/livres/recherche?titre=... -> filtrer par titre (optionnel)
}
