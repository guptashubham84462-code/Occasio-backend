package com.occasio.dto.admin;

/** Row for GET /admin/users: {id, name, role, status}. */
public record AdminUserResponse(
        Long id,
        String name,
        String role,
        String status
) {
}
