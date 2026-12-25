package com.occasio.dto.scan;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Body for POST /organizer/scan. One endpoint covers tickets and Work Passes. manualReason is required when the code is typed by hand. */
public record ScanRequest(
        @NotBlank @Size(max = 128) String code,
        @Size(max = 300) String manualReason
) {
}
