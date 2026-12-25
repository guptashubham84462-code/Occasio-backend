package com.occasio.controller;

import com.occasio.dto.common.MessageResponse;
import com.occasio.dto.payment.PaymentOrderResponse;
import com.occasio.dto.payment.PaymentVerificationRequest;
import com.occasio.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * Razorpay order creation for Enjoy bookings and client-side verification.
 * Client verification is only a request; fulfilment happens after the server checks the signature
 * and the stored order amount. Webhooks remain the source of truth.
 * Required service methods: PaymentService.createOrderForBooking(Long userId, Long bookingId),
 * verifyClientPayment(Long userId, PaymentVerificationRequest).
 */
@RestController
@RequestMapping("/payments/razorpay")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/order")
    public ResponseEntity<PaymentOrderResponse> createOrder(Authentication authentication,
                                                            @RequestParam Long bookingId) {
        return ResponseEntity.ok(paymentService.createOrderForBooking(userId(authentication), bookingId));
    }

    @PostMapping("/verify")
    public ResponseEntity<MessageResponse> verify(Authentication authentication,
                                                  @Valid @RequestBody PaymentVerificationRequest request) {
        paymentService.verifyClientPayment(userId(authentication), request);
        return ResponseEntity.ok(new MessageResponse("Payment received. Confirmation is pending verification."));
    }

    private static Long userId(Authentication authentication) {
        return Long.valueOf(authentication.getName());
    }
}
