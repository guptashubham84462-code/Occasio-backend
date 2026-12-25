package com.occasio.dto.booking;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/** Body for POST /participant/bookings. Quantity is 1 to 6. The price is never sent by the client. */
public record BookingRequest(
        @NotNull Long eventId,
        @NotNull @Min(1) @Max(6) Integer quantity
) {
}
