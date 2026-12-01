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

    private final CounterpartyRepository counterpartyRepository;

    public CounterpartyService(CounterpartyRepository counterpartyRepository) {
        this.counterpartyRepository = counterpartyRepository;
    }

    @Transactional(readOnly = true)
    public List<Counterparty> findAll() {
        return counterpartyRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Counterparty findById(Long id) {
        return counterpartyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Counterparty not found: " + id));
    }

    public Counterparty create(Counterparty counterparty) {
        validate(counterparty);

        normalize(counterparty);

        if (counterparty.getLei() != null
                && !counterparty.getLei().isBlank()
                && counterpartyRepository.findByLei(counterparty.getLei()).isPresent()) {
            throw new BusinessException(
                    "A counterparty with this LEI already exists");
        }

        return counterpartyRepository.save(counterparty);
    }

    public Counterparty update(Long id, Counterparty updated) {
        Counterparty existing = findById(id);

        validate(updated);
        normalize(updated);

        if (updated.getLei() != null && !updated.getLei().isBlank()) {
            counterpartyRepository.findByLei(updated.getLei())
                    .filter(found -> !found.getId().equals(id))
                    .ifPresent(found -> {
                        throw new BusinessException(
                                "A counterparty with this LEI already exists");
                    });
        }

        existing.setName(updated.getName());
        existing.setLei(updated.getLei());
        existing.setType(updated.getType());
        existing.setCountryCode(updated.getCountryCode());

        return counterpartyRepository.save(existing);
    }

    public void delete(Long id) {
        Counterparty counterparty = findById(id);
        counterpartyRepository.delete(counterparty);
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

    private void normalize(Counterparty counterparty) {
        counterparty.setName(counterparty.getName().trim());

        if (counterparty.getLei() != null) {
            String lei = counterparty.getLei().trim().toUpperCase(Locale.ROOT);
            counterparty.setLei(lei.isBlank() ? null : lei);
        }

        if (counterparty.getCountryCode() != null) {
            counterparty.setCountryCode(
                    counterparty.getCountryCode().trim().toUpperCase(Locale.ROOT));
        }
    }
}