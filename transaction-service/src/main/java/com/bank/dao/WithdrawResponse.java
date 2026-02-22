package com.bank.dao;

import java.math.BigDecimal;
import java.time.Instant;

public class WithdrawResponse {

    private Long txnId;
    private String txnRef;
    private Long accountId;
    private BigDecimal amount;
    private String status;

    // For withdraw: return both currentBalance and balanceAfter for clarity
    private BigDecimal currentBalance;
    private BigDecimal balanceAfter;

    private Instant createdAt;
    private String createdAtIst;

    public WithdrawResponse() {}

    public Long getTxnId() { return txnId; }
    public void setTxnId(Long txnId) { this.txnId = txnId; }

    public String getTxnRef() { return txnRef; }
    public void setTxnRef(String txnRef) { this.txnRef = txnRef; }

    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public BigDecimal getCurrentBalance() { return currentBalance; }
    public void setCurrentBalance(BigDecimal currentBalance) { this.currentBalance = currentBalance; }

    public BigDecimal getBalanceAfter() { return balanceAfter; }
    public void setBalanceAfter(BigDecimal balanceAfter) { this.balanceAfter = balanceAfter; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public String getCreatedAtIst() { return createdAtIst; }
    public void setCreatedAtIst(String createdAtIst) { this.createdAtIst = createdAtIst; }
}
