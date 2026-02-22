package com.bank.dao;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class DepositRequest {

    @NotBlank(message = "Transaction reference is required")
    private String txnRef; // unique idempotency key

    @NotNull(message = "Account ID is required")
    private Long accountId;

    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
    private BigDecimal amount;

    @NotBlank(message = "Transaction mode is required")
    private String txnMode;  // CASH / UPI / NEFT / INTERNAL

    private String description;

    // getters & setters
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
