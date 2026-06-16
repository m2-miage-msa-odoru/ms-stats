package fello.miage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Main du micro-service Statistiques (mouvement 5).
 * Maintient un modèle de lecture MongoDB alimenté par les événements
 * publiés par ms-user, ms-cours, ms-competition et ms-badge (RabbitMQ).
 */
@SpringBootApplication
@EnableDiscoveryClient
public class StatsApplication {
    public static void main(String[] args) {
        SpringApplication.run(StatsApplication.class, args);
    }
}
