package com.example.calculatrice.runner;

import com.example.calculatrice.service.CalculatriceService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CalculatriceRunner implements CommandLineRunner {

    private final CalculatriceService calculatrice;

    // TODO : Constructeur avec injection de CalculatriceService

    @Override
    public void run(String... args) throws Exception {
        // TODO : Appeler les méthodes de la calculatrice et afficher les résultats
    }
}
