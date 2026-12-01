package com.loanscape.service;

import com.loanscape.domain.*;
import com.loanscape.repository.*;
import com.loanscape.service.exception.BusinessException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DealServiceTest {

    @Mock
    private DealRepository dealRepository;

    @Mock
    private CounterpartyRepository counterpartyRepository;

    @Mock
    private LoanRepository loanRepository;

    private DealService service;

    @BeforeEach
    void setUp() {
        service = new DealService(
                dealRepository,
                counterpartyRepository,
                loanRepository
        );
    }

    @Test
    void shouldCreateDeal() {
        Counterparty borrower = new Counterparty();
        borrower.setId(1L);
        borrower.setName("Borrower");
        borrower.setType(CounterpartyType.BORROWER);

        Deal deal = new Deal();
        deal.setReference("DEAL-001");
        deal.setBorrower(borrower);
        deal.setCurrency("EUR");
        deal.setAmount(new BigDecimal("1000000"));

        when(dealRepository.findByReference("DEAL-001"))
                .thenReturn(Optional.empty());
        when(counterpartyRepository.findById(1L))
                .thenReturn(Optional.of(borrower));
        when(dealRepository.save(any(Deal.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Deal result = service.create(deal);

        assertEquals("DEAL-001", result.getReference());
        assertEquals(DealStatus.DRAFT, result.getStatus());
        verify(dealRepository).save(deal);
    }

    @Test
    void shouldRejectDealWithoutBorrower() {
        Deal deal = new Deal();
        deal.setReference("DEAL-002");
        deal.setCurrency("EUR");
        deal.setAmount(new BigDecimal("100000"));

        assertThrows(
                BusinessException.class,
                () -> service.create(deal)
        );

        verify(dealRepository, never()).save(any());
    }

    @Test
    void shouldRejectDuplicateReference() {
        Deal deal = new Deal();
        deal.setReference("DEAL-001");
        deal.setCurrency("EUR");
        deal.setAmount(new BigDecimal("100000"));

        when(dealRepository.findByReference("DEAL-001"))
                .thenReturn(Optional.of(new Deal()));

        assertThrows(
                BusinessException.class,
                () -> service.create(deal)
        );
    }

    @Test
    void shouldPreventDeletingDealWithLoans() {
        Deal deal = new Deal();
        deal.setId(10L);

        when(dealRepository.findById(10L))
                .thenReturn(Optional.of(deal));
        when(loanRepository.existsByDealId(10L))
                .thenReturn(true);

        assertThrows(
                BusinessException.class,
                () -> service.delete(10L)
        );

        verify(dealRepository, never()).delete(any(Deal.class));
    }
}
