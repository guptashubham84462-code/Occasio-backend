package com.occasio.controller;

import com.occasio.dto.booking.BookingRequest;
import com.occasio.dto.booking.BookingResponse;
import com.occasio.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Participant Enjoy bookings. Amount is calculated by the backend; the request holds only eventId, category and quantity.
 * Required service methods: BookingService.create(Long participantId, BookingRequest),
 * listForParticipant(Long), getForParticipant(Long, Long), cancel(Long, Long).
 */
@RestController
@RequestMapping("/participant/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<BookingResponse> create(Authentication authentication,
                                                  @Valid @RequestBody BookingRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingService.create(userId(authentication), request));
    }

    @GetMapping
    public ResponseEntity<List<BookingResponse>> list(Authentication authentication) {
        return ResponseEntity.ok(bookingService.listForParticipant(userId(authentication)));
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingResponse> get(Authentication authentication, @PathVariable Long bookingId) {
        return ResponseEntity.ok(bookingService.getForParticipant(userId(authentication), bookingId));
    }

    @PostMapping("/{bookingId}/cancel")
    public ResponseEntity<BookingResponse> cancel(Authentication authentication, @PathVariable Long bookingId) {
        return ResponseEntity.ok(bookingService.cancel(userId(authentication), bookingId));
    }

    private static Long userId(Authentication authentication) {
        return Long.valueOf(authentication.getName());
    }
}
