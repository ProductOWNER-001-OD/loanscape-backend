
package com.loanscape.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LoanResponse(
        Long id,
        Long dealId,
        String tranche,
        BigDecimal principal,
        BigDecimal interestRate,
        LocalDate maturityDate,
        String currency
) {}