package com.example.recipegenie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * This is the main class that launches the Spring Boot application.
 * The @SpringBootApplication annotation enables auto-configuration,
 * component scanning, and other key Spring Boot features.
 */
@SpringBootApplication
public class RecipeGenieApplication {

	/**
	 * The main method, which serves as the entry point for the Java application.
	 * @param args Command line arguments passed to the application.
	 */
	public static void main(String[] args) {
		// This line starts the entire Spring application.
		SpringApplication.run(RecipeGenieApplication.class, args);
	}

}