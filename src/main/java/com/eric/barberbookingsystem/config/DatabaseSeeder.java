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

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {

            if (userRepository.findByEmail("admin@barber.se").isEmpty()) {

                User admin = User.builder()
                        .firstName("Admin")
                        .lastName("User")
                        .email("admin@barber.se")
                        .password(passwordEncoder.encode("BarberMaster2026!#"))
                        .role(Role.ADMIN)
                        .build();

                userRepository.save(admin);
                System.out.println("[DB] En ny admin-användare skapades: admin@barber.se / BarberMaster2026!#");
            } else {
                System.out.println("[DB] Admin-användaren finns redan i databasen.");
            }
        };
    }
}
