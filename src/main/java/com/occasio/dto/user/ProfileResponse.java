package com.occasio.dto.user;

/** Matches GET /participant/profile and GET /organizer/profile: {name, email, phone, upiId}. */
public record ProfileResponse(
        String name,
        String email,
        String phone,
        String upiId
) {
}
