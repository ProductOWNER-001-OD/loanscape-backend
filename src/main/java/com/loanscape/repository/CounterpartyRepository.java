package com.loanscape.repository;

import com.loanscape.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// CounterpartyRepository.java
public interface CounterpartyRepository
        extends JpaRepository<Counterparty, Long> {
    Optional<Counterparty> findByLei(String lei);
}