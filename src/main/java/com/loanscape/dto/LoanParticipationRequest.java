package com.loanscape.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;

public record LoanParticipationRequest(
        @NotNull Long loanId,
        @NotNull Long lenderId,
        @NotNull @Positive BigDecimal commitmentAmount,
        @NotNull @PositiveOrZero BigDecimal allocatedAmount
) {}