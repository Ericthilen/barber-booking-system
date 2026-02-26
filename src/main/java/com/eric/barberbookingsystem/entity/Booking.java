package com.eric.barberbookingsystem.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user; // Kunden som bokat

    @ManyToOne
    @JoinColumn(name = "barber_id", nullable = false)
    private Barber barber;

    @ManyToOne
    @JoinColumn(name = "service_id", nullable = false)
    private Service service;

    @OneToOne
    @JoinColumn(name = "availability_id", nullable = false)
    private Availability availability; // Den specifika tidsslotten

    @Column(nullable = false)
    private LocalDateTime bookingDate; // När själva bokningen skapades

    public Booking() {}

    public Booking(Long id, User user, Barber barber, Service service, Availability availability, LocalDateTime bookingDate) {
        this.id = id;
        this.user = user;
        this.barber = barber;
        this.service = service;
        this.availability = availability;
        this.bookingDate = bookingDate;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Barber getBarber() { return barber; }
    public void setBarber(Barber barber) { this.barber = barber; }

    public Service getService() { return service; }
    public void setService(Service service) { this.service = service; }

    public Availability getAvailability() { return availability; }
    public void setAvailability(Availability availability) { this.availability = availability; }

    public LocalDateTime getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDateTime bookingDate) { this.bookingDate = bookingDate; }

    @PrePersist
    public void prePersist() {
        this.bookingDate = LocalDateTime.now();
    }

    public static BookingBuilder builder() {
        return new BookingBuilder();
    }

    public static class BookingBuilder {
        private Long id;
        private User user;
        private Barber barber;
        private Service service;
        private Availability availability;

        public BookingBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public BookingBuilder user(User user) {
            this.user = user;
            return this;
        }

        public BookingBuilder barber(Barber barber) {
            this.barber = barber;
            return this;
        }

        public BookingBuilder service(Service service) {
            this.service = service;
            return this;
        }

        public BookingBuilder availability(Availability availability) {
            this.availability = availability;
            return this;
        }

        public Booking build() {
            Booking booking = new Booking();
            booking.setId(id);
            booking.setUser(user);
            booking.setBarber(barber);
            booking.setService(service);
            booking.setAvailability(availability);
            return booking;
        }
    }
}
