package com.ambulance.controller;

import com.ambulance.dto.BookingDto;
import com.ambulance.model.Driver;
import com.ambulance.service.BookingService;
import com.ambulance.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/driver")
public class DriverController {

    private final DriverService driverService;
    private final BookingService bookingService;

    @Autowired
    public DriverController(DriverService driverService, BookingService bookingService) {
        this.driverService = driverService;
        this.bookingService = bookingService;
    }

    @PostMapping("/accept")
    public ResponseEntity<BookingDto.BookingResponse> acceptBooking(@RequestBody BookingDto.AcceptRequest request) {
        return ResponseEntity.ok(bookingService.acceptBooking(request));
    }

    @PostMapping("/status")
    public ResponseEntity<Map<String, String>> updateStatus(@RequestParam Long driverId, @RequestParam Driver.DriverStatus status) {
        driverService.updateStatus(driverId, status);
        return ResponseEntity.ok(Map.of("message", "Status updated to " + status));
    }

    @GetMapping("/{driverId}")
    public ResponseEntity<Driver> getDriver(@PathVariable Long driverId) {
        return ResponseEntity.ok(driverService.getDriverById(driverId));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Driver> getDriverByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(driverService.getDriverByUserId(userId));
    }

    @GetMapping("/available")
    public ResponseEntity<List<Driver>> getAvailableDrivers() {
        return ResponseEntity.ok(driverService.getAvailableDrivers());
    }

    @GetMapping("/{driverId}/bookings")
    public ResponseEntity<List<BookingDto.BookingResponse>> getDriverBookings(@PathVariable Long driverId) {
        return ResponseEntity.ok(bookingService.getDriverBookings(driverId));
    }
}
