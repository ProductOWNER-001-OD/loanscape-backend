package com.loanscape.controller;

import com.loanscape.domain.Counterparty;
import com.loanscape.domain.Loan;
import com.loanscape.domain.LoanParticipation;
import com.loanscape.dto.LoanParticipationRequest;
import com.loanscape.dto.LoanParticipationResponse;
import com.loanscape.mapper.LoanParticipationMapper;
import com.loanscape.service.CounterpartyService;
import com.loanscape.service.LoanParticipationService;
import com.loanscape.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loan-participations")
public class LoanParticipationController {

    private final LoanParticipationService participationService;
    private final LoanService loanService;
    private final CounterpartyService counterpartyService;
    private final LoanParticipationMapper mapper;

    public LoanParticipationController(
            LoanParticipationService participationService,
            LoanService loanService,
            CounterpartyService counterpartyService,
            LoanParticipationMapper mapper) {
        this.participationService = participationService;
        this.loanService = loanService;
        this.counterpartyService = counterpartyService;
        this.mapper = mapper;
    }

    @GetMapping("/by-loan/{loanId}")
    public List<LoanParticipationResponse> findByLoan(
            @PathVariable Long loanId) {
        return participationService.findByLoan(loanId).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanParticipationResponse create(
            @Valid @RequestBody LoanParticipationRequest request) {

        Loan loan = loanService.findById(request.loanId());
        Counterparty lender =
                counterpartyService.findById(request.lenderId());

        LoanParticipation participation =
                mapper.toEntity(request, loan, lender);

        return mapper.toResponse(
                participationService.create(participation));
    }
}