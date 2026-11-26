package com.loanscape.controller;

import com.loanscape.domain.Counterparty;
import com.loanscape.dto.CounterpartyRequest;
import com.loanscape.dto.CounterpartyResponse;
import com.loanscape.mapper.CounterpartyMapper;
import com.loanscape.service.CounterpartyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/counterparties")
public class CounterpartyController {

    private final CounterpartyService service;

    public CounterpartyController(CounterpartyService service) {
        this.service = service;
    }

    @GetMapping
    public List<CounterpartyResponse> findAll() {
        return service.findAll().stream()
                .map(CounterpartyMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public CounterpartyResponse findById(@PathVariable Long id) {
        return CounterpartyMapper.toResponse(service.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CounterpartyResponse create(
            @Valid @RequestBody CounterpartyRequest request) {
        Counterparty entity = CounterpartyMapper.toEntity(request);
        return CounterpartyMapper.toResponse(service.create(entity));
    }
}
