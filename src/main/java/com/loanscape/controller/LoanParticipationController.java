
package com.loanscape.controller;

import com.loanscape.dto.LoanParticipationRequest;
import com.loanscape.dto.LoanParticipationResponse;
import com.loanscape.mapper.LoanParticipationMapper;
import com.loanscape.service.LoanParticipationService;
import com.loanscape.domain.LoanParticipation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loan-participations")
public class LoanParticipationController {

    private final LoanParticipationService service;

    public LoanParticipationController(LoanParticipationService service) {
        this.service = service;
    }

    @GetMapping("/by-loan/{loanId}")
    public List<LoanParticipationResponse> findByLoan(
            @PathVariable Long loanId) {
        return service.findByLoan(loanId).stream()
                .map(LoanParticipationMapper::toResponse)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanParticipationResponse create(
            @Valid @RequestBody LoanParticipationRequest request) {
        LoanParticipation participation =
                LoanParticipationMapper.toEntity(request);

        return LoanParticipationMapper.toResponse(
                service.create(participation));
    }
}