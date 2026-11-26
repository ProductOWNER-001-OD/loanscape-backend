package com.loanscape.dto;

import com.loanscape.domain.CounterpartyType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CounterpartyRequest(
        @NotBlank String name,
        String lei,
        @NotNull CounterpartyType type,
        @Pattern(regexp = "^[A-Za-z]{2}$",
                message = "Country code must contain 2 letters")
        String countryCode
) {}