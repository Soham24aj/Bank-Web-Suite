package com.loan.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.*;

public class EmiPaymentRequest {

	@NotBlank
    private String paymentRef;   // idempotency key

    @NotNull
    private Long userId;

    @NotNull
    private Long accountId;      // debit account (later used for txn service)

    @NotNull
    @DecimalMin(value="1.0")
    private BigDecimal amount;   // should equal emiAmount (validate)

    // optional: pay a specific EMI number; if null -> pay next DUE
    private Integer emiNo;

    public String getPaymentRef() { return paymentRef; }
    public void setPaymentRef(String paymentRef) { this.paymentRef = paymentRef; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public Integer getEmiNo() { return emiNo; }
    public void setEmiNo(Integer emiNo) { this.emiNo = emiNo; }
}
