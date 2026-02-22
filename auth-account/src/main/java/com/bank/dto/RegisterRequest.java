package com.bank.dto;
//
//import jakarta.validation.constraints.*;
//
//public class RegisterRequest {
//	
//    @Email
//    @NotBlank
//    private String email;
//    @NotBlank private String password;
//    @NotBlank private String fullName;
//    @Pattern(regexp="^[0-9]{10}$") private String phone;
//    @NotBlank private String dob; // ISO date
//    @NotBlank private String addressLine1;
//    private String addressLine2;
//    @NotBlank private String city;
//    @NotBlank private String state;
//    @NotBlank private String postalCode;
//    @NotBlank private String country;
//    private boolean agreeToTerms;
//    private String recaptchaToken;
//    // getters/setters
//	public String getEmail() {
//		return email;
//	}
//	public void setEmail(String email) {
//		this.email = email;
//	}
//	public String getPassword() {
//		return password;
//	}
//	public void setPassword(String password) {
//		this.password = password;
//	}
//	public String getFullName() {
//		return fullName;
//	}
//	public void setFullName(String fullName) {
//		this.fullName = fullName;
//	}
//	public String getPhone() {
//		return phone;
//	}
//	public void setPhone(String phone) {
//		this.phone = phone;
//	}
//	public String getDob() {
//		return dob;
//	}
//	public void setDob(String dob) {
//		this.dob = dob;
//	}
//	public String getAddressLine1() {
//		return addressLine1;
//	}
//	public void setAddressLine1(String addressLine1) {
//		this.addressLine1 = addressLine1;
//	}
//	public String getAddressLine2() {
//		return addressLine2;
//	}
//	public void setAddressLine2(String addressLine2) {
//		this.addressLine2 = addressLine2;
//	}
//	public String getCity() {
//		return city;
//	}
//	public void setCity(String city) {
//		this.city = city;
//	}
//	public String getState() {
//		return state;
//	}
//	public void setState(String state) {
//		this.state = state;
//	}
//	public String getPostalCode() {
//		return postalCode;
//	}
//	public void setPostalCode(String postalCode) {
//		this.postalCode = postalCode;
//	}
//	public String getCountry() {
//		return country;
//	}
//	public void setCountry(String country) {
//		this.country = country;
//	}
//	public boolean isAgreeToTerms() {
//		return agreeToTerms;
//	}
//	public void setAgreeToTerms(boolean agreeToTerms) {
//		this.agreeToTerms = agreeToTerms;
//	}
//	public String getRecaptchaToken() {
//		return recaptchaToken;
//	}
//	public void setRecaptchaToken(String recaptchaToken) {
//		this.recaptchaToken = recaptchaToken;
//	}
//    
//    
//}


import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class RegisterRequest {

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String password;

    @NotBlank
    private String fullName;

    @Pattern(regexp = "^[0-9]{10}$")
    private String phone;

    @NotNull
    private LocalDate dob;   // ✅ FIXED (not String)

    @NotBlank
    private String addressLine1;

    private String addressLine2;

    @NotBlank
    private String city;

    @NotBlank
    private String state;

    @NotBlank
    private String postalCode;

    @NotBlank
    private String country;

    @AssertTrue(message = "You must agree to terms")
    private boolean agreeToTerms;

    private String recaptchaToken;

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public String getAddressLine1() {
		return addressLine1;
	}

	public void setAddressLine1(String addressLine1) {
		this.addressLine1 = addressLine1;
	}

	public String getAddressLine2() {
		return addressLine2;
	}

	public void setAddressLine2(String addressLine2) {
		this.addressLine2 = addressLine2;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public boolean isAgreeToTerms() {
		return agreeToTerms;
	}

	public void setAgreeToTerms(boolean agreeToTerms) {
		this.agreeToTerms = agreeToTerms;
	}

	public String getRecaptchaToken() {
		return recaptchaToken;
	}

	public void setRecaptchaToken(String recaptchaToken) {
		this.recaptchaToken = recaptchaToken;
	}

    // getters & setters
    
}
