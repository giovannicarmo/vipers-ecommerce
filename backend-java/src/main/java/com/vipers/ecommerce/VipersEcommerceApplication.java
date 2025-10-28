package com.vipers.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Main Spring Boot application class.
 * Vipers E-Commerce API using Java 25, Spring Boot 3.4.x, and Clean Architecture.
 */
@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.vipers.ecommerce.infrastructure.persistence.repository")
public class VipersEcommerceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(VipersEcommerceApplication.java, args);
    }
}
