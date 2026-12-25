package com.occasio.dto.payment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Checkout callback values. They are verified against the signature on the server before any fulfilment. */
public record PaymentVerificationRequest(
        @NotBlank @Size(max = 60) String razorpayOrderId,
        @NotBlank @Size(max = 60) String razorpayPaymentId,
        @NotBlank @Size(max = 200) String razorpaySignature
) {
}
