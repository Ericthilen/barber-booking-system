package com.eric.barberbookingsystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "barbers")
public class Barber {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String description;

    // Här kan vi lägga till profilbild senare om vi vill
    private String imageUrl;

    public Barber() {}

    public Barber(Long id, String name, String description, String imageUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public static BarberBuilder builder() {
        return new BarberBuilder();
    }

    public static class BarberBuilder {
        private String name;
        private String description;
        private String imageUrl;

        public BarberBuilder name(String name) {
            this.name = name;
            return this;
        }

        public BarberBuilder description(String description) {
            this.description = description;
            return this;
        }

        public BarberBuilder imageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
            return this;
        }

        public Barber build() {
            Barber barber = new Barber();
            barber.setName(name);
            barber.setDescription(description);
            barber.setImageUrl(imageUrl);
            return barber;
        }
    }
}
