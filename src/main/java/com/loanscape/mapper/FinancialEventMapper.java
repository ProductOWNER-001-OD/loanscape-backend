
package com.loanscape.mapper;

import com.loanscape.domain.FinancialEvent;
import com.loanscape.domain.Loan;
import com.loanscape.dto.FinancialEventRequest;
import com.loanscape.dto.FinancialEventResponse;

public final class FinancialEventMapper {

    private FinancialEventMapper() {}

    public static FinancialEvent toEntity(FinancialEventRequest request) {
        FinancialEvent event = new FinancialEvent();

        Loan loan = new Loan();
        loan.setId(request.loanId());

        event.setLoan(loan);
        event.setEventType(request.eventType());
        event.setAmount(request.amount());
        event.setEventDate(request.eventDate());
        event.setCurrency(request.currency());
        event.setDescription(request.description());

        return event;
    }

    public static FinancialEventResponse toResponse(FinancialEvent event) {
        return new FinancialEventResponse(
                event.getId(),
                event.getLoan().getId(),
                event.getEventType(),
                event.getAmount(),
                event.getEventDate(),
                event.getCurrency(),
                event.getDescription()
        );
    }
}