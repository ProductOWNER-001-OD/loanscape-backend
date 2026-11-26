package com.loanscape.service;

import com.loanscape.domain.FinancialEvent;
import com.loanscape.domain.Loan;
import com.loanscape.repository.FinancialEventRepository;
import com.loanscape.repository.LoanRepository;
import com.loanscape.service.exception.BusinessException;
import com.loanscape.service.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@Transactional
public class FinancialEventService {

    private final FinancialEventRepository eventRepository;
    private final LoanRepository loanRepository;

    public FinancialEventService(
            FinancialEventRepository eventRepository,
            LoanRepository loanRepository) {
        this.eventRepository = eventRepository;
        this.loanRepository = loanRepository;
    }

    @Transactional(readOnly = true)
    public List<FinancialEvent> findByLoan(Long loanId) {
        if (!loanRepository.existsById(loanId)) {
            throw new ResourceNotFoundException("Loan not found: " + loanId);
        }
        return eventRepository.findByLoanId(loanId);
    }

    public FinancialEvent create(FinancialEvent event, Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Loan not found: " + loanId));

        if (event.getEventType() == null || event.getEventType().isBlank()) {
            throw new BusinessException("Event type is required");
        }

        if (event.getAmount() == null || event.getAmount().signum() < 0) {
            throw new BusinessException("Event amount must be zero or positive");
        }

        if (event.getEventDate() == null) {
            throw new BusinessException("Event date is required");
        }

        if (event.getCurrency() == null
                || !event.getCurrency().matches("[A-Za-z]{3}")) {
            throw new BusinessException("A valid 3-letter currency is required");
        }

        String currency = event.getCurrency().toUpperCase(Locale.ROOT);
        if (!currency.equalsIgnoreCase(loan.getCurrency())) {
            throw new BusinessException(
                    "Financial event currency must match loan currency");
        }

        event.setCurrency(currency);
        event.setLoan(loan);
        event.setEventType(event.getEventType().trim());

        return eventRepository.save(event);
    }
}