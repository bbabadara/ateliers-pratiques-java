package com.example.securite.controller;

import com.example.securite.model.Livre;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    private final Map<Long, Livre> livres = new HashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    // TODO : GET /api/livres -> liste (public)

    // TODO : GET /api/livres/{id} -> détail (public)

    // TODO : POST /api/livres/ajouter -> ajouter (réservé ADMIN)

    // TODO : PUT /api/livres/{id} -> modifier (réservé ADMIN)

    // TODO : DELETE /api/livres/{id} -> supprimer (réservé ADMIN)
}
