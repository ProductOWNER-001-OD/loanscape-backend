
package com.loanscape.controller;

import com.loanscape.domain.Loan;
import com.loanscape.dto.LoanRequest;
import com.loanscape.dto.LoanResponse;
import com.loanscape.mapper.LoanMapper;
import com.loanscape.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }

    @GetMapping("/by-deal/{dealId}")
    public List<LoanResponse> findByDeal(@PathVariable Long dealId) {
        return service.findByDeal(dealId).stream()
                .map(LoanMapper::toResponse)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanResponse create(@Valid @RequestBody LoanRequest request) {
        Loan loan = LoanMapper.toEntity(request);
        return LoanMapper.toResponse(service.create(loan));
    }
}