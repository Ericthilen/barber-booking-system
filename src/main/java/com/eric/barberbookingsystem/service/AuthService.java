package com.eric.barberbookingsystem.service;

import com.eric.barberbookingsystem.dto.AuthResponse;
import com.eric.barberbookingsystem.dto.LoginRequest;
import com.eric.barberbookingsystem.dto.RegisterRequest;
import com.eric.barberbookingsystem.entity.Role;
import com.eric.barberbookingsystem.entity.User;
import com.eric.barberbookingsystem.repository.UserRepository;
import com.eric.barberbookingsystem.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, 
                       JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public AuthResponse register(RegisterRequest request) {
        // Kolla om email redan finns
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalStateException("Email finns redan");
        }

        // Skapa en ny användare
        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword())) // Kryptera lösenordet!
                .role(Role.USER) // Standardroll är USER
                .build();

        userRepository.save(user);

        // Generera token
        String token = jwtService.generateToken(user.getEmail(), user.getRole().name());

        return AuthResponse.builder()
                .token(token)
                .email(user.getEmail())
                .build();
    }

    public AuthResponse login(LoginRequest request) {
        // Använd Spring Security för att kolla email och lösenord
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        // Om vi kommer hit var inloggningen lyckad
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalStateException("Användare hittades inte efter inloggning"));

        String token = jwtService.generateToken(user.getEmail(), user.getRole().name());

        return AuthResponse.builder()
                .token(token)
                .email(user.getEmail())
                .build();
    }
}
