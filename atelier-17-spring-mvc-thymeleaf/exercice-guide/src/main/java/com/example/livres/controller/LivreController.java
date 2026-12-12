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

    // TODO : GET /livres -> afficher la liste

    // TODO : GET /livres/ajouter -> afficher le formulaire

    // TODO : POST /livres -> recevoir le livre, l'ajouter, rediriger
}
