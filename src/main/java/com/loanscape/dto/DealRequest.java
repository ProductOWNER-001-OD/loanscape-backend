package com.loanscape.dto;

import com.loanscape.domain.DealStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;

public record DealRequest(
        @NotBlank String reference,
        @NotNull Long borrowerId,
        @NotBlank
        @Pattern(regexp = "^[A-Za-z]{3}$")
        String currency,
        @NotNull @Positive BigDecimal amount,
        DealStatus status
) {}