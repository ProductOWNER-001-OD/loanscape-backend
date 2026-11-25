package com.loanscape.domain;

import jakarta.persistence.*;
        import java.math.BigDecimal;

@Entity
@Table(
        name = "loan_participation",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"loan_id", "lender_id"}
        )
)
public class LoanParticipation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "loan_id", nullable = false)
    private Loan loan;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lender_id", nullable = false)
    private Counterparty lender;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal commitmentAmount;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal allocatedAmount;

    public Long getId() { return id; }
    public Loan getLoan() { return loan; }
    public Counterparty getLender() { return lender; }
    public BigDecimal getCommitmentAmount() { return commitmentAmount; }
    public BigDecimal getAllocatedAmount() { return allocatedAmount; }

    public void setLoan(Loan loan) { this.loan = loan; }
    public void setLender(Counterparty lender) { this.lender = lender; }
    public void setCommitmentAmount(BigDecimal value) { this.commitmentAmount = value; }
    public void setAllocatedAmount(BigDecimal value) { this.allocatedAmount = value; }
}
