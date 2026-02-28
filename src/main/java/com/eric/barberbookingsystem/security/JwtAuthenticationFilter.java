package com.eric.barberbookingsystem.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    // Konstruktor för att skjuta in våra tjänster
    public JwtAuthenticationFilter(JwtService jwtService, UserDetailsService userDetailsService) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        // Hämta Authorization-headern från requesten
        String authHeader = request.getHeader("Authorization");

        // Om headern saknas eller inte börjar med "Bearer ", gå vidare till nästa filter
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Ta ut själva token (ta bort "Bearer " delen)
        String jwt = authHeader.substring(7);
        String userEmail = jwtService.extractEmail(jwt);

        // Om vi hittade en email och användaren inte redan är inloggad i systemet
        if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            
            // Hämta användarens detaljer från databasen via vår UserDetailsService
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);

            // Kolla om token fortfarande är giltig
            if (!jwtService.isTokenExpired(jwt)) {
                
                // Skapa ett objekt som representerar att användaren är inloggad
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );
                
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                
                // Sätt inloggningen i säkerhets-kontexten
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        
        // Gå vidare till nästa filter i kedjan
        filterChain.doFilter(request, response);
    }
}
