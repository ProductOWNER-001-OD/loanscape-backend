package com.loanscape.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "deal")
public class Deal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String reference;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "borrower_id", nullable = false)
    private Counterparty borrower;

    @Column(nullable = false, length = 3)
    private String currency;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DealStatus status = DealStatus.DRAFT;

    @OneToMany(mappedBy = "deal", cascade = CascadeType.ALL)
    private List<Loan> loans = new ArrayList<>();

    public Long getId() { return id; }
    public String getReference() { return reference; }
    public Counterparty getBorrower() { return borrower; }
    public String getCurrency() { return currency; }
    public BigDecimal getAmount() { return amount; }
    public DealStatus getStatus() { return status; }
    public List<Loan> getLoans() { return loans; }

    public void setReference(String reference) { this.reference = reference; }
    public void setBorrower(Counterparty borrower) { this.borrower = borrower; }
    public void setCurrency(String currency) { this.currency = currency; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setStatus(DealStatus status) { this.status = status; }

    public void setId(@NotNull Long id) {
        this.id = id;
    }

}