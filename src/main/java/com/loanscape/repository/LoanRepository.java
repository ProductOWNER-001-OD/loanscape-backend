package com.loanscape.repository;

import com.loanscape.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
// LoanRepository.java
public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByDealId(Long dealId);

    boolean existsByDealId(Long dealId);
}

