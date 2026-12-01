package com.loanscape.dto;

import com.loanscape.domain.DealStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record DealRequest(
        @NotBlank
        @Size(max = 50)
        String reference,

        @NotNull
        Long borrowerId,

        @NotBlank
        @Pattern(regexp = "[A-Z]{3}")
        String currency,

        @NotNull
        @DecimalMin(value = "0.01")
        BigDecimal amount,

        DealStatus status
) {}