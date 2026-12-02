package com.ecommerce.ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EcommerceApplication {

    public static void main(String[] args) {

        System.out.println("DB_USERNAME: " + System.getenv("DB_USERNAME"));

        String password = System.getenv("DB_PASSWORD");

        System.out.println("DB_PASSWORD definida: " + (password != null));
        System.out.println("Tamanho da senha: " +
                (password == null ? 0 : password.length()));

        SpringApplication.run(EcommerceApplication.class, args);
    }

}
