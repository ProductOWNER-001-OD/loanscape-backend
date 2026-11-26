
package com.loanscape.dto;

import com.loanscape.domain.DealStatus;
import java.math.BigDecimal;

public record DealResponse(
        Long id,
        String reference,
        Long borrowerId,
        String borrowerName,
        String currency,
        BigDecimal amount,
        DealStatus status
) {}