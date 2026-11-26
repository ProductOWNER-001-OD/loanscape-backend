
package com.loanscape.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record FinancialEventResponse(
        Long id,
        Long loanId,
        String eventType,
        BigDecimal amount,
        LocalDate eventDate,
        String currency,
        String description
) {}