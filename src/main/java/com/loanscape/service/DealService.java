package com.loanscape.service;

import com.loanscape.domain.Counterparty;
import com.loanscape.domain.CounterpartyType;
import com.loanscape.domain.Deal;
import com.loanscape.domain.DealStatus;
import com.loanscape.repository.CounterpartyRepository;
import com.loanscape.repository.DealRepository;
import com.loanscape.repository.LoanRepository;
import com.loanscape.service.exception.BusinessException;
import com.loanscape.service.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.regex.Pattern;

@Service
@Transactional
public class DealService {

    private static final Pattern CURRENCY_PATTERN =
            Pattern.compile("[A-Z]{3}");

    private final DealRepository dealRepository;
    private final CounterpartyRepository counterpartyRepository;
    private final LoanRepository loanRepository;

    public DealService(
            DealRepository dealRepository,
            CounterpartyRepository counterpartyRepository,
            LoanRepository loanRepository) {
        this.dealRepository = dealRepository;
        this.counterpartyRepository = counterpartyRepository;
        this.loanRepository = loanRepository;
    }

    @Transactional(readOnly = true)
    public List<Deal> findAll() {
        return dealRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Deal findById(Long id) {
        return dealRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Deal not found: " + id));
    }

    public Deal create(Deal deal) {
        validate(deal);

        if (dealRepository.findByReference(deal.getReference()).isPresent()) {
            throw new BusinessException("Deal reference already exists");
        }

        Counterparty borrower = findBorrower(deal);

        if (borrower.getType() != CounterpartyType.BORROWER
                && borrower.getType() != CounterpartyType.BOTH) {
            throw new BusinessException(
                    "The selected counterparty cannot be a borrower");
        }

        deal.setBorrower(borrower);

        if (deal.getStatus() == null) {
            deal.setStatus(DealStatus.DRAFT);
        }

        deal.setReference(deal.getReference().trim());
        deal.setCurrency(deal.getCurrency().toUpperCase());

        return dealRepository.save(deal);
    }

    public void delete(Long id) {
        Deal deal = findById(id);

        if (loanRepository.existsByDealId(id)) {
            throw new BusinessException(
                    "A deal with loans cannot be deleted");
        }

        dealRepository.delete(deal);
    }

    private Counterparty findBorrower(Deal deal) {
        if (deal.getBorrower() == null
                || deal.getBorrower().getId() == null) {
            throw new BusinessException("Borrower is required");
        }

        return counterpartyRepository.findById(deal.getBorrower().getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Borrower not found"));
    }

    private void validate(Deal deal) {
        if (deal.getReference() == null || deal.getReference().isBlank()) {
            throw new BusinessException("Deal reference is required");
        }

        if (deal.getAmount() == null
                || deal.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Deal amount must be positive");
        }

        if (deal.getCurrency() == null
                || !CURRENCY_PATTERN.matcher(deal.getCurrency()).matches()) {
            throw new BusinessException("Currency must contain three uppercase letters");
        }
    }
}