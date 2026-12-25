package com.occasio.payment;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.HexFormat;

/**
 * Verifies Razorpay HMAC-SHA256 signatures with constant-time comparison.
 * Checkout signature uses the key secret over "orderId|paymentId".
 * Webhook signature uses the webhook secret over the raw request body.
 * Never accept a signature that cannot be verified.
 */
@Component
public class RazorpaySignatureVerifier {

    private final String keySecret;
    private final String webhookSecret;

    public RazorpaySignatureVerifier(@Value("${occasio.razorpay.key-secret:}") String keySecret,
                                     @Value("${occasio.razorpay.webhook-secret:}") String webhookSecret) {
        this.keySecret = keySecret;
        this.webhookSecret = webhookSecret;
    }

    public boolean verifyCheckout(String orderId, String paymentId, String signature) {
        if (orderId == null || paymentId == null || signature == null) return false;
        return matches(keySecret, orderId + "|" + paymentId, signature);
    }

    public boolean verifyWebhook(String rawBody, String signature) {
        if (rawBody == null || signature == null) return false;
        return matches(webhookSecret, rawBody, signature);
    }

    private static boolean matches(String secret, String data, String signatureHex) {
        if (secret == null || secret.isBlank()) return false;
        String expected = hmacSha256Hex(secret, data);
        return MessageDigest.isEqual(
                expected.getBytes(StandardCharsets.UTF_8),
                signatureHex.trim().toLowerCase().getBytes(StandardCharsets.UTF_8));
    }

    private static String hmacSha256Hex(String secret, String data) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            return HexFormat.of().formatHex(mac.doFinal(data.getBytes(StandardCharsets.UTF_8)));
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("HMAC computation failed", e);
        }
    }
}
