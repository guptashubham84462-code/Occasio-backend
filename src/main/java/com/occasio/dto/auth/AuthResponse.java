package com.occasio.dto.auth;

/** Returned after login or verify-otp. The session token is an HttpOnly cookie, not part of this body. */
public record AuthResponse(
        Long id,
        String name,
        String email,
        String role
) {
}
