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
public class LoanParticipationService {

    private final LoanParticipationRepository participationRepository;
    private final LoanRepository loanRepository;
    private final CounterpartyRepository counterpartyRepository;

    public LoanParticipationService(
            LoanParticipationRepository participationRepository,
            LoanRepository loanRepository,
            CounterpartyRepository counterpartyRepository) {
        this.participationRepository = participationRepository;
        this.loanRepository = loanRepository;
        this.counterpartyRepository = counterpartyRepository;
    }

    @Transactional(readOnly = true)
    public List<LoanParticipation> findByLoan(Long loanId) {
        if (!loanRepository.existsById(loanId)) {
            throw new ResourceNotFoundException("Loan introuvable");
        }
        return participationRepository.findByLoanId(loanId);
    }

    public LoanParticipation create(LoanParticipation participation) {


        if (participation.getLoan() == null ||
                participation.getLoan().getId() == null) {
            throw new BusinessException("Loan obligatoire");
        }

        Loan loan = loanRepository.findById(
                participation.getLoan().getId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Loan introuvable"));

        if (participation.getLender() == null ||
                participation.getLender().getId() == null) {
            throw new BusinessException("Prêteur obligatoire");
        }

        Counterparty lender = counterpartyRepository.findById(
                participation.getLender().getId()
        ).orElseThrow(() ->
                new ResourceNotFoundException("Prêteur introuvable"));

        if (lender.getType() != CounterpartyType.LENDER &&
                lender.getType() != CounterpartyType.BOTH) {
            throw new BusinessException(
                    "La contrepartie n'est pas un prêteur");
        }

        if (participationRepository.existsByLoanIdAndLenderId(
                loan.getId(), lender.getId())) {
            throw new BusinessException(
                    "This lender already participates in this loan");
        }

        BigDecimal commitment = participation.getCommitmentAmount();
        BigDecimal allocation = participation.getAllocatedAmount();

        if (commitment == null ||
                commitment.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Engagement invalide");
        }

        if (allocation == null ||
                allocation.compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException("Allocation invalide");
        }

        if (allocation.compareTo(commitment) > 0) {
            throw new BusinessException(
                    "L'allocation dépasse l'engagement");
        }

        participation.setLoan(loan);
        participation.setLender(lender);

        return participationRepository.save(participation);
    }
}