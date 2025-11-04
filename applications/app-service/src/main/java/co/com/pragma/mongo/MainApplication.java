package co.com.pragma.mongo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

/**
 * Spring Boot entry point for the application.
 */
@SpringBootApplication
@ConfigurationPropertiesScan
public class MainApplication {
    /**
     * Bootstraps the Spring context.
     * @param args program arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
    }
}
