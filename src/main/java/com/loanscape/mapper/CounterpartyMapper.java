package com.loanscape.mapper;

import com.loanscape.domain.Counterparty;
import com.loanscape.dto.CounterpartyRequest;
import com.loanscape.dto.CounterpartyResponse;

public final class CounterpartyMapper {

    private CounterpartyMapper() {}

    public static Counterparty toEntity(CounterpartyRequest request) {
        Counterparty entity = new Counterparty();
        entity.setName(request.name());
        entity.setLei(request.lei());
        entity.setType(request.type());
        entity.setCountryCode(request.countryCode());
        return entity;
    }

    public static CounterpartyResponse toResponse(Counterparty entity) {
        return new CounterpartyResponse(
                entity.getId(),
                entity.getName(),
                entity.getLei(),
                entity.getType(),
                entity.getCountryCode()
        );
    }
}