package com.loan.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EmiScheduleRowResponse {

	
	private Integer emiNo;
    private LocalDate dueDate;
    private BigDecimal emiAmount;
    private BigDecimal principalComponent;
    private BigDecimal interestComponent;
    private String status;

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
}
