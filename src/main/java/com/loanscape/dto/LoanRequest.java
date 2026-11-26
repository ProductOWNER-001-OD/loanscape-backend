package com.loanscape.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDate;

public record LoanRequest(
        @NotNull Long dealId,
        @NotBlank String tranche,
        @NotNull @Positive BigDecimal principal,
        @NotNull BigDecimal interestRate,
        @NotNull LocalDate maturityDate,
        @NotBlank String currency
) {}