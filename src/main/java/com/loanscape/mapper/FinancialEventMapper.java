package com.loanscape.mapper;

import com.loanscape.domain.FinancialEvent;
import com.loanscape.domain.Loan;
import com.loanscape.dto.FinancialEventRequest;
import com.loanscape.dto.FinancialEventResponse;
import org.springframework.stereotype.Component;

@Component
public class FinancialEventMapper {

    public FinancialEvent toEntity(
            FinancialEventRequest request,
            Loan loan) {

        FinancialEvent event = new FinancialEvent();
        event.setLoan(loan);
        event.setEventType(request.eventType());
        event.setAmount(request.amount());
        event.setEventDate(request.eventDate());
        event.setCurrency(request.currency());
        event.setDescription(request.description());
        return event;
    }

    public FinancialEventResponse toResponse(FinancialEvent event) {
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