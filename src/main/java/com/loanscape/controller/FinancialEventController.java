
package com.loanscape.controller;

import com.loanscape.domain.FinancialEvent;
import com.loanscape.dto.FinancialEventRequest;
import com.loanscape.dto.FinancialEventResponse;
import com.loanscape.mapper.FinancialEventMapper;
import com.loanscape.service.FinancialEventService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class FinancialEventController {

    private final FinancialEventService service;

    public FinancialEventController(FinancialEventService service) {
        this.service = service;
    }

    @GetMapping("/loans/{loanId}/financial-events")
    public List<FinancialEventResponse> findByLoan(
            @PathVariable Long loanId) {
        return service.findByLoan(loanId).stream()
                .map(FinancialEventMapper::toResponse)
                .toList();
    }

    @PostMapping("/financial-events")
    @ResponseStatus(HttpStatus.CREATED)
    public FinancialEventResponse create(
            @Valid @RequestBody FinancialEventRequest request) {
        FinancialEvent event = FinancialEventMapper.toEntity(request);
        return FinancialEventMapper.toResponse(
                service.create(event, request.loanId()));
    }
}