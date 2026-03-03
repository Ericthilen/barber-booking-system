package com.eric.barberbookingsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BarberBookingSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(BarberBookingSystemApplication.class, args);
        System.out.println("\n-------------------------------------------");
        System.out.println("   Välkommen till Frisörsalongen! ✂️");
        System.out.println("   Appen körs nu på: http://localhost:8080");
        System.out.println("-------------------------------------------\n");
    }

}
