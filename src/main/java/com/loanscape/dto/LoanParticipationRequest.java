package com.loanscape.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record LoanParticipationRequest(
        @NotNull
        Long loanId,

        @NotNull
        Long lenderId,

        @NotNull
        @DecimalMin(value = "0.01")
        BigDecimal commitmentAmount,

        @NotNull
        @DecimalMin(value = "0.0")
        BigDecimal allocatedAmount
) {}