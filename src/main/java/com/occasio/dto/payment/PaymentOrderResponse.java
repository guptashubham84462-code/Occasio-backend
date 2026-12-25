package com.occasio.dto.payment;

/**
 * Returned when a Razorpay order is created. The frontend opens Razorpay Checkout with these values.
 * keyId is the public key id only. The key secret is never sent.
 */
public record PaymentOrderResponse(
        String orderId,
        String keyId,
        long amountPaise,
        String currency
) {
}
