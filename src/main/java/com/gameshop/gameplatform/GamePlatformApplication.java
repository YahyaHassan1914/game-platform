// ========================
// PACKAGE DECLARATION
// ========================
// This is the root package of the application.
// By convention, the main Spring Boot class lives here.
package com.gameshop.gameplatform;

// ========================
// IMPORTS
// ========================
import org.springframework.boot.SpringApplication;          // Class used to launch the Spring app
import org.springframework.boot.autoconfigure.SpringBootApplication; // Main annotation for Spring Boot apps

// ========================
// MAIN APPLICATION CLASS
// ========================
// @SpringBootApplication → Marks this class as the entry point for the Spring Boot app.
// It bundles three annotations:
//   - @Configuration   → Marks this as a configuration class
//   - @EnableAutoConfiguration → Enables Spring Boot’s auto-configuration
//   - @ComponentScan   → Automatically scans this package (and sub-packages)
//                        for @Component, @Service, @Repository, @Controller, etc.
@SpringBootApplication
public class GamePlatformApplication {

    // ========================
    // MAIN METHOD
    // ========================
    // This is the starting point of the Java application.
    // SpringApplication.run(...) boots up the Spring framework,
    // starts the embedded Tomcat server, and loads the application context.
    public static void main(String[] args) {
        SpringApplication.run(GamePlatformApplication.class, args);
    }

}
