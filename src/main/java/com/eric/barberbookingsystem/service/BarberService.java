package com.eric.barberbookingsystem.service;

import com.eric.barberbookingsystem.entity.Barber;
import com.eric.barberbookingsystem.repository.BarberRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarberService {

    private final BarberRepository barberRepository;

    public BarberService(BarberRepository barberRepository) {
        this.barberRepository = barberRepository;
    }

    // Hämta alla frisörer
    public List<Barber> getAllBarbers() {
        return barberRepository.findAll();
    }

    // Hämta en specifik frisör via ID
    public Barber getBarberById(Long id) {
        return barberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Frisör hittades inte med ID: " + id));
    }

    // Spara en ny frisör (för admin senare)
    public Barber saveBarber(Barber barber) {
        return barberRepository.save(barber);
    }

    // Ta bort en frisör
    public void deleteBarber(Long id) {
        barberRepository.deleteById(id);
    }
}
