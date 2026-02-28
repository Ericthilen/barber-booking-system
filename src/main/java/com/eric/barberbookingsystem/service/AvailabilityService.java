package com.eric.barberbookingsystem.service;

import com.eric.barberbookingsystem.entity.Availability;
import com.eric.barberbookingsystem.repository.AvailabilityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AvailabilityService {

    private final AvailabilityRepository availabilityRepository;

    public AvailabilityService(AvailabilityRepository availabilityRepository) {
        this.availabilityRepository = availabilityRepository;
    }

    // Hämta alla tider i systemet
    public List<Availability> getAllAvailabilities() {
        return availabilityRepository.findAll();
    }

    // Hämta bara lediga tider för en viss frisör
    public List<Availability> getAvailableTimesByBarber(Long barberId) {
        return availabilityRepository.findByBarberIdAndIsBookedFalse(barberId);
    }

    // Skapa en ny ledig tid (för admin senare)
    public Availability createAvailability(Availability availability) {
        return availabilityRepository.save(availability);
    }
}
