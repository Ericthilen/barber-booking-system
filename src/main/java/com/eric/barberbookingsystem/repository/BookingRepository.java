package com.eric.barberbookingsystem.repository;

import com.eric.barberbookingsystem.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    // Hitta alla bokningar för en specifik användare (Mina bokningar)
    List<Booking> findByUserEmail(String email);
    
    // Kolla om en tid redan är bokad (extra säkerhet utöver isBooked-flaggan)
    boolean existsByAvailabilityId(Long availabilityId);
}
