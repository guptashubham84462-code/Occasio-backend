package com.occasio.qr;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.Base64;

/**
 * Creates unpredictable QR credentials. The token holds no personal data and no sequential IDs.
 * Store only a hash of the token (see TokenHasher); never log the raw value.
 */
@Component
public class OpaqueTokenGenerator {

    private static final int TOKEN_BYTES = 32; // 256 bits of entropy

    private final SecureRandom secureRandom = new SecureRandom();

    public String generate() {
        byte[] bytes = new byte[TOKEN_BYTES];
        secureRandom.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
