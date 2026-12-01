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
    private final CounterpartyMapper mapper;

    public CounterpartyController(
            CounterpartyService service,
            CounterpartyMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<CounterpartyResponse> findAll() {
        return service.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public CounterpartyResponse findById(@PathVariable Long id) {
        return mapper.toResponse(service.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CounterpartyResponse create(
            @Valid @RequestBody CounterpartyRequest request) {

        Counterparty entity = mapper.toEntity(request);
        return mapper.toResponse(service.create(entity));
    }

    @PutMapping("/{id}")
    public CounterpartyResponse update(
            @PathVariable Long id,
            @Valid @RequestBody CounterpartyRequest request) {

        Counterparty entity = mapper.toEntity(request);
        return mapper.toResponse(service.update(id, entity));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}