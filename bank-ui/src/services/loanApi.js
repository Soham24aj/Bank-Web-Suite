import { getToken } from "./auth";

const API_BASE = "http://localhost:8080";

/**
 * 1️⃣ GET LOAN PRODUCTS
 * GET /loan/products
 * 
 * Response: Array of LoanProduct
 */
export const getLoanProductsApi = async () => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/loan/products`, {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    throw new Error("Failed to fetch loan products");
  }

  return response.json();
};

/**
 * 2️⃣ APPLY FOR LOAN
 * POST /loan/apply
 * 
 * Request: ApplyLoanRequest
 * {
 *   loanRef: string,
 *   productCode: string,
 *   userId: number,
 *   accountId: number,
 *   principalAmount: number,
 *   tenureMonths: number,
 *   interestRate: number,
 *   applicantMonthlyIncome: number,
 *   applicantCity: string,
 *   applicantDob: string (YYYY-MM-DD),
 *   applicantMobile: string,
 *   remarks: string
 * }
 * 
 * Response: LoanApplicationResponse
 */
export const applyLoanApi = async (data) => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/loan/apply`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify(data),
  });

  if (!response.ok) {
    const error = await response.text();
    throw new Error(error || "Failed to apply for loan");
  }

  return response.json();
};

/**
 * 3️⃣ GET MY LOANS
 * GET /loan/my?userId={userId}
 * 
 * Response: Array of LoanApplicationResponse
 */
export const getMyLoansApi = async (userId) => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/loan/my?userId=${userId}`, {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    throw new Error("Failed to fetch loans");
  }

  return response.json();
};

/**
 * 4️⃣ GET LOAN SCHEDULE
 * GET /loan/{loanId}/schedule
 * 
 * Response: Array of EmiScheduleRowResponse
 */
export const getLoanScheduleApi = async (loanId) => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/loan/${loanId}/schedule`, {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    throw new Error("Failed to fetch loan schedule");
  }

  return response.json();
};

/**
 * 5️⃣ PAY EMI
 * POST /loan/{loanId}/pay-emi
 * 
 * Request: EmiPaymentRequest
 * Response: LoanEmiSchedule
 */
export const payEmiApi = async (loanId, data) => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/loan/${loanId}/pay-emi`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify(data),
  });

  if (!response.ok) {
    throw new Error("Failed to pay EMI");
  }

  return response.json();
};

/**
 * 6️⃣ GET PENDING LOANS (Manager)
 * GET /loan/manager/pending
 * 
 * Response: Array of LoanApplicationResponse
 */
export const getPendingLoansApi = async () => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/loan/manager/pending`, {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    throw new Error("Failed to fetch pending loans");
  }

  return response.json();
};

/**
 * 7️⃣ APPROVE LOAN (Manager)
 * POST /loan/manager/{loanId}/approve?managerId={managerId}
 * 
 * Response: LoanApplicationResponse
 */
export const approveLoanApi = async (loanId, managerId) => {
  const token = getToken();

  const response = await fetch(
    `${API_BASE}/loan/manager/${loanId}/approve?managerId=${managerId}`,
    {
      method: "POST",
      headers: {
        Authorization: `Bearer ${token}`,
        "Content-Type": "application/json",
      },
      body: JSON.stringify({}),
    }
  );

  if (!response.ok) {
    throw new Error("Failed to approve loan");
  }

  return response.json();
};

/**
 * 8️⃣ REJECT LOAN (Manager)
 * POST /loan/manager/{loanId}/reject
 * 
 * Request: RejectLoanRequest { managerId, reason }
 * Response: LoanApplicationResponse
 */
export const rejectLoanApi = async (loanId, data) => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/loan/manager/${loanId}/reject`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify(data),
  });

  if (!response.ok) {
    throw new Error("Failed to reject loan");
  }

  return response.json();
};
