package com.occasio.scheduler;

import com.occasio.service.BookingService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

/**
 * Releases inventory held by PENDING_PAYMENT bookings past their expiry.
 * Must be safe to run more than once. Needs BookingService.releaseExpiredReservations() (Module 5).
 */
@Component
@ConditionalOnProperty(name = "occasio.jobs.reservation-expiry-enabled", havingValue = "true")
public class ReservationExpiryJob {

    private final BookingService bookingService;

    public ReservationExpiryJob(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @Scheduled(fixedDelayString = "${occasio.jobs.reservation-expiry-ms:60000}")
    public void run() {
        bookingService.releaseExpiredReservations();
    }
}
