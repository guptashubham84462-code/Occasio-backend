package com.occasio.dto.auth;

/** Matches GET /auth/me: {id, name, email, role, organizerName?, verificationStatus?}. */
public record MeResponse(
        Long id,
        String name,
        String email,
        String role,
        String organizerName,
        String verificationStatus
) {
}
