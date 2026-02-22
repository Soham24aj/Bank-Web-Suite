package com.bank.dto;

public class VerifyOtpResponse {
	 private Long kycId;
	    private boolean verified;
	    
	    
		public VerifyOtpResponse(Long kycId, boolean verified) {
			super();
			this.kycId = kycId;
			this.verified = verified;
		}
		public Long getKycId() {
			return kycId;
		}
		public void setKycId(Long kycId) {
			this.kycId = kycId;
		}
		public boolean isVerified() {
			return verified;
		}
		public void setVerified(boolean verified) {
			this.verified = verified;
		}
	    
	    

}
