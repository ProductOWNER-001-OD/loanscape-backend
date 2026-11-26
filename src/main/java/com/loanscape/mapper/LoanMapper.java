package com.loanscape.mapper;

import com.loanscape.domain.Deal;
import com.loanscape.domain.Loan;
import com.loanscape.dto.LoanRequest;
import com.loanscape.dto.LoanResponse;

public final class LoanMapper {

    private LoanMapper() {}

    public static Loan toEntity(LoanRequest request) {
        Loan loan = new Loan();

        Deal deal = new Deal();
        deal.setId(request.dealId());

        loan.setDeal(deal);
        loan.setTranche(request.tranche());
        loan.setPrincipal(request.principal());
        loan.setInterestRate(request.interestRate());
        loan.setMaturityDate(request.maturityDate());
        loan.setCurrency(request.currency());

        return loan;
    }

    public static LoanResponse toResponse(Loan loan) {
        return new LoanResponse(
                loan.getId(),
                loan.getDeal().getId(),
                loan.getTranche(),
                loan.getPrincipal(),
                loan.getInterestRate(),
                loan.getMaturityDate(),
                loan.getCurrency()
        );
    }
}