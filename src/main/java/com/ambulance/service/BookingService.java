package com.ambulance.service;

import com.ambulance.dto.BookingDto;
import com.ambulance.model.Booking;
import com.ambulance.model.Driver;
import com.ambulance.repository.BookingRepository;
import com.ambulance.repository.DriverRepository;
import com.ambulance.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class BookingService {

    private static final Logger log = LoggerFactory.getLogger(BookingService.class);

    private final BookingRepository bookingRepository;
    private final DriverRepository driverRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;
    private final Map<Long, Set<Long>> triedDriversMap = new ConcurrentHashMap<>();

    @Autowired
    public BookingService(BookingRepository bookingRepository,
                          DriverRepository driverRepository,
                          UserRepository userRepository,
                          NotificationService notificationService) {
        this.bookingRepository = bookingRepository;
        this.driverRepository = driverRepository;
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }

    @Transactional
    public BookingDto.BookingResponse createBooking(BookingDto.CreateBookingRequest request) {
        var user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Booking booking = Booking.builder()
                .user(user)
                .pickupLat(request.getPickupLat())
                .pickupLng(request.getPickupLng())
                .pickupAddress(request.getPickupAddress())
                .destinationAddress(request.getDestinationAddress())
                .status(Booking.BookingStatus.SEARCHING)
                .build();
        booking = bookingRepository.save(booking);
        triedDriversMap.put(booking.getId(), new HashSet<>());
        dispatchToNearestDriver(booking);
        return mapToResponse(booking);
    }

    @Transactional
    public void dispatchToNearestDriver(Booking booking) {
        Set<Long> triedDrivers = triedDriversMap.getOrDefault(booking.getId(), new HashSet<>());

        List<Driver> nearestDrivers = driverRepository.findNearestAvailableDrivers(
                booking.getPickupLat(), booking.getPickupLng());

        Optional<Driver> nextDriver = nearestDrivers.stream()
                .filter(d -> !triedDrivers.contains(d.getId()))
                .findFirst();

        if (nextDriver.isEmpty()) {
            booking.setStatus(Booking.BookingStatus.CANCELLED);
            bookingRepository.save(booking);
            triedDriversMap.remove(booking.getId());
            notificationService.notifyUser(booking.getUser().getId(), mapToResponse(booking));
            log.warn("No available drivers for booking {}", booking.getId());
            return;
        }

        Driver driver = nextDriver.get();
        triedDrivers.add(driver.getId());
        triedDriversMap.put(booking.getId(), triedDrivers);
        booking.setRequestTimeout(LocalDateTime.now().plusSeconds(60));
        bookingRepository.save(booking);

        log.info("Dispatching booking {} to driver {}", booking.getId(), driver.getId());
        notificationService.notifyDriver(driver.getId(), mapToResponse(booking));
        notificationService.notifyUser(booking.getUser().getId(), mapToResponse(booking));
    }

    @Transactional
    public BookingDto.BookingResponse acceptBooking(BookingDto.AcceptRequest request) {
        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getStatus() != Booking.BookingStatus.SEARCHING) {
            throw new RuntimeException("Booking is no longer available");
        }

        Driver driver = driverRepository.findById(request.getDriverId())
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        driver.setStatus(Driver.DriverStatus.BUSY);
        driverRepository.save(driver);

        booking.setDriver(driver);
        booking.setStatus(Booking.BookingStatus.ACCEPTED);
        booking.setAcceptedTime(LocalDateTime.now());
        booking.setRequestTimeout(null);
        bookingRepository.save(booking);
        triedDriversMap.remove(booking.getId());

        BookingDto.BookingResponse response = mapToResponse(booking);
        notificationService.notifyUser(booking.getUser().getId(), response);
        return response;
    }

    @Transactional
    public BookingDto.BookingResponse updateBookingStatus(BookingDto.StatusUpdateRequest request) {
        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus(request.getStatus());
        if (request.getStatus() == Booking.BookingStatus.COMPLETED) {
            booking.setCompletedTime(LocalDateTime.now());
            if (booking.getDriver() != null) {
                booking.getDriver().setStatus(Driver.DriverStatus.AVAILABLE);
                driverRepository.save(booking.getDriver());
            }
        }
        bookingRepository.save(booking);

        BookingDto.BookingResponse response = mapToResponse(booking);
        notificationService.notifyUser(booking.getUser().getId(), response);
        return response;
    }

    public List<BookingDto.BookingResponse> getUserBookings(Long userId) {
        return bookingRepository.findByUserId(userId).stream().map(this::mapToResponse).toList();
    }

    public List<BookingDto.BookingResponse> getDriverBookings(Long driverId) {
        return bookingRepository.findByDriverId(driverId).stream().map(this::mapToResponse).toList();
    }

    public List<BookingDto.BookingResponse> getAllBookings() {
        return bookingRepository.findAllByOrderByCreatedTimeDesc().stream().map(this::mapToResponse).toList();
    }

    public BookingDto.BookingResponse getBookingById(Long id) {
        return mapToResponse(bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found")));
    }

    @Scheduled(fixedDelay = 10000)
    @Transactional
    public void checkTimedOutRequests() {
        List<Booking> searchingBookings = bookingRepository.findByStatus(Booking.BookingStatus.SEARCHING);
        LocalDateTime now = LocalDateTime.now();
        for (Booking booking : searchingBookings) {
            if (booking.getRequestTimeout() != null && now.isAfter(booking.getRequestTimeout())) {
                log.info("Booking {} timed out, finding next driver", booking.getId());
                notificationService.notifyBookingTimeout(booking.getUser().getId(), booking.getId());
                dispatchToNearestDriver(booking);
            }
        }
    }

    private BookingDto.BookingResponse mapToResponse(Booking booking) {
        BookingDto.BookingResponse.BookingResponseBuilder builder = BookingDto.BookingResponse.builder()
                .id(booking.getId())
                .userId(booking.getUser().getId())
                .userName(booking.getUser().getName())
                .pickupLat(booking.getPickupLat())
                .pickupLng(booking.getPickupLng())
                .pickupAddress(booking.getPickupAddress())
                .destinationAddress(booking.getDestinationAddress())
                .status(booking.getStatus())
                .createdTime(booking.getCreatedTime())
                .acceptedTime(booking.getAcceptedTime());

        if (booking.getDriver() != null) {
            Driver d = booking.getDriver();
            builder.driverId(d.getId())
                    .driverName(d.getUser().getName())
                    .driverLat(d.getCurrentLat())
                    .driverLng(d.getCurrentLng());
            if (d.getAmbulance() != null) {
                builder.vehicleNumber(d.getAmbulance().getVehicleNumber());
            }
        }
        return builder.build();
    }
}
