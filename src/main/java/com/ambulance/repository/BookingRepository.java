package com.ambulance.repository;

import com.ambulance.model.Booking;
import com.ambulance.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserId(Long userId);
    List<Booking> findByDriverId(Long driverId);
    List<Booking> findByStatus(Booking.BookingStatus status);
    Optional<Booking> findByDriverAndStatus(Driver driver, Booking.BookingStatus status);
    List<Booking> findAllByOrderByCreatedTimeDesc();
}
