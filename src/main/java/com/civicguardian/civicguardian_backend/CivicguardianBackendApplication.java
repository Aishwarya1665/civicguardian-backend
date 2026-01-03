package com.civicguardian.civicguardian_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "com.civicguardian.civicguardian_backend.entities")
@EnableJpaRepositories(basePackages = "com.civicguardian.civicguardian_backend.repositories")
public class CivicguardianBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(CivicguardianBackendApplication.class, args);
        System.out.println("✅ CivicGuardian Backend is running successfully!");
    }
}
