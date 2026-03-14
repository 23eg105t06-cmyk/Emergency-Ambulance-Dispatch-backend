package com.ambulance.dto;

import com.ambulance.model.Booking;
import java.time.LocalDateTime;

public class BookingDto {

    public static class CreateBookingRequest {
        private Long userId;
        private Double pickupLat;
        private Double pickupLng;
        private String pickupAddress;
        private String destinationAddress;
        public CreateBookingRequest() {}
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public Double getPickupLat() { return pickupLat; }
        public void setPickupLat(Double pickupLat) { this.pickupLat = pickupLat; }
        public Double getPickupLng() { return pickupLng; }
        public void setPickupLng(Double pickupLng) { this.pickupLng = pickupLng; }
        public String getPickupAddress() { return pickupAddress; }
        public void setPickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; }
        public String getDestinationAddress() { return destinationAddress; }
        public void setDestinationAddress(String destinationAddress) { this.destinationAddress = destinationAddress; }
    }

    public static class BookingResponse {
        private Long id; private Long userId; private String userName;
        private Long driverId; private String driverName; private String driverPhone;
        private String vehicleNumber; private Double pickupLat; private Double pickupLng;
        private String pickupAddress; private String destinationAddress;
        private Booking.BookingStatus status;
        private LocalDateTime createdTime; private LocalDateTime acceptedTime;
        private Double driverLat; private Double driverLng;

        public BookingResponse() {}

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public String getUserName() { return userName; }
        public void setUserName(String userName) { this.userName = userName; }
        public Long getDriverId() { return driverId; }
        public void setDriverId(Long driverId) { this.driverId = driverId; }
        public String getDriverName() { return driverName; }
        public void setDriverName(String driverName) { this.driverName = driverName; }
        public String getDriverPhone() { return driverPhone; }
        public void setDriverPhone(String driverPhone) { this.driverPhone = driverPhone; }
        public String getVehicleNumber() { return vehicleNumber; }
        public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }
        public Double getPickupLat() { return pickupLat; }
        public void setPickupLat(Double pickupLat) { this.pickupLat = pickupLat; }
        public Double getPickupLng() { return pickupLng; }
        public void setPickupLng(Double pickupLng) { this.pickupLng = pickupLng; }
        public String getPickupAddress() { return pickupAddress; }
        public void setPickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; }
        public String getDestinationAddress() { return destinationAddress; }
        public void setDestinationAddress(String destinationAddress) { this.destinationAddress = destinationAddress; }
        public Booking.BookingStatus getStatus() { return status; }
        public void setStatus(Booking.BookingStatus status) { this.status = status; }
        public LocalDateTime getCreatedTime() { return createdTime; }
        public void setCreatedTime(LocalDateTime createdTime) { this.createdTime = createdTime; }
        public LocalDateTime getAcceptedTime() { return acceptedTime; }
        public void setAcceptedTime(LocalDateTime acceptedTime) { this.acceptedTime = acceptedTime; }
        public Double getDriverLat() { return driverLat; }
        public void setDriverLat(Double driverLat) { this.driverLat = driverLat; }
        public Double getDriverLng() { return driverLng; }
        public void setDriverLng(Double driverLng) { this.driverLng = driverLng; }

        public static BookingResponseBuilder builder() { return new BookingResponseBuilder(); }

        public static class BookingResponseBuilder {
            private Long id; private Long userId; private String userName;
            private Long driverId; private String driverName; private String vehicleNumber;
            private Double pickupLat; private Double pickupLng;
            private String pickupAddress; private String destinationAddress;
            private Booking.BookingStatus status;
            private LocalDateTime createdTime; private LocalDateTime acceptedTime;
            private Double driverLat; private Double driverLng;

            public BookingResponseBuilder id(Long id) { this.id = id; return this; }
            public BookingResponseBuilder userId(Long userId) { this.userId = userId; return this; }
            public BookingResponseBuilder userName(String userName) { this.userName = userName; return this; }
            public BookingResponseBuilder driverId(Long driverId) { this.driverId = driverId; return this; }
            public BookingResponseBuilder driverName(String driverName) { this.driverName = driverName; return this; }
            public BookingResponseBuilder vehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; return this; }
            public BookingResponseBuilder pickupLat(Double pickupLat) { this.pickupLat = pickupLat; return this; }
            public BookingResponseBuilder pickupLng(Double pickupLng) { this.pickupLng = pickupLng; return this; }
            public BookingResponseBuilder pickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; return this; }
            public BookingResponseBuilder destinationAddress(String destinationAddress) { this.destinationAddress = destinationAddress; return this; }
            public BookingResponseBuilder status(Booking.BookingStatus status) { this.status = status; return this; }
            public BookingResponseBuilder createdTime(LocalDateTime createdTime) { this.createdTime = createdTime; return this; }
            public BookingResponseBuilder acceptedTime(LocalDateTime acceptedTime) { this.acceptedTime = acceptedTime; return this; }
            public BookingResponseBuilder driverLat(Double driverLat) { this.driverLat = driverLat; return this; }
            public BookingResponseBuilder driverLng(Double driverLng) { this.driverLng = driverLng; return this; }

            public BookingResponse build() {
                BookingResponse r = new BookingResponse();
                r.id=id; r.userId=userId; r.userName=userName;
                r.driverId=driverId; r.driverName=driverName; r.vehicleNumber=vehicleNumber;
                r.pickupLat=pickupLat; r.pickupLng=pickupLng;
                r.pickupAddress=pickupAddress; r.destinationAddress=destinationAddress;
                r.status=status; r.createdTime=createdTime; r.acceptedTime=acceptedTime;
                r.driverLat=driverLat; r.driverLng=driverLng; return r;
            }
        }
    }

    public static class AcceptRequest {
        private Long bookingId;
        private Long driverId;
        public AcceptRequest() {}
        public Long getBookingId() { return bookingId; }
        public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
        public Long getDriverId() { return driverId; }
        public void setDriverId(Long driverId) { this.driverId = driverId; }
    }

    public static class StatusUpdateRequest {
        private Long bookingId;
        private Booking.BookingStatus status;
        public StatusUpdateRequest() {}
        public Long getBookingId() { return bookingId; }
        public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
        public Booking.BookingStatus getStatus() { return status; }
        public void setStatus(Booking.BookingStatus status) { this.status = status; }
    }
}
