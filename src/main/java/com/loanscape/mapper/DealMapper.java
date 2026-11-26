package com.loanscape.mapper;

import com.loanscape.domain.Counterparty;
import com.loanscape.domain.Deal;
import com.loanscape.dto.DealRequest;
import com.loanscape.dto.DealResponse;

public final class DealMapper {

    private DealMapper() {}

    public static Deal toEntity(DealRequest request) {
        Deal deal = new Deal();
        deal.setReference(request.reference());
        deal.setCurrency(request.currency());
        deal.setAmount(request.amount());
        deal.setStatus(request.status());

        Counterparty borrower = new Counterparty();
        borrower.setId(request.borrowerId());
        deal.setBorrower(borrower);

        return deal;
    }

    public static DealResponse toResponse(Deal deal) {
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