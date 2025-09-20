package com.medapp.risk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Point d'entrée du microservice "risk-service".
 * Ne dépend d'aucune base de données : il interroge patient-service et note-service
 * puis applique des règles métier pour retourner le niveau de risque.
 */
@SpringBootApplication
public class RiskServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(RiskServiceApplication.class, args);
    }
}
