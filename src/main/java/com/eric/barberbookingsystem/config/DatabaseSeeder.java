package com.eric.barberbookingsystem.config;

import com.eric.barberbookingsystem.entity.Role;
import com.eric.barberbookingsystem.entity.User;
import com.eric.barberbookingsystem.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DatabaseSeeder {

    // Den här metoden körs automatiskt varje gång applikationen startar
    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Kolla om det redan finns en admin för att inte skapa dubbletter
            if (userRepository.findByEmail("admin@barber.se").isEmpty()) {
                
                // Skapa en ny admin-användare
                User admin = User.builder()
                        .firstName("Admin")
                        .lastName("User")
                        .email("admin@barber.se")
                        .password(passwordEncoder.encode("admin123")) // Lösenordet krypteras!
                        .role(Role.ADMIN)
                        .build();

                // Spara admin-användaren i databasen
                userRepository.save(admin);
                System.out.println("[DB] En ny admin-användare skapades: admin@barber.se / admin123");
            } else {
                System.out.println("[DB] Admin-användaren finns redan i databasen.");
            }
        };
    }
}
