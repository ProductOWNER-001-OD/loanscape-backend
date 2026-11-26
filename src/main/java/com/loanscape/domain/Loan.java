package com.loanscape.domain;

import jakarta.persistence.*;
        import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "loan")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "deal_id", nullable = false)
    private Deal deal;

    @Column(nullable = false)
    private String tranche;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal principal;

    @Column(precision = 9, scale = 6)
    private BigDecimal interestRate;

    private LocalDate maturityDate;

    @Column(nullable = false, length = 3)
    private String currency;

    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL)
    private List<LoanParticipation> participations = new ArrayList<>();

    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL)
    private List<FinancialEvent> financialEvents = new ArrayList<>();

    public Long getId() { return id; }
    public Deal getDeal() { return deal; }
    public String getTranche() { return tranche; }
    public BigDecimal getPrincipal() { return principal; }
    public BigDecimal getInterestRate() { return interestRate; }
    public LocalDate getMaturityDate() { return maturityDate; }
    public String getCurrency() { return currency; }
    public List<LoanParticipation> getParticipations() { return participations; }
    public List<FinancialEvent> getFinancialEvents() { return financialEvents; }

    public void setId(Long id) {
        this.id = id;
    }

    public void setParticipations(List<LoanParticipation> participations) {
        this.participations = participations;
    }

    public void setFinancialEvents(List<FinancialEvent> financialEvents) {
        this.financialEvents = financialEvents;
    }

    public void setDeal(Deal deal) { this.deal = deal; }
    public void setTranche(String tranche) { this.tranche = tranche; }
    public void setPrincipal(BigDecimal principal) { this.principal = principal; }
    public void setInterestRate(BigDecimal interestRate) { this.interestRate = interestRate; }
    public void setMaturityDate(LocalDate maturityDate) { this.maturityDate = maturityDate; }
    public void setCurrency(String currency) { this.currency = currency; }
}
