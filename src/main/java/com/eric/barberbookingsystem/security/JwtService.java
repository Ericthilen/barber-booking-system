package com.eric.barberbookingsystem.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    // Hämtar hemligheten från application.yml
    @Value("${jwt.secret:defaultSecretKeyWithEnoughEntropyForHMACSHA256}")
    private String secretKey;

    // Hur länge token ska vara giltig (t.ex. 24 timmar)
    @Value("${jwt.expiration:86400000}")
    private long jwtExpiration;

    // Skapar en ny JWT token för en användare (email används som subject)
    public String generateToken(String email, String role) {
        return Jwts.builder()
                .subject(email)
                .claim("role", role) // Lägg till rollen i token så frontend kan läsa den
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(getSignInKey())
                .compact();
    }

    // Hämtar ut email (subject) från token
    public String extractEmail(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        
        return claims.getSubject();
    }

    // Kontrollerar om token har gått ut
    public boolean isTokenExpired(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        
        return claims.getExpiration().before(new Date());
    }

    // Hjälpmetod för att skapa en nyckel från hemligheten i konfigurationen
    private SecretKey getSignInKey() {
        byte[] keyBytes = secretKey.getBytes(StandardCharsets.UTF_8);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
