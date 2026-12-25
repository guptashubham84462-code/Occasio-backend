package com.occasio.service;

import com.occasio.dto.admin.AdminBookingResponse;
import com.occasio.dto.booking.BookingRequest;
import com.occasio.dto.booking.BookingResponse;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Module 5: Enjoy bookings. Event must be APPROVED and inside its sales window.
 * Inventory is reserved atomically with an expiry. Price is calculated here. No ticket before verified payment.
 */
@Service
public class BookingService {

    /** Scheduled reservation release is unavailable until booking persistence is implemented. */
    public void releaseExpiredReservations() {
        throw new UnsupportedOperationException("Reservation expiry processing is not implemented");
    }

    public BookingResponse create(Long participantId, BookingRequest request) {
        throw new UnsupportedOperationException("Module 5: BookingService.create not implemented");
    }

    public List<BookingResponse> listForParticipant(Long participantId) {
        throw new UnsupportedOperationException("Module 5: BookingService.listForParticipant not implemented");
    }

    public BookingResponse getForParticipant(Long participantId, Long bookingId) {
        throw new UnsupportedOperationException("Module 5: BookingService.getForParticipant not implemented");
    }

    public BookingResponse cancel(Long participantId, Long bookingId) {
        throw new UnsupportedOperationException("Module 5: BookingService.cancel not implemented");
    }

    public List<AdminBookingResponse> listAllForAdmin() {
        throw new UnsupportedOperationException("Module 5: BookingService.listAllForAdmin not implemented");
    }
}
