package com.loanscape.service;

import com.loanscape.domain.FinancialEvent;
import com.loanscape.domain.Loan;
import com.loanscape.repository.FinancialEventRepository;
import com.loanscape.repository.LoanRepository;
import com.loanscape.service.exception.BusinessException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FinancialEventServiceTest {

    @Mock
    private FinancialEventRepository eventRepository;

    @Mock
    private LoanRepository loanRepository;

    @InjectMocks
    private FinancialEventService service;

    @Test
    void shouldCreateFinancialEvent() {
        Loan loan = new Loan();
        loan.setCurrency("EUR");

        FinancialEvent event = new FinancialEvent();
        event.setEventType("INTEREST_PAYMENT");
        event.setAmount(new BigDecimal("1250.00"));
        event.setEventDate(LocalDate.of(2026, 10, 15));
        event.setCurrency("eur");

        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));
        when(eventRepository.save(any(FinancialEvent.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        FinancialEvent result = service.create(event, 1L);

        assertEquals("EUR", result.getCurrency());
        assertSame(loan, result.getLoan());
        verify(eventRepository).save(event);
    }

    @Test
    void shouldRejectCurrencyDifferentFromLoanCurrency() {
        Loan loan = new Loan();
        loan.setCurrency("EUR");

        FinancialEvent event = new FinancialEvent();
        event.setEventType("INTEREST_PAYMENT");
        event.setAmount(new BigDecimal("100"));
        event.setEventDate(LocalDate.now());
        event.setCurrency("USD");

        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

        assertThrows(
                BusinessException.class,
                () -> service.create(event, 1L)
        );

        verify(eventRepository, never()).save(any());
    }
}