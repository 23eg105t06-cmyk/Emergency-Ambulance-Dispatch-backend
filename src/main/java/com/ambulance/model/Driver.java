package com.ambulance.model;

import jakarta.persistence.*;

@Entity
@Table(name = "drivers")
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToOne
    @JoinColumn(name = "ambulance_id")
    private Ambulance ambulance;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DriverStatus status;

    @Column(name = "current_lat")
    private Double currentLat;

    @Column(name = "current_lng")
    private Double currentLng;

    public enum DriverStatus { AVAILABLE, BUSY, OFFLINE }

    public Driver() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Ambulance getAmbulance() { return ambulance; }
    public void setAmbulance(Ambulance ambulance) { this.ambulance = ambulance; }
    public DriverStatus getStatus() { return status; }
    public void setStatus(DriverStatus status) { this.status = status; }
    public Double getCurrentLat() { return currentLat; }
    public void setCurrentLat(Double currentLat) { this.currentLat = currentLat; }
    public Double getCurrentLng() { return currentLng; }
    public void setCurrentLng(Double currentLng) { this.currentLng = currentLng; }

    public static DriverBuilder builder() { return new DriverBuilder(); }

    public static class DriverBuilder {
        private User user; private Ambulance ambulance;
        private DriverStatus status; private Double currentLat; private Double currentLng;
        public DriverBuilder user(User user) { this.user = user; return this; }
        public DriverBuilder ambulance(Ambulance ambulance) { this.ambulance = ambulance; return this; }
        public DriverBuilder status(DriverStatus status) { this.status = status; return this; }
        public DriverBuilder currentLat(Double currentLat) { this.currentLat = currentLat; return this; }
        public DriverBuilder currentLng(Double currentLng) { this.currentLng = currentLng; return this; }
        public Driver build() {
            Driver d = new Driver(); d.user=user; d.ambulance=ambulance;
            d.status=status; d.currentLat=currentLat; d.currentLng=currentLng; return d;
        }
    }
}
