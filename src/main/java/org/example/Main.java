package org.example;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication

public class Main {
    public static void main(String[] args) {

        System.out.println("Versiunea Java folosita la rularea aplicatiei este: " + System.getProperty("java.version"));
        SpringApplication.run(Main.class, args);

        }
}