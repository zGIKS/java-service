package com.example.springtemplate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringTemplateApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringTemplateApplication.class, args);
        System.out.println("\n---------------------------------------------------------");
        System.out.println("\tSwagger UI: http://localhost:8080/swagger-ui.html");
        System.out.println("\tAPI Docs:   http://localhost:8080/v3/api-docs");
        System.out.println("---------------------------------------------------------\n");
    }

}
