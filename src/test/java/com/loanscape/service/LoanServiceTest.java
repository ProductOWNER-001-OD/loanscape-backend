package com.loanscape.service;

import com.loanscape.domain.Deal;
import com.loanscape.domain.Loan;
import com.loanscape.repository.DealRepository;
import com.loanscape.repository.FinancialEventRepository;
import com.loanscape.repository.LoanParticipationRepository;
import com.loanscape.repository.LoanRepository;
import com.loanscape.service.exception.BusinessException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoanServiceTest {

    @Mock
    private LoanRepository loanRepository;

    @Mock
    private DealRepository dealRepository;

    @Mock
    private LoanParticipationRepository participationRepository;

    @Mock
    private FinancialEventRepository eventRepository;

    private LoanService service;

    @BeforeEach
    void setUp() {
        service = new LoanService(
                loanRepository,
                dealRepository,
                participationRepository,
                eventRepository
        );
    }

    @Test
    void shouldCreateLoan() {

        // Given
        Deal deal = new Deal();
        deal.setId(1L);
        deal.setCurrency("EUR");

        Loan loan = new Loan();
        loan.setDeal(deal);
        loan.setTranche("Tranche A");
        loan.setPrincipal(new BigDecimal("500000"));
        loan.setInterestRate(new BigDecimal("5.5"));
        loan.setMaturityDate(LocalDate.of(2030, 12, 31));
        loan.setCurrency("EUR");

        when(dealRepository.findById(1L))
                .thenReturn(Optional.of(deal));

        when(loanRepository.save(any(Loan.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // When
        Loan result = service.create(loan);

        // Then
        assertNotNull(result);
        assertEquals("Tranche A", result.getTranche());
        assertEquals(new BigDecimal("500000"), result.getPrincipal());
        assertEquals("EUR", result.getCurrency());
        assertEquals(1L, result.getDeal().getId());

        verify(dealRepository).findById(1L);
        verify(loanRepository).save(loan);
    }

    @Test
    void shouldRejectNegativePrincipal() {

        // Given
        Deal deal = new Deal();
        deal.setId(1L);

        Loan loan = new Loan();
        loan.setDeal(deal);
        loan.setTranche("Tranche A");
        loan.setPrincipal(new BigDecimal("-100"));
        loan.setInterestRate(BigDecimal.ONE);
        loan.setMaturityDate(LocalDate.of(2030, 12, 31));
        loan.setCurrency("EUR");

        // When / Then
        assertThrows(
                BusinessException.class,
                () -> service.create(loan)
        );

        verify(loanRepository, never()).save(any());
        verifyNoInteractions(dealRepository);
    }
}