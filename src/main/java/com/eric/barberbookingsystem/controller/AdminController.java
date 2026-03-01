package com.eric.barberbookingsystem.controller;

import com.eric.barberbookingsystem.entity.Barber;
import com.eric.barberbookingsystem.entity.Service;
import com.eric.barberbookingsystem.entity.Availability;
import com.eric.barberbookingsystem.service.BarberService;
import com.eric.barberbookingsystem.service.ServiceService;
import com.eric.barberbookingsystem.service.AvailabilityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final BarberService barberService;
    private final ServiceService serviceService;
    private final AvailabilityService availabilityService;

    public AdminController(BarberService barberService, ServiceService serviceService, 
                           AvailabilityService availabilityService) {
        this.barberService = barberService;
        this.serviceService = serviceService;
        this.availabilityService = availabilityService;
    }

    // --- Frisörer ---
    @PostMapping("/barbers")
    public ResponseEntity<Barber> addBarber(@RequestBody Barber barber) {
        return ResponseEntity.ok(barberService.saveBarber(barber));
    }

    @DeleteMapping("/barbers/{id}")
    public ResponseEntity<String> deleteBarber(@PathVariable Long id) {
        barberService.deleteBarber(id);
        return ResponseEntity.ok("Frisör borttagen");
    }

    // --- Tjänster ---
    @PostMapping("/services")
    public ResponseEntity<Service> addService(@RequestBody Service service) {
        return ResponseEntity.ok(serviceService.saveService(service));
    }

    @DeleteMapping("/services/{id}")
    public ResponseEntity<String> deleteService(@PathVariable Long id) {
        serviceService.deleteService(id);
        return ResponseEntity.ok("Tjänst borttagen");
    }

    // --- Tider (Availability) ---
    @PostMapping("/availabilities")
    public ResponseEntity<Availability> addAvailability(@RequestBody Availability availability) {
        return ResponseEntity.ok(availabilityService.createAvailability(availability));
    }
}
