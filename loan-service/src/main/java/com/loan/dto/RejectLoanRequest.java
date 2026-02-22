package com.loan.dto;

import jakarta.validation.constraints.*;

public class RejectLoanRequest {

	
	 @NotNull
	    private Long managerId;

	    @NotBlank
	    private String reason;

	    public Long getManagerId() { return managerId; }
	    public void setManagerId(Long managerId) { this.managerId = managerId; }

	    public String getReason() { return reason; }
	    public void setReason(String reason) { this.reason = reason; }
}
