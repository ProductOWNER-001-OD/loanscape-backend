package com.loanscape.repository;

import com.loanscape.domain.FinancialEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

// FinancialEventRepository.java
public interface FinancialEventRepository
        extends JpaRepository<FinancialEvent, Long> {
    List<FinancialEvent> findByLoanId(Long loanId);
    boolean existsByLoanId(Long loanId);
}