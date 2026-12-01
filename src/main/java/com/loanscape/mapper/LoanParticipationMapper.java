package com.loanscape.mapper;

import com.loanscape.domain.Counterparty;
import com.loanscape.domain.Loan;
import com.loanscape.domain.LoanParticipation;
import com.loanscape.dto.LoanParticipationRequest;
import com.loanscape.dto.LoanParticipationResponse;
import org.springframework.stereotype.Component;

@Component
public class LoanParticipationMapper {

    public LoanParticipation toEntity(
            LoanParticipationRequest request,
            Loan loan,
            Counterparty lender) {

        LoanParticipation participation = new LoanParticipation();
        participation.setLoan(loan);
        participation.setLender(lender);
        participation.setCommitmentAmount(request.commitmentAmount());
        participation.setAllocatedAmount(request.allocatedAmount());
        return participation;
    }

    public LoanParticipationResponse toResponse(
            LoanParticipation participation) {

        return new LoanParticipationResponse(
                participation.getId(),
                participation.getLoan().getId(),
                participation.getLender().getId(),
                participation.getLender().getName(),
                participation.getCommitmentAmount(),
                participation.getAllocatedAmount()
        );
    }
}