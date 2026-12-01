package com.loanscape.repository;

import com.loanscape.domain.LoanParticipation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


// LoanParticipationRepository.java
public interface LoanParticipationRepository
        extends JpaRepository<LoanParticipation, Long> {
    List<LoanParticipation> findByLoanId(Long loanId);
    List<LoanParticipation> findByLenderId(Long lenderId);
    boolean existsByLoanId(Long loanId);
    boolean existsByLoanIdAndLenderId(Long loanId, Long lenderId);
}
