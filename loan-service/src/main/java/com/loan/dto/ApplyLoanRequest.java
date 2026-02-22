package com.loan.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.*;

public class ApplyLoanRequest {

	@NotBlank
    private String loanRef;           // idempotency key

    @NotBlank
    private String productCode;       // HOME/PERSONAL/EDUCATION/VEHICLE

    @NotNull
    private Long userId;              // later from JWT, for now from request

    private Long accountId;           // optional

    @NotNull
    @DecimalMin(value = "1.0", message = "principalAmount must be > 0")
    private BigDecimal principalAmount;

    @NotNull
    @Min(value = 1, message = "tenureMonths must be >= 1")
    private Integer tenureMonths;

    @NotNull
    @DecimalMin(value = "0.0", message = "interestRate must be >= 0")
    private BigDecimal interestRate;  // user selects 10-25 (validated in service)

    // Kotak-like form fields (optional at DTO level; service can accept nulls too)
    private BigDecimal applicantMonthlyIncome;
    private String applicantCity;
    private LocalDate applicantDob;
    private String applicantMobile;
    private String remarks;

    // ---- Getters/Setters ----
    public String getLoanRef() { return loanRef; }
    public void setLoanRef(String loanRef) { this.loanRef = loanRef; }

    public String getProductCode() { return productCode; }
    public void setProductCode(String productCode) { this.productCode = productCode; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }

    public BigDecimal getPrincipalAmount() { return principalAmount; }
    public void setPrincipalAmount(BigDecimal principalAmount) { this.principalAmount = principalAmount; }

    public Integer getTenureMonths() { return tenureMonths; }
    public void setTenureMonths(Integer tenureMonths) { this.tenureMonths = tenureMonths; }

    public BigDecimal getInterestRate() { return interestRate; }
    public void setInterestRate(BigDecimal interestRate) { this.interestRate = interestRate; }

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
}
