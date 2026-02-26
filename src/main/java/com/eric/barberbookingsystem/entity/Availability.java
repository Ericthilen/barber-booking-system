package com.eric.barberbookingsystem.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "availabilities")
public class Availability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "barber_id", nullable = false)
    private Barber barber;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

    // Om tiden redan är bokad eller inte
    @Column(nullable = false)
    private boolean isBooked;

    public Availability() {}

    public Availability(Long id, Barber barber, LocalDateTime startTime, LocalDateTime endTime, boolean isBooked) {
        this.id = id;
        this.barber = barber;
        this.startTime = startTime;
        this.endTime = endTime;
        this.isBooked = isBooked;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Barber getBarber() { return barber; }
    public void setBarber(Barber barber) { this.barber = barber; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public boolean isBooked() { return isBooked; }
    public void setBooked(boolean booked) { isBooked = booked; }

    public static AvailabilityBuilder builder() {
        return new AvailabilityBuilder();
    }

    public static class AvailabilityBuilder {
        private Barber barber;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private boolean isBooked;

        public AvailabilityBuilder barber(Barber barber) {
            this.barber = barber;
            return this;
        }

        public AvailabilityBuilder startTime(LocalDateTime startTime) {
            this.startTime = startTime;
            return this;
        }

        public AvailabilityBuilder endTime(LocalDateTime endTime) {
            this.endTime = endTime;
            return this;
        }

        public AvailabilityBuilder isBooked(boolean isBooked) {
            this.isBooked = isBooked;
            return this;
        }

        public Availability build() {
            Availability availability = new Availability();
            availability.setBarber(barber);
            availability.setStartTime(startTime);
            availability.setEndTime(endTime);
            availability.setBooked(isBooked);
            return availability;
        }
    }
}
