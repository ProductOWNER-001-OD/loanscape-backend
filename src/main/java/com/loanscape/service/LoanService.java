
package com.loanscape.service;

import com.loanscape.domain.*;
import com.loanscape.repository.*;
import com.loanscape.service.exception.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class LoanService {

    private final LoanRepository loanRepository;
    private final DealRepository dealRepository;

    public LoanService(LoanRepository loanRepository,
                       DealRepository dealRepository) {
        this.loanRepository = loanRepository;
        this.dealRepository = dealRepository;
    }

    @Transactional(readOnly = true)
    public List<Loan> findByDeal(Long dealId) {
        if (!dealRepository.existsById(dealId)) {
            throw new ResourceNotFoundException("Deal introuvable");
        }
        return loanRepository.findByDealId(dealId);
    }

    public Loan create(Loan loan) {

        if (loan.getDeal() == null || loan.getDeal().getId() == null) {
            throw new BusinessException("Deal obligatoire");
        }

        Deal deal = dealRepository.findById(loan.getDeal().getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Deal introuvable"));

        if (loan.getPrincipal() == null ||
                loan.getPrincipal().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Principal invalide");
        }

        if (loan.getCurrency() == null ||
                !loan.getCurrency().equals(deal.getCurrency())) {
            throw new BusinessException(
                    "La devise de la tranche doit correspondre au deal");
        }

        if (loan.getTranche() == null || loan.getTranche().isBlank()) {
            throw new BusinessException("Nom de tranche obligatoire");
        }

        loan.setDeal(deal);

        return loanRepository.save(loan);
    }

    public void delete(Long id) {
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Loan introuvable"));
        loanRepository.delete(loan);
    }
}