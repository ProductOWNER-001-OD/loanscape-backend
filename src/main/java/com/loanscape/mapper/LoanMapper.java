package com.loanscape.mapper;

import com.loanscape.domain.Deal;
import com.loanscape.domain.Loan;
import com.loanscape.dto.LoanRequest;
import com.loanscape.dto.LoanResponse;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {

    public Loan toEntity(LoanRequest request, Deal deal) {
        Loan loan = new Loan();
        loan.setDeal(deal);
        loan.setTranche(request.tranche());
        loan.setPrincipal(request.principal());
        loan.setInterestRate(request.interestRate());
        loan.setMaturityDate(request.maturityDate());
        loan.setCurrency(request.currency());
        return loan;
    }

    public LoanResponse toResponse(Loan loan) {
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