
package com.loanscape.controller;

import com.loanscape.domain.Deal;
import com.loanscape.dto.DealRequest;
import com.loanscape.dto.DealResponse;
import com.loanscape.mapper.DealMapper;
import com.loanscape.service.DealService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deals")
public class DealController {

    private final DealService service;

    public DealController(DealService service) {
        this.service = service;
    }

    @GetMapping
    public List<DealResponse> findAll() {
        return service.findAll().stream()
                .map(DealMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public DealResponse findById(@PathVariable Long id) {
        return DealMapper.toResponse(service.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DealResponse create(@Valid @RequestBody DealRequest request) {
        Deal deal = DealMapper.toEntity(request);
        return DealMapper.toResponse(service.create(deal));
    }
}