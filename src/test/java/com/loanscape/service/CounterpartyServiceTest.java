package com.loanscape.service;

import com.loanscape.domain.Counterparty;
import com.loanscape.domain.CounterpartyType;
import com.loanscape.repository.CounterpartyRepository;
import com.loanscape.service.exception.BusinessException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CounterpartyServiceTest {

    @Mock
    private CounterpartyRepository repository;

    private CounterpartyService service;

    @BeforeEach
    void setUp() {
        service = new CounterpartyService(repository);
    }

    @Test
    void shouldCreateCounterpartyAndNormalizeLei() {
        Counterparty counterparty = new Counterparty();
        counterparty.setName("  Example Bank  ");
        counterparty.setLei("abc12345678901234567");
        counterparty.setType(CounterpartyType.LENDER);

        when(repository.findByLei("ABC12345678901234567"))
                .thenReturn(Optional.empty());
        when(repository.save(any(Counterparty.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Counterparty result = service.create(counterparty);

        assertEquals("Example Bank", result.getName());
        assertEquals("ABC12345678901234567", result.getLei());
        verify(repository).save(counterparty);
    }

    @Test
    void shouldRejectCounterpartyWithoutName() {
        Counterparty counterparty = new Counterparty();
        counterparty.setType(CounterpartyType.LENDER);

        assertThrows(
                BusinessException.class,
                () -> service.create(counterparty)
        );

        verify(repository, never()).save(any());
    }
}