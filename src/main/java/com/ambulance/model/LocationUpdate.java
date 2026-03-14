package com.ambulance.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "location_updates")
public class LocationUpdate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "driver_id", nullable = false)
    private Driver driver;

    @Column(nullable = false)
    private Double lat;

    @Column(nullable = false)
    private Double lng;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime timestamp;

    public LocationUpdate() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
    public Double getLat() { return lat; }
    public void setLat(Double lat) { this.lat = lat; }
    public Double getLng() { return lng; }
    public void setLng(Double lng) { this.lng = lng; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public static LocationUpdateBuilder builder() { return new LocationUpdateBuilder(); }

    public static class LocationUpdateBuilder {
        private Driver driver; private Double lat; private Double lng;
        public LocationUpdateBuilder driver(Driver driver) { this.driver = driver; return this; }
        public LocationUpdateBuilder lat(Double lat) { this.lat = lat; return this; }
        public LocationUpdateBuilder lng(Double lng) { this.lng = lng; return this; }
        public LocationUpdate build() {
            LocationUpdate l = new LocationUpdate();
            l.driver = driver; l.lat = lat; l.lng = lng; return l;
        }
    }
}
