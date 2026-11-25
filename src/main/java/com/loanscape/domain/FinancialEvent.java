package com.loanscape.domain;

import jakarta.persistence.*;
        import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "financial_event")
public class FinancialEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "loan_id", nullable = false)
    private Loan loan;

    @Column(nullable = false)
    private String eventType;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDate eventDate;

    @Column(nullable = false, length = 3)
    private String currency;

    private String description;

    public Long getId() { return id; }
    public Loan getLoan() { return loan; }
    public String getEventType() { return eventType; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getEventDate() { return eventDate; }
    public String getCurrency() { return currency; }
    public String getDescription() { return description; }

    public void setLoan(Loan loan) { this.loan = loan; }
    public void setEventType(String eventType) { this.eventType = eventType; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setEventDate(LocalDate eventDate) { this.eventDate = eventDate; }
    public void setCurrency(String currency) { this.currency = currency; }
    public void setDescription(String description) { this.description = description; }
}
