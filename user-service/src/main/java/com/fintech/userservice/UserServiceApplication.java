package com.fintech.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the User Service application.
 * <p>
 * This microservice manages user data and internal credit scores.
 * It exposes REST APIs for user retrieval and management.
 * </p>
 */
@SpringBootApplication
public class UserServiceApplication {

    /**
     * Main method to start the Spring Boot application.
     *
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }

}
