package com.occasio.dto.credit;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Only the package code. The amount and credit count are set by the server. */
public record CreditPurchaseRequest(
        @NotBlank @Size(max = 30) String packageCode
) {
}
