package com.eric.barberbookingsystem.repository;

import com.eric.barberbookingsystem.entity.Availability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AvailabilityRepository extends JpaRepository<Availability, Long> {
    
    // Hitta alla lediga tider för en specifik frisör
    List<Availability> findByBarberIdAndIsBookedFalse(Long barberId);
    
    // Hitta alla tider som inte är bokade (för hela salongen)
    List<Availability> findByIsBookedFalse();
}
