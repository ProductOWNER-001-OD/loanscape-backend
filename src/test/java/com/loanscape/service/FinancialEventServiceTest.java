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
        loan.setId(1L);
        loan.setCurrency("EUR");

        FinancialEvent event = new FinancialEvent();
        event.setLoan(loan);
        event.setEventType("INTEREST_PAYMENT");
        event.setAmount(new BigDecimal("1500.00"));
        event.setCurrency("EUR");
        event.setEventDate(LocalDate.now());
        event.setDescription("Interest payment");

        when(loanRepository.findById(1L))
                .thenReturn(Optional.of(loan));

        when(eventRepository.save(any(FinancialEvent.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        FinancialEvent result = service.create(event);

        assertNotNull(result);
        assertEquals("EUR", result.getCurrency());
        assertEquals(new BigDecimal("1500.00"), result.getAmount());

        verify(eventRepository).save(event);
    }


    @Test
    void shouldRejectCurrencyDifferentFromLoanCurrency() {

        Loan loan = new Loan();
        loan.setId(1L);
        loan.setCurrency("EUR");

        FinancialEvent event = new FinancialEvent();
        event.setLoan(loan);
        event.setEventType("INTEREST_PAYMENT");
        event.setAmount(new BigDecimal("1500.00"));
        event.setCurrency("USD");
        event.setEventDate(LocalDate.now());

        when(loanRepository.findById(1L))
                .thenReturn(Optional.of(loan));

        assertThrows(
                BusinessException.class,
                () -> service.create(event)
        );

        verify(eventRepository, never()).save(any());
    }

}