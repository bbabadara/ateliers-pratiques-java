package com.example.utilisateurs;

import com.example.utilisateurs.model.Utilisateur;
import com.example.utilisateurs.repository.UtilisateurRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class UtilisateursApplication {

    public static void main(String[] args) {
        SpringApplication.run(UtilisateursApplication.class, args);
    }

    @Bean
    CommandLineRunner init(UtilisateurRepository repository) {
        return args -> {
            // TODO : Sauvegarder 3 utilisateurs (rôles variés)

            // TODO : Afficher tous les utilisateurs

            // TODO : Rechercher un utilisateur par email (findByEmail)

            // TODO : Lister les utilisateurs par rôle (findByRole)
        };
    }
}
