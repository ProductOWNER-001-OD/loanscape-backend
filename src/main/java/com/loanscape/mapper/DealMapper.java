package com.loanscape.mapper;

import com.loanscape.domain.Counterparty;
import com.loanscape.domain.Deal;
import com.loanscape.dto.DealRequest;
import com.loanscape.dto.DealResponse;
import org.springframework.stereotype.Component;

@Component
public class DealMapper {

    public Deal toEntity(DealRequest request, Counterparty borrower) {
        Deal deal = new Deal();
        deal.setReference(request.reference());
        deal.setBorrower(borrower);
        deal.setCurrency(request.currency());
        deal.setAmount(request.amount());
        deal.setStatus(request.status());
        return deal;
    }

    public DealResponse toResponse(Deal deal) {
        return new DealResponse(
                deal.getId(),
                deal.getReference(),
                deal.getBorrower().getId(),
                deal.getBorrower().getName(),
                deal.getCurrency(),
                deal.getAmount(),
                deal.getStatus()
        );
    }
}