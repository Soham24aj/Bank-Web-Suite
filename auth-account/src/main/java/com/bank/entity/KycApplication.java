package com.bank.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name="kyc_applications")
public class KycApplication {

    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    private IdType idType;

    private String idNumber;

    private String photoPath;
    private String signaturePath;
    private String idDocPath;

    private java.time.Instant submittedAt;
    
    private Boolean otpVerified;          // external verification result
    private LocalDateTime otpVerifiedAt;  // audit purpose


    public Boolean getOtpVerified() {
		return otpVerified;
	}
	public void setOtpVerified(Boolean otpVerified) {
		this.otpVerified = otpVerified;
	}
	public LocalDateTime getOtpVerifiedAt() {
		return otpVerifiedAt;
	}
	public void setOtpVerifiedAt(LocalDateTime otpVerifiedAt) {
		this.otpVerifiedAt = otpVerifiedAt;
	}
	@Enumerated(EnumType.STRING)
    private Status status;

    private String remarks;

    public enum IdType { AADHAAR, PAN, PASSPORT, DRIVING_LICENSE }
    public enum Status { SUBMITTED, UNDER_REVIEW, APPROVED, REJECTED,   OTP_PENDING,OTP_VERIFIED}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public IdType getIdType() {
		return idType;
	}
	public void setIdType(IdType idType) {
		this.idType = idType;
	}
	public String getIdNumber() {
		return idNumber;
	}
	public void setIdNumber(String idNumber) {
		this.idNumber = idNumber;
	}
	public String getPhotoPath() {
		return photoPath;
	}
	public void setPhotoPath(String photoPath) {
		this.photoPath = photoPath;
	}
	public String getSignaturePath() {
		return signaturePath;
	}
	public void setSignaturePath(String signaturePath) {
		this.signaturePath = signaturePath;
	}
	public String getIdDocPath() {
		return idDocPath;
	}
	public void setIdDocPath(String idDocPath) {
		this.idDocPath = idDocPath;
	}
	public java.time.Instant getSubmittedAt() {
		return submittedAt;
	}
	public void setSubmittedAt(java.time.Instant submittedAt) {
		this.submittedAt = submittedAt;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

    // getters/setters omitted for brevity
    
    
}
