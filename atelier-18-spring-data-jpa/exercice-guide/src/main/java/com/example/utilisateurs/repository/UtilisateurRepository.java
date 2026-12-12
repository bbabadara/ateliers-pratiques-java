package com.example.utilisateurs.repository;

import com.example.utilisateurs.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    // TODO : Méthode Optional<Utilisateur> findByEmail(String email)

    // TODO : Méthode List<Utilisateur> findByRole(String role)
}
