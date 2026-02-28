package com.eric.barberbookingsystem.dto;

import java.time.LocalDateTime;

public class BookingResponse {
    private Long id;
    private String barberName;
    private String serviceName;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private double price;

    public BookingResponse() {}

    public BookingResponse(Long id, String barberName, String serviceName, LocalDateTime startTime, LocalDateTime endTime, double price) {
        this.id = id;
        this.barberName = barberName;
        this.serviceName = serviceName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.price = price;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBarberName() { return barberName; }
    public void setBarberName(String barberName) { this.barberName = barberName; }

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public static BookingResponseBuilder builder() {
        return new BookingResponseBuilder();
    }

    public static class BookingResponseBuilder {
        private Long id;
        private String barberName;
        private String serviceName;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private double price;

        public BookingResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public BookingResponseBuilder barberName(String barberName) {
            this.barberName = barberName;
            return this;
        }

        public BookingResponseBuilder serviceName(String serviceName) {
            this.serviceName = serviceName;
            return this;
        }

        public BookingResponseBuilder startTime(LocalDateTime startTime) {
            this.startTime = startTime;
            return this;
        }

        public BookingResponseBuilder endTime(LocalDateTime endTime) {
            this.endTime = endTime;
            return this;
        }

        public BookingResponseBuilder price(double price) {
            this.price = price;
            return this;
        }

        public BookingResponse build() {
            return new BookingResponse(id, barberName, serviceName, startTime, endTime, price);
        }
    }
}
