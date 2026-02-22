package com.loan.entity;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;
//http://localhost:8084 /loan/apply
@Entity
@Table(name = "loan_applications")
public class LoanApplication {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "loan_id")
    private Long loanId;

    // Idempotency like txnRef
    @Column(name = "loan_ref", nullable = false, unique = true, length = 50)
    private String loanRef;

    // HOME / PERSONAL / EDUCATION / VEHICLE
    @Column(name = "product_code", nullable = false, length = 20)
    private String productCode;

    @Column(name = "principal_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal principalAmount;

    @Column(name = "tenure_months", nullable = false)
    private Integer tenureMonths;

    @Column(name = "interest_rate", nullable = false, precision = 5, scale = 2)
    private BigDecimal interestRate;

    @Column(name = "emi_amount", precision = 15, scale = 2)
    private BigDecimal emiAmount; // filled when approved

    // PENDING/APPROVED/REJECTED/CANCELLED
    @Column(name = "status", nullable = false, length = 20)
    private String status = "PENDING";

    // Applicant details (based on Kotak-like form)
    @Column(name = "applicant_monthly_income", precision = 15, scale = 2)
    private BigDecimal applicantMonthlyIncome;

    @Column(name = "applicant_city", length = 50)
    private String applicantCity;

    @Column(name = "applicant_dob")
    private LocalDate applicantDob;

    @Column(name = "applicant_mobile", length = 15)
    private String applicantMobile;

    @Column(name = "remarks", length = 255)
    private String remarks;

    
//    @Column(name = "applied_at", insertable = false, updatable = false)
//    private Instant appliedAt;
    
    @CreationTimestamp
    @Column(name = "applied_at", updatable = false, nullable = false)
    private Instant appliedAt;

    // Manager approval audit
    @Column(name = "reviewed_by")
    private Long reviewedBy; // manager user_id

    @Column(name = "reviewed_at")
    private Instant reviewedAt;

    @Column(name = "rejection_reason", length = 255)
    private String rejectionReason;

    // ---------------- Getters & Setters ----------------

    public Long getLoanId() { return loanId; }
    public void setLoanId(Long loanId) { this.loanId = loanId; }

    public String getLoanRef() { return loanRef; }
    public void setLoanRef(String loanRef) { this.loanRef = loanRef; }

    public String getProductCode() { return productCode; }
    public void setProductCode(String productCode) { this.productCode = productCode; }



    public BigDecimal getPrincipalAmount() { return principalAmount; }
    public void setPrincipalAmount(BigDecimal principalAmount) { this.principalAmount = principalAmount; }

    public Integer getTenureMonths() { return tenureMonths; }
    public void setTenureMonths(Integer tenureMonths) { this.tenureMonths = tenureMonths; }

    public BigDecimal getInterestRate() { return interestRate; }
    public void setInterestRate(BigDecimal interestRate) { this.interestRate = interestRate; }

    public BigDecimal getEmiAmount() { return emiAmount; }
    public void setEmiAmount(BigDecimal emiAmount) { this.emiAmount = emiAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public BigDecimal getApplicantMonthlyIncome() { return applicantMonthlyIncome; }
    public void setApplicantMonthlyIncome(BigDecimal applicantMonthlyIncome) { this.applicantMonthlyIncome = applicantMonthlyIncome; }

    public String getApplicantCity() { return applicantCity; }
    public void setApplicantCity(String applicantCity) { this.applicantCity = applicantCity; }

    public LocalDate getApplicantDob() { return applicantDob; }
    public void setApplicantDob(LocalDate applicantDob) { this.applicantDob = applicantDob; }

    public String getApplicantMobile() { return applicantMobile; }
    public void setApplicantMobile(String applicantMobile) { this.applicantMobile = applicantMobile; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public Instant getAppliedAt() { return appliedAt; }

    public Long getReviewedBy() { return reviewedBy; }
    public void setReviewedBy(Long reviewedBy) { this.reviewedBy = reviewedBy; }

    public Instant getReviewedAt() { return reviewedAt; }
    public void setReviewedAt(Instant reviewedAt) { this.reviewedAt = reviewedAt; }

    public String getRejectionReason() { return rejectionReason; }
    public void setRejectionReason(String rejectionReason) { this.rejectionReason = rejectionReason; }
	
}
