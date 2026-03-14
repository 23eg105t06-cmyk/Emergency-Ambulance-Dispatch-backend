package com.ambulance.dto;

public class LocationDto {

    public static class UpdateLocationRequest {
        private Long driverId;
        private Double lat;
        private Double lng;
        public UpdateLocationRequest() {}
        public Long getDriverId() { return driverId; }
        public void setDriverId(Long driverId) { this.driverId = driverId; }
        public Double getLat() { return lat; }
        public void setLat(Double lat) { this.lat = lat; }
        public Double getLng() { return lng; }
        public void setLng(Double lng) { this.lng = lng; }
    }

    public static class LocationResponse {
        private Long driverId;
        private Double lat;
        private Double lng;
        private Long bookingId;
        public LocationResponse() {}
        public Long getDriverId() { return driverId; }
        public void setDriverId(Long driverId) { this.driverId = driverId; }
        public Double getLat() { return lat; }
        public void setLat(Double lat) { this.lat = lat; }
        public Double getLng() { return lng; }
        public void setLng(Double lng) { this.lng = lng; }
        public Long getBookingId() { return bookingId; }
        public void setBookingId(Long bookingId) { this.bookingId = bookingId; }

        public static LocationResponseBuilder builder() { return new LocationResponseBuilder(); }

        public static class LocationResponseBuilder {
            private Long driverId; private Double lat; private Double lng; private Long bookingId;
            public LocationResponseBuilder driverId(Long driverId) { this.driverId = driverId; return this; }
            public LocationResponseBuilder lat(Double lat) { this.lat = lat; return this; }
            public LocationResponseBuilder lng(Double lng) { this.lng = lng; return this; }
            public LocationResponseBuilder bookingId(Long bookingId) { this.bookingId = bookingId; return this; }
            public LocationResponse build() {
                LocationResponse r = new LocationResponse();
                r.driverId=driverId; r.lat=lat; r.lng=lng; r.bookingId=bookingId; return r;
            }
        }
    }
}
