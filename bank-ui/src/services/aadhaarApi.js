import { getToken } from "./auth";

const API_BASE = "http://localhost:8080";

/**
 * 1️⃣ SEND AADHAAR OTP
 * POST /aadhaar/send-otp
 * 
 * Request: { aadhaarNo }
 * Response: "OTP sent"
 */
export const sendAadhaarOtpApi = async (aadhaarNo) => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/aadhaar/send-otp`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify({ aadhaarNo }),
  });

  if (!response.ok) {
    throw new Error("Failed to send OTP");
  }

  return response.json();
};

/**
 * 2️⃣ VERIFY AADHAAR OTP
 * POST /aadhaar/verify-otp
 * 
 * Request: { aadhaarNo, otp, kycId }
 * Response: { kycId, success: true/false }
 */
export const verifyAadhaarOtpApi = async (aadhaarNo, otp, kycId) => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/aadhaar/verify-otp`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify({ aadhaarNo, otp, kycId }),
  });

  if (!response.ok) {
    throw new Error("Failed to verify OTP");
  }

  return response.json();
};
