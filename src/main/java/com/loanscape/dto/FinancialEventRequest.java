package com.loanscape.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;
import java.time.LocalDate;

public record FinancialEventRequest(
        @NotNull
        Long loanId,

        @NotBlank
        String eventType,

        @NotNull
        @DecimalMin(value = "0.0")
        BigDecimal amount,

        @NotNull
        LocalDate eventDate,

        @NotBlank
        @Pattern(regexp = "[A-Z]{3}")
        String currency,

        String description
) {}