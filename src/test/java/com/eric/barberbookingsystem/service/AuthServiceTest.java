package com.eric.barberbookingsystem.service;

import com.eric.barberbookingsystem.dto.AuthResponse;
import com.eric.barberbookingsystem.dto.RegisterRequest;
import com.eric.barberbookingsystem.entity.Role;
import com.eric.barberbookingsystem.entity.User;
import com.eric.barberbookingsystem.repository.UserRepository;
import com.eric.barberbookingsystem.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthService authService;

    private JwtService jwtServiceReal = new JwtService();

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        // Vi kan inte mocka JwtService på Java 25 pga Mockito/ByteBuddy begränsningar,
        // så vi använder en riktig instans och injicerar den manuellt.
        authService = new AuthService(userRepository, passwordEncoder, jwtServiceReal, authenticationManager);
    }

    @Test
    void testRegister_Success() {
        // Arrange (Förberedelser)
        RegisterRequest request = new RegisterRequest("Eric", "Thilen", "eric@test.com", "password123");
        
        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");

        // Act (Utför handlingen)
        AuthResponse response = authService.register(request);

        // Assert (Kontrollera resultatet)
        assertNotNull(response);
        assertEquals("mockToken", response.getToken());
        assertEquals("eric@test.com", response.getEmail());
        
        // Verifiera att repository faktiskt anropades för att spara
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testRegister_EmailAlreadyExists() {
        // Arrange
        RegisterRequest request = new RegisterRequest("Eric", "Thilen", "eric@test.com", "password123");
        when(userRepository.existsByEmail("eric@test.com")).thenReturn(true);

        // Act & Assert
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            authService.register(request);
        });

        assertEquals("Email finns redan", exception.getMessage());
        verify(userRepository, never()).save(any(User.class));
    }
}
