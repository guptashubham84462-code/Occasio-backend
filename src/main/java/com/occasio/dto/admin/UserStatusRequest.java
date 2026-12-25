package com.occasio.dto.admin;

import com.occasio.enums.AccountStatus;
import jakarta.validation.constraints.NotNull;

/** Body for POST /admin/users/{id}/status. */
public record UserStatusRequest(
        @NotNull AccountStatus status
) {
}
