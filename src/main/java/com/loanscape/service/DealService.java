package com.loanscape.service;

import com.loanscape.domain.*;
        import com.loanscape.repository.*;
        import com.loanscape.service.exception.*;
        import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class DealService {

    private final DealRepository dealRepository;
    private final CounterpartyRepository counterpartyRepository;

    public DealService(
            DealRepository dealRepository,
            CounterpartyRepository counterpartyRepository) {
        this.dealRepository = dealRepository;
        this.counterpartyRepository = counterpartyRepository;
    }

    @Transactional(readOnly = true)
    public List<Deal> findAll() {
        return dealRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Deal findById(Long id) {
        return dealRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Deal introuvable : " + id));
    }

    public Deal create(Deal deal) {

        if (deal.getReference() == null ||
                deal.getReference().isBlank()) {
            throw new BusinessException("Référence obligatoire");
        }

        if (dealRepository.findByReference(deal.getReference()).isPresent()) {
            throw new BusinessException("Référence déjà utilisée");
        }

        if (deal.getAmount() == null ||
                deal.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Montant du deal invalide");
        }

        if (deal.getCurrency() == null ||
                !deal.getCurrency().matches("[A-Z]{3}")) {
            throw new BusinessException("Devise invalide");
        }

        Counterparty borrower = counterpartyRepository
                .findById(deal.getBorrower().getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Emprunteur introuvable"));

        if (borrower.getType() != CounterpartyType.BORROWER &&
                borrower.getType() != CounterpartyType.BOTH) {
            throw new BusinessException(
                    "La contrepartie sélectionnée n'est pas un emprunteur");
        }

        deal.setBorrower(borrower);

        if (deal.getStatus() == null) {
            deal.setStatus(DealStatus.DRAFT);
        }

        return dealRepository.save(deal);
    }

    public void delete(Long id) {
        Deal deal = findById(id);
        dealRepository.delete(deal);
    }
}
