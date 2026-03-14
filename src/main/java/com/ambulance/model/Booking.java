package com.ambulance.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;

    @Column(name = "pickup_lat", nullable = false)
    private Double pickupLat;

    @Column(name = "pickup_lng", nullable = false)
    private Double pickupLng;

    @Column(name = "pickup_address")
    private String pickupAddress;

    @Column(name = "destination_address")
    private String destinationAddress;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status;

    @CreationTimestamp
    @Column(name = "created_time", nullable = false, updatable = false)
    private LocalDateTime createdTime;

    @Column(name = "accepted_time")
    private LocalDateTime acceptedTime;

    @Column(name = "completed_time")
    private LocalDateTime completedTime;

    @Column(name = "request_timeout")
    private LocalDateTime requestTimeout;

    public enum BookingStatus {
        PENDING, SEARCHING, ACCEPTED, DISPATCHED, PICKED_UP, COMPLETED, CANCELLED
    }

    public Booking() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
    public Double getPickupLat() { return pickupLat; }
    public void setPickupLat(Double pickupLat) { this.pickupLat = pickupLat; }
    public Double getPickupLng() { return pickupLng; }
    public void setPickupLng(Double pickupLng) { this.pickupLng = pickupLng; }
    public String getPickupAddress() { return pickupAddress; }
    public void setPickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; }
    public String getDestinationAddress() { return destinationAddress; }
    public void setDestinationAddress(String destinationAddress) { this.destinationAddress = destinationAddress; }
    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }
    public LocalDateTime getCreatedTime() { return createdTime; }
    public void setCreatedTime(LocalDateTime createdTime) { this.createdTime = createdTime; }
    public LocalDateTime getAcceptedTime() { return acceptedTime; }
    public void setAcceptedTime(LocalDateTime acceptedTime) { this.acceptedTime = acceptedTime; }
    public LocalDateTime getCompletedTime() { return completedTime; }
    public void setCompletedTime(LocalDateTime completedTime) { this.completedTime = completedTime; }
    public LocalDateTime getRequestTimeout() { return requestTimeout; }
    public void setRequestTimeout(LocalDateTime requestTimeout) { this.requestTimeout = requestTimeout; }

    public static BookingBuilder builder() { return new BookingBuilder(); }

    public static class BookingBuilder {
        private User user; private Driver driver;
        private Double pickupLat; private Double pickupLng;
        private String pickupAddress; private String destinationAddress;
        private BookingStatus status;

        public BookingBuilder user(User user) { this.user = user; return this; }
        public BookingBuilder driver(Driver driver) { this.driver = driver; return this; }
        public BookingBuilder pickupLat(Double pickupLat) { this.pickupLat = pickupLat; return this; }
        public BookingBuilder pickupLng(Double pickupLng) { this.pickupLng = pickupLng; return this; }
        public BookingBuilder pickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; return this; }
        public BookingBuilder destinationAddress(String destinationAddress) { this.destinationAddress = destinationAddress; return this; }
        public BookingBuilder status(BookingStatus status) { this.status = status; return this; }

        public Booking build() {
            Booking b = new Booking();
            b.user = user; b.driver = driver;
            b.pickupLat = pickupLat; b.pickupLng = pickupLng;
            b.pickupAddress = pickupAddress; b.destinationAddress = destinationAddress;
            b.status = status;
            return b;
        }
    }
}
