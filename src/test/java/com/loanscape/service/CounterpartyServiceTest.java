package com.loanscape.service;

import com.loanscape.domain.Counterparty;
import com.loanscape.domain.CounterpartyType;
import com.loanscape.repository.CounterpartyRepository;
import com.loanscape.service.exception.BusinessException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CounterpartyServiceTest {

    @Mock
    private CounterpartyRepository repository;

    @InjectMocks
    private CounterpartyService service;

    @Test
    void shouldCreateCounterparty() {
        Counterparty counterparty = new Counterparty();
        counterparty.setName("  Example Bank  ");
        counterparty.setType(CounterpartyType.LENDER);
        counterparty.setLei("12345678901234567890");

        when(repository.findByLei("12345678901234567890"))
                .thenReturn(Optional.empty());
        when(repository.save(any(Counterparty.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Counterparty result = service.create(counterparty);

        assertEquals("Example Bank", result.getName());
        assertEquals(CounterpartyType.LENDER, result.getType());
        verify(repository).save(counterparty);
    }

    @Test
    void shouldRejectDuplicateLei() {
        Counterparty counterparty = new Counterparty();
        counterparty.setName("Example Bank");
        counterparty.setType(CounterpartyType.LENDER);
        counterparty.setLei("12345678901234567890");

        when(repository.findByLei("12345678901234567890"))
                .thenReturn(Optional.of(new Counterparty()));

        assertThrows(
                BusinessException.class,
                () -> service.create(counterparty)
        );

        verify(repository, never()).save(any());
    }
}

