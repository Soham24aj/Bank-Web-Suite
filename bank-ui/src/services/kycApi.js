import { getToken } from "./auth";

const API_BASE = "http://localhost:8080";

/**
 * 1️⃣ SUBMIT KYC
 * POST /kyc/submit (multipart/form-data)
 * 
 * Request:
 * - idType: "AADHAAR" | "PAN" | "PASSPORT"
 * - idNumber: string
 * - photo: File
 * - signature: File
 * - idDoc: File
 * 
 * Response:
 * Aadhaar: { kycId, status: "OTP_PENDING", message: "OTP sent..." }
 * Others: { kycId, status: "SUBMITTED", message: "KYC submitted..." }
 */
export const submitKycApi = async (idType, idNumber, photo, signature, idDoc) => {
  const token = getToken();
  const formData = new FormData();
  formData.append("idType", idType);
  formData.append("idNumber", idNumber);
  formData.append("photo", photo);
  formData.append("signature", signature);
  formData.append("idDoc", idDoc);

  const response = await fetch(`${API_BASE}/kyc/submit`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
    },
    body: formData,
  });

  if (!response.ok) {
    const error = await response.text();
    throw new Error(error || "Failed to submit KYC");
  }

  return response.json();
};

/**
 * 2️⃣ VERIFY EXTERNAL KYC (called after OTP verification)
 * POST /kyc/verify-external
 * 
 * Request: { kycId }
 * Response: { kycId, status: "OTP_VERIFIED", message: "Identity verification completed" }
 */
export const verifyExternalKycApi = async (kycId) => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/kyc/verify-external`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify({ kycId }),
  });

  if (!response.ok) {
    throw new Error("Failed to verify KYC");
  }

  return response.json();
};

/**
 * 3️⃣ GET PENDING KYC REVIEWS (Manager)
 * GET /review/pending
 * 
 * Response: Array of { kycId, userEmail, idType, idNumber, status, submittedAt }
 */
export const getPendingKycReviewsApi = async () => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/review/pending`, {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    throw new Error("Failed to fetch pending KYC reviews");
  }

  return response.json();
};

/**
 * 4️⃣ APPROVE KYC (Manager)
 * POST /review/{id}/approve
 * 
 * Request: { remarks }
 * Response: { kycId, status: "APPROVED" }
 */
export const approveKycApi = async (kycId, remarks = "") => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/review/${kycId}/approve`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify({ remarks }),
  });

  if (!response.ok) {
    throw new Error("Failed to approve KYC");
  }

  return response.json();
};

/**
 * 5️⃣ REJECT KYC (Manager)
 * POST /review/{id}/reject
 * 
 * Request: { remarks }
 * Response: { kycId, status: "REJECTED" }
 */
export const rejectKycApi = async (kycId, remarks = "") => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/review/${kycId}/reject`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify({ remarks }),
  });

  if (!response.ok) {
    throw new Error("Failed to reject KYC");
  }

  return response.json();
};
