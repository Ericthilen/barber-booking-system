package com.eric.barberbookingsystem.service;

import com.eric.barberbookingsystem.dto.BookingRequest;
import com.eric.barberbookingsystem.dto.BookingResponse;
import com.eric.barberbookingsystem.entity.*;
import com.eric.barberbookingsystem.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final BarberRepository barberRepository;
    private final ServiceRepository serviceRepository;
    private final AvailabilityRepository availabilityRepository;

    public BookingService(BookingRepository bookingRepository, UserRepository userRepository,
                          BarberRepository barberRepository, ServiceRepository serviceRepository,
                          AvailabilityRepository availabilityRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.barberRepository = barberRepository;
        this.serviceRepository = serviceRepository;
        this.availabilityRepository = availabilityRepository;
    }

    @Transactional
    public BookingResponse createBooking(BookingRequest request, String userEmail) {
        // 1. Hitta användaren
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Användare hittades inte"));

        // 2. Hitta tidsslotten och kolla om den är ledig
        Availability availability = availabilityRepository.findById(request.getAvailabilityId())
                .orElseThrow(() -> new RuntimeException("Tidsperioden hittades inte"));

        if (availability.isBooked()) {
            throw new IllegalStateException("Denna tid är tyvärr redan bokad");
        }

        // 3. Hitta frisör och tjänst
        Barber barber = barberRepository.findById(request.getBarberId())
                .orElseThrow(() -> new RuntimeException("Frisören hittades inte"));
        
        com.eric.barberbookingsystem.entity.Service service = serviceRepository.findById(request.getServiceId())
                .orElseThrow(() -> new RuntimeException("Tjänsten hittades inte"));

        // 4. Skapa bokningen
        Booking booking = Booking.builder()
                .user(user)
                .barber(barber)
                .service(service)
                .availability(availability)
                .build();

        // 5. Markera tiden som bokad
        availability.setBooked(true);
        availabilityRepository.save(availability);

        Booking savedBooking = bookingRepository.save(booking);

        // 6. Returnera ett svar (DTO)
        return mapToResponse(savedBooking);
    }

    public List<BookingResponse> getMyBookings(String userEmail) {
        return bookingRepository.findByUserEmail(userEmail)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void cancelBooking(Long bookingId, String userEmail) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Bokningen hittades inte"));

        // Kolla att det är rätt användare som avbokar
        if (!booking.getUser().getEmail().equals(userEmail)) {
            throw new RuntimeException("Du kan bara avboka dina egna tider");
        }

        // Affärsregel: Avbokning måste ske minst 24h innan
        if (booking.getAvailability().getStartTime().isBefore(LocalDateTime.now().plusHours(24))) {
            throw new IllegalStateException("Avbokning måste ske minst 24 timmar innan den bokade tiden");
        }

        // Markera tiden som ledig igen
        Availability availability = booking.getAvailability();
        availability.setBooked(false);
        availabilityRepository.save(availability);

        // Ta bort bokningen
        bookingRepository.delete(booking);
    }

    // Hjälpmetod för att göra om en Booking till en BookingResponse
    private BookingResponse mapToResponse(Booking booking) {
        return BookingResponse.builder()
                .id(booking.getId())
                .barberName(booking.getBarber().getName())
                .serviceName(booking.getService().getName())
                .startTime(booking.getAvailability().getStartTime())
                .endTime(booking.getAvailability().getEndTime())
                .price(booking.getService().getPrice().doubleValue())
                .build();
    }
}
