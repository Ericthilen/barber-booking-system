package com.eric.barberbookingsystem.controller;

import com.eric.barberbookingsystem.dto.BookingRequest;
import com.eric.barberbookingsystem.dto.BookingResponse;
import com.eric.barberbookingsystem.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // Skapa en ny bokning (kräver inloggning)
    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(@RequestBody BookingRequest request, Authentication authentication) {
        String email = authentication.getName(); // Hämtar email från JWT token
        return ResponseEntity.ok(bookingService.createBooking(request, email));
    }

    // Hämta inloggad användares bokningar
    @GetMapping("/my-bookings")
    public ResponseEntity<List<BookingResponse>> getMyBookings(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(bookingService.getMyBookings(email));
    }

    // Avboka en tid
    @DeleteMapping("/{id}")
    public ResponseEntity<String> cancelBooking(@PathVariable Long id, Authentication authentication) {
        String email = authentication.getName();
        bookingService.cancelBooking(id, email);
        return ResponseEntity.ok("Bokningen har avbokats");
    }
}
