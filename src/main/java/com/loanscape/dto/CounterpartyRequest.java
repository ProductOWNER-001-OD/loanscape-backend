package com.loanscape.dto;

import com.loanscape.domain.CounterpartyType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CounterpartyRequest(
        @NotBlank
        @Size(max = 200)
        String name,

        @Size(max = 20)
        String lei,

        @NotNull
        CounterpartyType type,

        @Size(min = 2, max = 2)
        String countryCode
) {}