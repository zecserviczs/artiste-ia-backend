package com.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Application principale Spring Boot pour la plateforme Artist Brand Deals
 * Configurée pour fonctionner sur AWS Lambda via aws-serverless-java-container
 */
@SpringBootApplication
@EntityScan("com.app.model")
@EnableJpaRepositories("com.app.repository")
@EnableAsync
@EnableScheduling
public class ArtistBrandDealsApplication {

    public static void main(String[] args) {
        SpringApplication.run(ArtistBrandDealsApplication.class, args);
    }
}



