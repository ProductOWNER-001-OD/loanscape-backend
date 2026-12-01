package com.loanscape.controller;

import com.loanscape.domain.FinancialEvent;
import com.loanscape.domain.Loan;
import com.loanscape.dto.FinancialEventRequest;
import com.loanscape.dto.FinancialEventResponse;
import com.loanscape.mapper.FinancialEventMapper;
import com.loanscape.service.FinancialEventService;
import com.loanscape.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/financial-events")
public class FinancialEventController {

    private final FinancialEventService eventService;
    private final LoanService loanService;
    private final FinancialEventMapper mapper;

    public FinancialEventController(
            FinancialEventService eventService,
            LoanService loanService,
            FinancialEventMapper mapper) {
        this.eventService = eventService;
        this.loanService = loanService;
        this.mapper = mapper;
    }

    @GetMapping("/by-loan/{loanId}")
    public List<FinancialEventResponse> findByLoan(
            @PathVariable Long loanId) {
        return eventService.findByLoan(loanId).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FinancialEventResponse create(
            @Valid @RequestBody FinancialEventRequest request) {

        Loan loan = loanService.findById(request.loanId());
        FinancialEvent event = mapper.toEntity(request, loan);

        return mapper.toResponse(eventService.create(event));
    }
}