package com.ambulance.service;

import com.ambulance.dto.LocationDto;
import com.ambulance.model.Booking;
import com.ambulance.model.Driver;
import com.ambulance.model.LocationUpdate;
import com.ambulance.repository.BookingRepository;
import com.ambulance.repository.DriverRepository;
import com.ambulance.repository.LocationUpdateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class LocationService {

    private final DriverRepository driverRepository;
    private final LocationUpdateRepository locationUpdateRepository;
    private final BookingRepository bookingRepository;
    private final NotificationService notificationService;

    @Autowired
    public LocationService(DriverRepository driverRepository,
                           LocationUpdateRepository locationUpdateRepository,
                           BookingRepository bookingRepository,
                           NotificationService notificationService) {
        this.driverRepository = driverRepository;
        this.locationUpdateRepository = locationUpdateRepository;
        this.bookingRepository = bookingRepository;
        this.notificationService = notificationService;
    }

    @Transactional
    public void updateDriverLocation(LocationDto.UpdateLocationRequest request) {
        Driver driver = driverRepository.findById(request.getDriverId())
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        driver.setCurrentLat(request.getLat());
        driver.setCurrentLng(request.getLng());
        driverRepository.save(driver);

        LocationUpdate locationUpdate = new LocationUpdate();
        locationUpdate.setDriver(driver);
        locationUpdate.setLat(request.getLat());
        locationUpdate.setLng(request.getLng());
        locationUpdateRepository.save(locationUpdate);

        Optional<Booking> activeBooking = bookingRepository.findByDriverAndStatus(driver, Booking.BookingStatus.DISPATCHED);
        if (activeBooking.isEmpty()) {
            activeBooking = bookingRepository.findByDriverAndStatus(driver, Booking.BookingStatus.ACCEPTED);
        }

        activeBooking.ifPresent(booking -> {
            LocationDto.LocationResponse locationResponse = LocationDto.LocationResponse.builder()
                    .driverId(driver.getId())
                    .lat(request.getLat())
                    .lng(request.getLng())
                    .bookingId(booking.getId())
                    .build();
            notificationService.broadcastDriverLocation(booking.getId(), locationResponse);
        });
    }

    public LocationDto.LocationResponse getDriverLocation(Long driverId) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        return LocationDto.LocationResponse.builder()
                .driverId(driverId)
                .lat(driver.getCurrentLat())
                .lng(driver.getCurrentLng())
                .build();
    }
}
