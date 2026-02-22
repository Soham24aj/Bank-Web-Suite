package com.loan.entity;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(
    name = "loan_emi_schedule",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_loan_emi", columnNames = {"loan_id", "emi_no"})
    }
)
public class LoanEmiSchedule {

	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "schedule_id")
    private Long scheduleId;

    // FK column in table (simple and clear)
    @Column(name = "loan_id", nullable = false)
    private Long loanId;

    @Column(name = "emi_no", nullable = false)
    private Integer emiNo;

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @Column(name = "emi_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal emiAmount;

    @Column(name = "principal_component", nullable = false, precision = 15, scale = 2)
    private BigDecimal principalComponent;

    @Column(name = "interest_component", nullable = false, precision = 15, scale = 2)
    private BigDecimal interestComponent;

    // DUE / PAID / OVERDUE
    @Column(name = "status", nullable = false, length = 20)
    private String status = "DUE";

    @Column(name = "created_at", insertable = false, updatable = false)
    private Instant createdAt;

    // OPTIONAL: relationship for reads (industry feel)
    // We keep insert/update false because loanId is the actual FK column we use.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "loan_id", referencedColumnName = "loan_id", insertable = false, updatable = false)
    private LoanApplication loan;
    
    @Column(name="paid_at")
    private Instant paidAt;

    @Column(name="payment_ref", unique=true)
    private String paymentRef;

    public Instant getPaidAt() {
		return paidAt;
	}
	public void setPaidAt(Instant paidAt) {
		this.paidAt = paidAt;
	}
	public String getPaymentRef() {
		return paymentRef;
	}
	public void setPaymentRef(String paymentRef) {
		this.paymentRef = paymentRef;
	}
	public BigDecimal getPaidAmount() {
		return paidAmount;
	}
	public void setPaidAmount(BigDecimal paidAmount) {
		this.paidAmount = paidAmount;
	}

	@Column(name="paid_amount")
    private BigDecimal paidAmount;

    // ---------------- Getters & Setters ----------------

    public Long getScheduleId() { return scheduleId; }
    public void setScheduleId(Long scheduleId) { this.scheduleId = scheduleId; }

    public Long getLoanId() { return loanId; }
    public void setLoanId(Long loanId) { this.loanId = loanId; }

    public Integer getEmiNo() { return emiNo; }
    public void setEmiNo(Integer emiNo) { this.emiNo = emiNo; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public BigDecimal getEmiAmount() { return emiAmount; }
    public void setEmiAmount(BigDecimal emiAmount) { this.emiAmount = emiAmount; }

    public BigDecimal getPrincipalComponent() { return principalComponent; }
    public void setPrincipalComponent(BigDecimal principalComponent) { this.principalComponent = principalComponent; }

    public BigDecimal getInterestComponent() { return interestComponent; }
    public void setInterestComponent(BigDecimal interestComponent) { this.interestComponent = interestComponent; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Instant getCreatedAt() { return createdAt; }

    public LoanApplication getLoan() { return loan; }
}
