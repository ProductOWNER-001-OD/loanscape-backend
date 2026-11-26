package com.loanscape.mapper;

import com.loanscape.domain.Counterparty;
import com.loanscape.domain.Loan;
import com.loanscape.domain.LoanParticipation;
import com.loanscape.dto.LoanParticipationRequest;
import com.loanscape.dto.LoanParticipationResponse;

public final class LoanParticipationMapper {

    private LoanParticipationMapper() {}

    public static LoanParticipation toEntity(LoanParticipationRequest request) {
        LoanParticipation participation = new LoanParticipation();

        Loan loan = new Loan();
        loan.setId(request.loanId());

        Counterparty lender = new Counterparty();
        lender.setId(request.lenderId());

        participation.setLoan(loan);
        participation.setLender(lender);
        participation.setCommitmentAmount(request.commitmentAmount());
        participation.setAllocatedAmount(request.allocatedAmount());

        return participation;
    }

    public static LoanParticipationResponse toResponse(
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
