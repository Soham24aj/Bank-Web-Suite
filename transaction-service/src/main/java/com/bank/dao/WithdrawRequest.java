package com.bank.dao;

import java.math.BigDecimal;

import jakarta.validation.constraints.*;

public class WithdrawRequest {

	
	// 1) txnRef = idempotency key (prevents double debit if request is retried)
    @NotBlank
    private String txnRef;

    // 2) Which account to withdraw from
    @NotNull
    private Long accountId;

    // 3) Amount must be > 0
    @NotNull
    @DecimalMin(value = "0.01", message = "amount must be > 0")
    private BigDecimal amount;

    // 4) Mode (CASH/UPI/NEFT/INTERNAL) - you are using enum in entity, here keep string
    @NotBlank
    private String txnMode;

    // 5) Optional narration
    private String description;

    public String getTxnRef() { return txnRef; }
    public void setTxnRef(String txnRef) { this.txnRef = txnRef; }

    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getTxnMode() { return txnMode; }
    public void setTxnMode(String txnMode) { this.txnMode = txnMode; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
