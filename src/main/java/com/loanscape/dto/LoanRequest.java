package com.loanscape.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LoanRequest(
        @NotNull
        Long dealId,

        @NotBlank
        String tranche,

        @NotNull
        @DecimalMin(value = "0.01")
        BigDecimal principal,

        @NotNull
        @DecimalMin(value = "0.0")
        BigDecimal interestRate,

        @NotNull
        LocalDate maturityDate,

        @NotBlank
        @Pattern(regexp = "[A-Z]{3}")
        String currency
) {}