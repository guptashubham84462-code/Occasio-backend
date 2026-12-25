package com.occasio.dto.event;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Shape of an event in every list. seatsLeft is always filled by the server.
 * For WORK events, seatsLeft means positions left and hours is set; for ENJOY, category is set.
 */
public record EventResponse(
        Long id,
        String type,
        String title,
        String category,
        LocalDate date,
        LocalTime time,
        String venue,
        String city,
        Long price,
        Integer capacity,
        Integer booked,
        Integer seatsLeft,
        Integer hours,
        String status,
        String note,
        String description,
        String imageUrl,
        String organizerName
) {
}
