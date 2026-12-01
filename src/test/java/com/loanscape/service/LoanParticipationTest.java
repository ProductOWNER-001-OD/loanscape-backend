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
class LoanParticipationServiceTest {

    @Mock
    private LoanParticipationRepository participationRepository;

    @Mock
    private LoanRepository loanRepository;

    @Mock
    private CounterpartyRepository counterpartyRepository;

    private LoanParticipationService service;

    @BeforeEach
    void setUp() {
        service = new LoanParticipationService(
                participationRepository,
                loanRepository,
                counterpartyRepository
        );
    }

    @Test
    void shouldCreateParticipation() {
        Loan loan = new Loan();
        loan.setId(1L);

        Counterparty lender = new Counterparty();
        lender.setId(2L);
        lender.setType(CounterpartyType.LENDER);

        LoanParticipation participation = new LoanParticipation();
        participation.setLoan(loan);
        participation.setLender(lender);
        participation.setCommitmentAmount(new BigDecimal("100000"));
        participation.setAllocatedAmount(new BigDecimal("80000"));

        when(loanRepository.findById(1L))
                .thenReturn(Optional.of(loan));
        when(counterpartyRepository.findById(2L))
                .thenReturn(Optional.of(lender));
        when(participationRepository.save(any()))
                .thenAnswer(invocation -> invocation.getArgument(0));

        LoanParticipation result = service.create(participation);

        assertEquals(
                new BigDecimal("100000"),
                result.getCommitmentAmount()
        );
        assertEquals(
                new BigDecimal("80000"),
                result.getAllocatedAmount()
        );

        verify(participationRepository).save(participation);
    }


    @Test
    void shouldRejectAllocationGreaterThanCommitment() {

        Loan loan = new Loan();
        loan.setId(1L);

        Counterparty lender = new Counterparty();
        lender.setId(2L);
        lender.setType(CounterpartyType.LENDER);

        LoanParticipation participation = new LoanParticipation();
        participation.setLoan(loan);
        participation.setLender(lender);
        participation.setCommitmentAmount(new BigDecimal("100000"));
        participation.setAllocatedAmount(new BigDecimal("120000"));

        when(loanRepository.findById(1L))
                .thenReturn(Optional.of(loan));

        when(counterpartyRepository.findById(2L))
                .thenReturn(Optional.of(lender));

        assertThrows(
                BusinessException.class,
                () -> service.create(participation)
        );

        verify(participationRepository, never()).save(any());
    }

}