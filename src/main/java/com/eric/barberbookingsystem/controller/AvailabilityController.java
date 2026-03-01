package com.eric.barberbookingsystem.controller;

import com.eric.barberbookingsystem.entity.Availability;
import com.eric.barberbookingsystem.service.AvailabilityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/availabilities")
public class AvailabilityController {

    private final AvailabilityService availabilityService;

    public AvailabilityController(AvailabilityService availabilityService) {
        this.availabilityService = availabilityService;
    }

    // Hämta alla tider
    @GetMapping
    public ResponseEntity<List<Availability>> getAllAvailabilities() {
        return ResponseEntity.ok(availabilityService.getAllAvailabilities());
    }

    // Hämta lediga tider för en specifik frisör
    @GetMapping("/barber/{barberId}")
    public ResponseEntity<List<Availability>> getAvailableTimes(@PathVariable Long barberId) {
        return ResponseEntity.ok(availabilityService.getAvailableTimesByBarber(barberId));
    }
}
