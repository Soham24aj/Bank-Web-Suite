import { getToken } from "./auth";

const API_GATEWAY = "http://localhost:8080";

export async function postRequest(endpoint, data, isMultipart = false) {
  const token = getToken();
  const headers = {
    ...(token && { Authorization: `Bearer ${token}` }),
  };

  if (!isMultipart) {
    headers["Content-Type"] = "application/json";
  }

  const response = await fetch(`${API_GATEWAY}${endpoint}`, {
    method: "POST",
    headers,
    body: isMultipart ? data : JSON.stringify(data),
  });

  return response.json();
}

export async function getRequest(endpoint) {
  const token = getToken();

  const response = await fetch(`${API_GATEWAY}${endpoint}`, {
    headers: {
      ...(token && { Authorization: `Bearer ${token}` }),
    },
  });

  return response.json();
}

// ================= KYC (auth-account) =================
/**
 * Submit KYC with documents
 * POST /auth-account/kyc/submit (multipart/form-data)
 */
export function submitKyc(formData) {
  return postRequest("/auth-account/kyc/submit", formData, true);
}

/**
 * Verify KYC after external verification
 * POST /auth-account/kyc/verify-external
 */
export function verifyExternalKyc(kycId) {
  return postRequest("/auth-account/kyc/verify-external", { kycId });
}

// ================= AADHAAR OTP (auth-account) =================
/**
 * Send OTP to Aadhaar
 * POST /auth-account/aadhaar/send-otp
 */
export function sendAadhaarOtp(data) {
  return postRequest("/auth-account/aadhaar/send-otp", data);
}

/**
 * Verify Aadhaar OTP
 * POST /auth-account/aadhaar/verify-otp
 */
export function verifyAadhaarOtp(data) {
  return postRequest("/auth-account/aadhaar/verify-otp", data);
}

// ================= ACCOUNTS (auth-account) =================
/**
 * Open new account
 * POST /auth-account/accounts/open
 */
export function openAccount(data) {
  return postRequest("/auth-account/accounts/open", data);
}

/**
 * Get my account details
 * GET /auth-account/accounts/my
 */
export function getMyAccount() {
  return getRequest("/auth-account/accounts/my");
}

/**
 * Get pending accounts (Admin)
 * GET /auth-account/accounts/pending
 */
export function getPendingAccounts() {
  return getRequest("/auth-account/accounts/pending");
}

/**
 * Approve account (Manager)
 * POST /auth-account/accounts/approve/{id}
 */
export function approveAccount(accountId) {
  return postRequest(`/auth-account/accounts/approve/${accountId}`, {});
}

/**
 * Reject account (Manager)
 * POST /auth-account/accounts/reject/{id}
 */
export function rejectAccount(accountId) {
  return postRequest(`/auth-account/accounts/reject/${accountId}`, {});
}

// ================= TRANSACTIONS (transaction-service) =================
/**
 * Deposit
 * POST /transaction-service/tx/deposit
 */
export function depositTransaction(data) {
  return postRequest("/transaction-service/tx/deposit", data);
}

/**
 * Withdraw
 * POST /transaction-service/tx/withdraw
 */
export function withdrawTransaction(data) {
  return postRequest("/transaction-service/tx/withdraw", data);
}

/**
 * Transfer
 * POST /transaction-service/tx/transfer
 */
export function transferTransaction(data) {
  return postRequest("/transaction-service/tx/transfer", data);
}

/**
 * Get mini statement
 * GET /transaction-service/tx/mini-statement?accountId=5001&limit=10
 */
export function getMiniStatement(accountId, limit = 10) {
  return getRequest(`/transaction-service/tx/mini-statement?accountId=${accountId}&limit=${limit}`);
}

/**
 * Get transaction history
 * GET /transaction-service/tx/history?accountId=5001&from=2026-01-01T00:00:00Z&to=2026-02-01T00:00:00Z
 */
export function getTransactionHistory(accountId, from, to) {
  const fromISO = new Date(from).toISOString();
  const toISO = new Date(to).toISOString();
  return getRequest(`/transaction-service/tx/history?accountId=${accountId}&from=${fromISO}&to=${toISO}`);
}

// ================= KYC REVIEW (auth-account) =================
/**
 * Get pending KYC applications (Manager)
 * GET /auth-account/review/pending
 */
export function getPendingKycReviews() {
  return getRequest("/auth-account/review/pending");
}

/**
 * Approve KYC (Manager)
 * POST /auth-account/review/{id}/approve
 */
export function approveKyc(kycId, remarks = "") {
  return postRequest(`/auth-account/review/${kycId}/approve`, { remarks });
}

/**
 * Reject KYC (Manager)
 * POST /auth-account/review/{id}/reject
 */
export function rejectKyc(kycId, remarks = "") {
  return postRequest(`/auth-account/review/${kycId}/reject`, { remarks });
}

// ================= LOANS (loan-service) =================
/**
 * Apply for loan
 * POST /loan-service/loan/apply
 */
export function applyLoan(data) {
  return postRequest("/loan-service/loan/apply", data);
}

/**
 * Get my loans
 * GET /loan-service/loan/my?userId={userId}
 */
export function getMyLoans(userId) {
  return getRequest(`/loan-service/loan/my?userId=${userId}`);
}

/**
 * Get loan products
 * GET /loan-service/loan/products
 */
export function getLoanProducts() {
  return getRequest("/loan-service/loan/products");
}

/**
 * Get loan schedule
 * GET /loan-service/loan/{loanId}/schedule
 */
export function getLoanSchedule(loanId) {
  return getRequest(`/loan-service/loan/${loanId}/schedule`);
}

/**
 * Pay EMI
 * POST /loan-service/loan/{loanId}/pay-emi
 */
export function payEmi(loanId, data) {
  return postRequest(`/loan-service/loan/${loanId}/pay-emi`, data);
}

/**
 * Get pending loans (Manager)
 * GET /loan-service/loan/manager/pending
 */
export function getPendingLoans() {
  return getRequest("/loan-service/loan/manager/pending");
}

/**
 * Approve loan (Manager)
 * POST /loan-service/loan/manager/{loanId}/approve?managerId={managerId}
 */
export function approveLoan(loanId, managerId) {
  return postRequest(`/loan-service/loan/manager/${loanId}/approve?managerId=${managerId}`, {});
}

/**
 * Reject loan (Manager)
 * POST /loan-service/loan/manager/{loanId}/reject
 */
export function rejectLoan(loanId, data) {
  return postRequest(`/loan-service/loan/manager/${loanId}/reject`, data);
}
