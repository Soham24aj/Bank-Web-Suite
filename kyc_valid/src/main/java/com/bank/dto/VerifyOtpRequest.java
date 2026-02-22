package com.bank.dto;

public class VerifyOtpRequest {
	private Long kycId;
    private String aadhaarNo;
    private String otp;
	public Long getKycId() {
		return kycId;
	}
	public void setKycId(Long kycId) {
		this.kycId = kycId;
	}
	public String getAadhaarNo() {
		return aadhaarNo;
	}
	public void setAadhaarNo(String aadhaarNo) {
		this.aadhaarNo = aadhaarNo;
	}
	public String getOtp() {
		return otp;
	}
	public void setOtp(String otp) {
		this.otp = otp;
	}
    
    
    
}
