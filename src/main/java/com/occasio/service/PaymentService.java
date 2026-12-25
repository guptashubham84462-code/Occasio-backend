package com.occasio.service;

import com.occasio.dto.payment.PaymentOrderResponse;
import com.occasio.dto.payment.PaymentVerificationRequest;
import org.springframework.stereotype.Service;

/**
 * Module 4-5: Razorpay orders. Amount comes from the server. Client verification never fulfils an order;
 * only the verified webhook does.
 */
@Service
public class PaymentService {

    public PaymentOrderResponse createOrderForBooking(Long userId, Long bookingId) {
        throw new UnsupportedOperationException("Module 5: PaymentService.createOrderForBooking not implemented");
    }

    public void verifyClientPayment(Long userId, PaymentVerificationRequest request) {
        throw new UnsupportedOperationException("Module 4: PaymentService.verifyClientPayment not implemented");
    }
}
