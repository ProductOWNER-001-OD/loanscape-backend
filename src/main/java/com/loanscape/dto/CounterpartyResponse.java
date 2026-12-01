
package com.loanscape.dto;

import com.loanscape.domain.CounterpartyType;

public record CounterpartyResponse(
        Long id,
        String name,
        String lei,
        CounterpartyType type,
        String countryCode
) {}