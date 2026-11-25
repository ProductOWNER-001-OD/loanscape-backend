
package com.loanscape.service;

import com.loanscape.domain.Counterparty;
import com.loanscape.domain.CounterpartyType;
import com.loanscape.repository.CounterpartyRepository;
import com.loanscape.service.exception.BusinessException;
import com.loanscape.service.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@Transactional
public class CounterpartyService {

    private final CounterpartyRepository repository;

    public CounterpartyService(CounterpartyRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Counterparty> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Counterparty findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Counterparty not found: " + id));
    }

    public Counterparty create(Counterparty counterparty) {
        validate(counterparty);

        if (counterparty.getLei() != null
                && !counterparty.getLei().isBlank()) {
            String lei = normalizeLei(counterparty.getLei());

            if (repository.findByLei(lei).isPresent()) {
                throw new BusinessException("LEI already exists: " + lei);
            }

            counterparty.setLei(lei);
        }

        counterparty.setName(counterparty.getName().trim());

        if (counterparty.getCountryCode() != null) {
            counterparty.setCountryCode(
                    counterparty.getCountryCode().trim().toUpperCase(Locale.ROOT));
        }

        return repository.save(counterparty);
    }

    private void validate(Counterparty counterparty) {
        if (counterparty.getName() == null
                || counterparty.getName().isBlank()) {
            throw new BusinessException("Counterparty name is required");
        }

        if (counterparty.getType() == null) {
            throw new BusinessException("Counterparty type is required");
        }
    }

    private String normalizeLei(String lei) {
        return lei.trim().toUpperCase(Locale.ROOT);
    }
}