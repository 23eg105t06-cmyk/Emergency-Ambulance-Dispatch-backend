package com.ambulance.controller;

import com.ambulance.dto.BookingDto;
import com.ambulance.model.Ambulance;
import com.ambulance.model.Booking;
import com.ambulance.model.Driver;
import com.ambulance.model.User;
import com.ambulance.repository.AmbulanceRepository;
import com.ambulance.repository.UserRepository;
import com.ambulance.service.BookingService;
import com.ambulance.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final BookingService bookingService;
    private final DriverService driverService;
    private final UserRepository userRepository;
    private final AmbulanceRepository ambulanceRepository;

    @Autowired
    public AdminController(BookingService bookingService, DriverService driverService,
                           UserRepository userRepository, AmbulanceRepository ambulanceRepository) {
        this.bookingService = bookingService;
        this.driverService = driverService;
        this.userRepository = userRepository;
        this.ambulanceRepository = ambulanceRepository;
    }

    @GetMapping("/bookings")
    public ResponseEntity<List<BookingDto.BookingResponse>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @GetMapping("/drivers")
    public ResponseEntity<List<Driver>> getAllDrivers() {
        return ResponseEntity.ok(driverService.getAllDrivers());
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    @GetMapping("/ambulances")
    public ResponseEntity<List<Ambulance>> getAllAmbulances() {
        return ResponseEntity.ok(ambulanceRepository.findAll());
    }

    @PostMapping("/ambulances")
    public ResponseEntity<Ambulance> addAmbulance(@RequestBody Ambulance ambulance) {
        ambulance.setStatus(Ambulance.AmbulanceStatus.AVAILABLE);
        return ResponseEntity.ok(ambulanceRepository.save(ambulance));
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        long totalBookings = bookingService.getAllBookings().size();
        long totalDrivers = driverService.getAllDrivers().size();
        long activeBookings = bookingService.getAllBookings().stream()
                .filter(b -> b.getStatus() == Booking.BookingStatus.ACCEPTED
                        || b.getStatus() == Booking.BookingStatus.DISPATCHED)
                .count();
        long availableDrivers = driverService.getAvailableDrivers().size();
        return ResponseEntity.ok(Map.of(
                "totalBookings", totalBookings,
                "totalDrivers", totalDrivers,
                "activeBookings", activeBookings,
                "availableDrivers", availableDrivers
        ));
    }
}
