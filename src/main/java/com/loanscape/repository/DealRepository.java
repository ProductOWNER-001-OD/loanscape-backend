package com.loanscape.repository;

import com.loanscape.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;


// DealRepository.java
public interface DealRepository extends JpaRepository<Deal, Long> {
    Optional<Deal> findByReference(String reference);
    List<Deal> findByBorrowerId(Long borrowerId);
}

