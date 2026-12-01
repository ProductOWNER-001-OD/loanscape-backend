package com.loanscape.service;

import com.loanscape.domain.FinancialEvent;
import com.loanscape.domain.Loan;
import com.loanscape.repository.FinancialEventRepository;
import com.loanscape.repository.LoanRepository;
import com.loanscape.service.exception.BusinessException;
import com.loanscape.service.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class FinancialEventService {

    private final FinancialEventRepository financialEventRepository;
    private final LoanRepository loanRepository;

    public FinancialEventService(
            FinancialEventRepository financialEventRepository,
            LoanRepository loanRepository) {
        this.financialEventRepository = financialEventRepository;
        this.loanRepository = loanRepository;
    }

    @Transactional(readOnly = true)
    public List<FinancialEvent> findAll() {
        return financialEventRepository.findAll();
    }

    @Transactional(readOnly = true)
    public FinancialEvent findById(Long id) {
        return financialEventRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Financial event not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<FinancialEvent> findByLoan(Long loanId) {
        if (!loanRepository.existsById(loanId)) {
            throw new ResourceNotFoundException(
                    "Loan not found: " + loanId);
        }

        return financialEventRepository.findByLoanId(loanId);
    }

    public FinancialEvent create(FinancialEvent event) {
        validate(event);

        Loan loan = loanRepository.findById(event.getLoan().getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Loan not found: " + event.getLoan().getId()));

        if (loan.getCurrency() == null
                || !loan.getCurrency().equalsIgnoreCase(event.getCurrency())) {
            throw new BusinessException(
                    "Financial event currency must match loan currency");
        }

        event.setLoan(loan);
        event.setCurrency(event.getCurrency().toUpperCase());

        return financialEventRepository.save(event);
    }

    public FinancialEvent update(Long id, FinancialEvent updated) {
        FinancialEvent existing = findById(id);

        validate(updated);

        Loan loan = loanRepository.findById(updated.getLoan().getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Loan not found: " + updated.getLoan().getId()));

        if (!loan.getCurrency().equalsIgnoreCase(updated.getCurrency())) {
            throw new BusinessException(
                    "Financial event currency must match loan currency");
        }

        existing.setLoan(loan);
        existing.setEventType(updated.getEventType().trim());
        existing.setAmount(updated.getAmount());
        existing.setEventDate(updated.getEventDate());
        existing.setCurrency(updated.getCurrency().toUpperCase());
        existing.setDescription(updated.getDescription());

        return financialEventRepository.save(existing);
    }

    public void delete(Long id) {
        FinancialEvent event = findById(id);
        financialEventRepository.delete(event);
    }

    private void validate(FinancialEvent event) {
        if (event.getLoan() == null || event.getLoan().getId() == null) {
            throw new BusinessException("Loan is required");
        }

        if (event.getEventType() == null
                || event.getEventType().isBlank()) {
            throw new BusinessException("Event type is required");
        }

        if (event.getAmount() == null
                || event.getAmount().compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException(
                    "Event amount must be greater than or equal to zero");
        }

        if (event.getEventDate() == null) {
            throw new BusinessException("Event date is required");
        }

        if (event.getCurrency() == null
                || !event.getCurrency().matches("[A-Za-z]{3}")) {
            throw new BusinessException("A valid three-letter currency is required");
        }
    }
}