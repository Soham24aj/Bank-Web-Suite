package com.bank.dao;

import java.math.BigDecimal;

import jakarta.validation.constraints.*;

public class TransferRequest {

    // idempotency key (must be unique)
    @NotBlank
    private String txnRef;

    @NotNull
    private Long fromAccountId;

    @NotNull
    private Long toAccountId;   // INTERNAL transfer target account id

    @NotNull
    @DecimalMin(value = "0.01", message = "amount must be > 0")
    private BigDecimal amount;

    @NotBlank
    private String txnMode; // INTERNAL recommended for now

    private String remarks;
    private String description;

    public String getTxnRef() { return txnRef; }
    public void setTxnRef(String txnRef) { this.txnRef = txnRef; }

    public Long getFromAccountId() { return fromAccountId; }
    public void setFromAccountId(Long fromAccountId) { this.fromAccountId = fromAccountId; }

    public Long getToAccountId() { return toAccountId; }
    public void setToAccountId(Long toAccountId) { this.toAccountId = toAccountId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getTxnMode() { return txnMode; }
    public void setTxnMode(String txnMode) { this.txnMode = txnMode; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
