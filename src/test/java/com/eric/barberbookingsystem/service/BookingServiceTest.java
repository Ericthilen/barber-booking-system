package com.eric.barberbookingsystem.service;

import com.eric.barberbookingsystem.entity.Availability;
import com.eric.barberbookingsystem.entity.Booking;
import com.eric.barberbookingsystem.entity.User;
import com.eric.barberbookingsystem.repository.BookingRepository;
import com.eric.barberbookingsystem.repository.AvailabilityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private AvailabilityRepository availabilityRepository;

    @InjectMocks
    private BookingService bookingService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCancelBooking_TooLate() {
        // Arrange
        Long bookingId = 1L;
        String userEmail = "eric@test.com";
        
        User user = User.builder().email(userEmail).build();
        // Skapa en tid som börjar om bara 2 timmar (mindre än 24h)
        Availability availability = Availability.builder()
                .startTime(LocalDateTime.now().plusHours(2))
                .build();
        
        Booking booking = Booking.builder()
                .id(bookingId)
                .user(user)
                .availability(availability)
                .build();

        when(bookingRepository.findById(bookingId)).thenReturn(Optional.of(booking));

        // Act & Assert
        Exception exception = assertThrows(IllegalStateException.class, () -> {
            bookingService.cancelBooking(bookingId, userEmail);
        });

        assertEquals("Avbokning måste ske minst 24 timmar innan den bokade tiden", exception.getMessage());
        verify(bookingRepository, never()).delete(any());
    }

    @Test
    void testCancelBooking_WrongUser() {
        // Arrange
        Long bookingId = 1L;
        User user = User.builder().email("owner@test.com").build();
        Booking booking = Booking.builder().user(user).build();

        when(bookingRepository.findById(bookingId)).thenReturn(Optional.of(booking));

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> {
            bookingService.cancelBooking(bookingId, "hacker@test.com");
        });

        assertEquals("Du kan bara avboka dina egna tider", exception.getMessage());
    }
}
