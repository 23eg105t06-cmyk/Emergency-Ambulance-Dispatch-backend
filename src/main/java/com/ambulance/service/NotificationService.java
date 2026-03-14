package com.ambulance.service;

import com.ambulance.dto.BookingDto;
import com.ambulance.dto.LocationDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private static final Logger log = LoggerFactory.getLogger(NotificationService.class);

    private final SimpMessagingTemplate messagingTemplate;

    @Autowired
    public NotificationService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void notifyDriver(Long driverId, BookingDto.BookingResponse booking) {
        log.info("Notifying driver {} of new booking {}", driverId, booking.getId());
        messagingTemplate.convertAndSend("/topic/driver/" + driverId + "/booking", booking);
    }

    public void notifyUser(Long userId, BookingDto.BookingResponse booking) {
        log.info("Notifying user {} of booking update {}", userId, booking.getId());
        messagingTemplate.convertAndSend("/topic/user/" + userId + "/booking", booking);
    }

    public void broadcastDriverLocation(Long bookingId, LocationDto.LocationResponse location) {
        messagingTemplate.convertAndSend("/topic/booking/" + bookingId + "/location", location);
    }

    public void notifyBookingTimeout(Long userId, Long bookingId) {
        messagingTemplate.convertAndSend("/topic/user/" + userId + "/timeout",
                java.util.Map.of("bookingId", bookingId, "message", "Searching for another driver..."));
    }
}
