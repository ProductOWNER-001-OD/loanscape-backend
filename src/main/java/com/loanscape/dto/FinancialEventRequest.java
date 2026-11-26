package com.loanscape.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import java.time.LocalDate;

public record FinancialEventRequest(
        @NotNull Long loanId,
        @NotBlank String eventType,
        @NotNull @PositiveOrZero BigDecimal amount,
        @NotNull LocalDate eventDate,
        @NotBlank String currency,
        String description
) {}