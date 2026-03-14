package com.ambulance.service;

import com.ambulance.model.Driver;
import com.ambulance.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DriverService {

    private final DriverRepository driverRepository;

    @Autowired
    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public Driver getDriverById(Long id) {
        return driverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Driver not found with id: " + id));
    }

    public Driver getDriverByUserId(Long userId) {
        return driverRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Driver profile not found for user: " + userId));
    }

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public List<Driver> getAvailableDrivers() {
        return driverRepository.findByStatus(Driver.DriverStatus.AVAILABLE);
    }

    @Transactional
    public Driver updateStatus(Long driverId, Driver.DriverStatus status) {
        Driver driver = getDriverById(driverId);
        driver.setStatus(status);
        return driverRepository.save(driver);
    }

    @Transactional
    public Driver updateLocation(Long driverId, Double lat, Double lng) {
        Driver driver = getDriverById(driverId);
        driver.setCurrentLat(lat);
        driver.setCurrentLng(lng);
        return driverRepository.save(driver);
    }
}
