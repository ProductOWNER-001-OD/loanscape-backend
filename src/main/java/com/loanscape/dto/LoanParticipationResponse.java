package com.loanscape.dto;

import java.math.BigDecimal;

public record LoanParticipationResponse(
        Long id,
        Long loanId,
        Long lenderId,
        String lenderName,
        BigDecimal commitmentAmount,
        BigDecimal allocatedAmount
) {}