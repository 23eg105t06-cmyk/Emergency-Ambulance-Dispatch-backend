package com.ambulance.controller;

import com.ambulance.dto.BookingDto;
import com.ambulance.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    @Autowired
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<BookingDto.BookingResponse> createBooking(@RequestBody BookingDto.CreateBookingRequest request) {
        return ResponseEntity.ok(bookingService.createBooking(request));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookingDto.BookingResponse>> getUserBookings(@PathVariable Long userId) {
        return ResponseEntity.ok(bookingService.getUserBookings(userId));
    }

    @GetMapping("/driver/{driverId}")
    public ResponseEntity<List<BookingDto.BookingResponse>> getDriverBookings(@PathVariable Long driverId) {
        return ResponseEntity.ok(bookingService.getDriverBookings(driverId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingDto.BookingResponse> getBooking(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }

    @GetMapping
    public ResponseEntity<List<BookingDto.BookingResponse>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @PostMapping("/status")
    public ResponseEntity<BookingDto.BookingResponse> updateStatus(@RequestBody BookingDto.StatusUpdateRequest request) {
        return ResponseEntity.ok(bookingService.updateBookingStatus(request));
    }
}
