package com.loanscape.controller;

import com.loanscape.domain.Counterparty;
import com.loanscape.domain.Deal;
import com.loanscape.dto.DealRequest;
import com.loanscape.dto.DealResponse;
import com.loanscape.mapper.DealMapper;
import com.loanscape.service.CounterpartyService;
import com.loanscape.service.DealService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deals")
public class DealController {

    private final DealService dealService;
    private final CounterpartyService counterpartyService;
    private final DealMapper mapper;

    public DealController(
            DealService dealService,
            CounterpartyService counterpartyService,
            DealMapper mapper) {
        this.dealService = dealService;
        this.counterpartyService = counterpartyService;
        this.mapper = mapper;
    }

    @GetMapping
    public List<DealResponse> findAll() {
        return dealService.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public DealResponse findById(@PathVariable Long id) {
        return mapper.toResponse(dealService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DealResponse create(@Valid @RequestBody DealRequest request) {
        Counterparty borrower =
                counterpartyService.findById(request.borrowerId());

        Deal deal = mapper.toEntity(request, borrower);
        return mapper.toResponse(dealService.create(deal));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        dealService.delete(id);
    }
}