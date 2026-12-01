package com.loanscape.controller;

import com.loanscape.domain.Deal;
import com.loanscape.domain.Loan;
import com.loanscape.dto.LoanRequest;
import com.loanscape.dto.LoanResponse;
import com.loanscape.mapper.LoanMapper;
import com.loanscape.service.DealService;
import com.loanscape.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;
    private final DealService dealService;
    private final LoanMapper mapper;

    public LoanController(
            LoanService loanService,
            DealService dealService,
            LoanMapper mapper) {
        this.loanService = loanService;
        this.dealService = dealService;
        this.mapper = mapper;
    }

    @GetMapping("/by-deal/{dealId}")
    public List<LoanResponse> findByDeal(@PathVariable Long dealId) {
        return loanService.findByDeal(dealId).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanResponse create(@Valid @RequestBody LoanRequest request) {
        Deal deal = dealService.findById(request.dealId());
        Loan loan = mapper.toEntity(request, deal);
        return mapper.toResponse(loanService.create(loan));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        loanService.delete(id);
    }
}