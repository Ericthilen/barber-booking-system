package com.eric.barberbookingsystem.service;

import com.eric.barberbookingsystem.entity.Service;
import com.eric.barberbookingsystem.repository.ServiceRepository;

import java.util.List;

@org.springframework.stereotype.Service
public class ServiceService {

    private final ServiceRepository serviceRepository;

    public ServiceService(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    // Hämta alla tillgängliga tjänster (klippning, rakning etc)
    public List<com.eric.barberbookingsystem.entity.Service> getAllServices() {
        return serviceRepository.findAll();
    }

    // Hämta en specifik tjänst via ID
    public com.eric.barberbookingsystem.entity.Service getServiceById(Long id) {
        return serviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tjänst hittades inte med ID: " + id));
    }

    // Spara en ny tjänst
    public com.eric.barberbookingsystem.entity.Service saveService(com.eric.barberbookingsystem.entity.Service service) {
        return serviceRepository.save(service);
    }

    // Ta bort en tjänst
    public void deleteService(Long id) {
        serviceRepository.deleteById(id);
    }
}
