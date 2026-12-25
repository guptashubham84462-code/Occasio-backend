package com.occasio.dto.event;

import com.occasio.enums.EventType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Body for POST and PUT /organizer/events. price is in whole rupees; the service converts it to paise.
 * For WORK events, price is pay per person and must be positive, and capacity means positions.
 */
public record EventRequest(
        @NotNull EventType type,
        @NotBlank @Size(max = 200) String title,
        @Size(max = 60) String category,
        @NotNull LocalDate date,
        @NotNull LocalTime time,
        @Positive Integer hours,
        @NotBlank @Size(max = 200) String venue,
        @NotBlank @Size(max = 100) String city,
        @NotNull @Positive Integer capacity,
        @NotNull @PositiveOrZero Long price,
        @Size(max = 2000) String description
) {
}
