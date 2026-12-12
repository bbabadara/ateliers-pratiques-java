package com.example.utilisateurs.model;

import jakarta.persistence.*;

@Entity
@Table(name = "utilisateurs")
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String role; // ADMIN, BIBLIOTHECAIRE, LECTEUR

    // TODO : Constructeur vide (requis JPA), constructeur paramétré, getters, setters, toString()
}
