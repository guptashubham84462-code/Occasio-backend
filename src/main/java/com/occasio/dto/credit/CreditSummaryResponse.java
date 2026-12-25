package com.occasio.dto.credit;

import java.time.LocalDate;
import java.util.List;

/** Matches GET /organizer/credits: {balance, ledger: [{date, description, change}]}. */
public record CreditSummaryResponse(
        int balance,
        List<LedgerEntry> ledger
) {

    public record LedgerEntry(
            LocalDate date,
            String description,
            int change
    ) {
    }
}
