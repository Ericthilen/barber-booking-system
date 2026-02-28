package com.eric.barberbookingsystem.dto;

public class BookingRequest {
    private Long barberId;
    private Long serviceId;
    private Long availabilityId;

    public BookingRequest() {}

    public BookingRequest(Long barberId, Long serviceId, Long availabilityId) {
        this.barberId = barberId;
        this.serviceId = serviceId;
        this.availabilityId = availabilityId;
    }

    public Long getBarberId() { return barberId; }
    public void setBarberId(Long barberId) { this.barberId = barberId; }

    public Long getServiceId() { return serviceId; }
    public void setServiceId(Long serviceId) { this.serviceId = serviceId; }

    public Long getAvailabilityId() { return availabilityId; }
    public void setAvailabilityId(Long availabilityId) { this.availabilityId = availabilityId; }
}
