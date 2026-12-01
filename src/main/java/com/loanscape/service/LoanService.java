package com.loanscape.service;

import com.loanscape.domain.Deal;
import com.loanscape.domain.Loan;
import com.loanscape.repository.DealRepository;
import com.loanscape.repository.FinancialEventRepository;
import com.loanscape.repository.LoanParticipationRepository;
import com.loanscape.repository.LoanRepository;
import com.loanscape.service.exception.BusinessException;
import com.loanscape.service.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class LoanService {

    private final LoanRepository loanRepository;
    private final DealRepository dealRepository;
    private final LoanParticipationRepository participationRepository;
    private final FinancialEventRepository eventRepository;

    public LoanService(
            LoanRepository loanRepository,
            DealRepository dealRepository,
            LoanParticipationRepository participationRepository,
            FinancialEventRepository eventRepository) {
        this.loanRepository = loanRepository;
        this.dealRepository = dealRepository;
        this.participationRepository = participationRepository;
        this.eventRepository = eventRepository;
    }

    @Transactional(readOnly = true)
    public List<Loan> findByDeal(Long dealId) {
        if (!dealRepository.existsById(dealId)) {
            throw new ResourceNotFoundException("Deal not found: " + dealId);
        }
        return loanRepository.findByDealId(dealId);
    }

    @Transactional(readOnly = true)
    public Loan findById(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Loan not found: " + id));
    }

    public Loan create(Loan loan) {
        validate(loan);

        Deal deal = dealRepository.findById(loan.getDeal().getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Deal not found: " + loan.getDeal().getId()));

        if (!deal.getCurrency().equalsIgnoreCase(loan.getCurrency())) {
            throw new BusinessException(
                    "Loan currency must match deal currency");
        }

        loan.setDeal(deal);
        loan.setCurrency(loan.getCurrency().toUpperCase());

        return loanRepository.save(loan);
    }

    public void delete(Long id) {
        Loan loan = findById(id);

        if (participationRepository.existsByLoanId(id)) {
            throw new BusinessException(
                    "A loan with participations cannot be deleted");
        }

        if (eventRepository.existsByLoanId(id)) {
            throw new BusinessException(
                    "A loan with financial events cannot be deleted");
        }

        loanRepository.delete(loan);
    }

    private void validate(Loan loan) {
        if (loan.getDeal() == null || loan.getDeal().getId() == null) {
            throw new BusinessException("Deal is required");
        }

        if (loan.getTranche() == null || loan.getTranche().isBlank()) {
            throw new BusinessException("Tranche name is required");
        }

        if (loan.getPrincipal() == null
                || loan.getPrincipal().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Principal must be positive");
        }

        if (loan.getInterestRate() == null
                || loan.getInterestRate().compareTo(BigDecimal.ZERO) < 0
                || loan.getInterestRate().compareTo(new BigDecimal("100")) > 0) {
            throw new BusinessException(
                    "Interest rate must be between 0 and 100");
        }

        if (loan.getMaturityDate() == null) {
            throw new BusinessException("Maturity date is required");
        }

        if (loan.getCurrency() == null
                || !loan.getCurrency().matches("[A-Za-z]{3}")) {
            throw new BusinessException("A valid three-letter currency is required");
        }
    }
}