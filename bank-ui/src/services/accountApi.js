import { getToken } from "./auth";

const API_BASE = "http://localhost:8080";

/**
 * 1️⃣ OPEN ACCOUNT
 * POST /accounts/open
 * DTO:
 * {
 *   type: "SAVINGS" | "CURRENT" | "FIXED_DEPOSIT",
 *   currency: "INR"
 * }
 * Response: { accountId, status: "PENDING" }
 */
export const openAccountApi = async (accountData) => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/accounts/open`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify(accountData),
  });

  if (!response.ok) {
    throw new Error("Failed to open account");
  }

  return response.json();
};

/**
 * 2️⃣ GET MY ACCOUNT
 * GET /accounts/my
 * Response: { accountNumber, accountType, status }
 */
export const fetchUserStatus = async () => {
  const token = getToken();

  try {
    const response = await fetch(`${API_BASE}/accounts/my`, {
      headers: {
        Authorization: `Bearer ${token}`,
      },
    });

    if (!response.ok) {
      return {
        kycStatus: "PENDING",
        accountStatus: "PENDING",
      };
    }

    const data = await response.json();
    return {
      kycStatus: "VERIFIED",
      accountStatus: data.status === "ACTIVE" ? "ACTIVE" : "PENDING",
    };
  } catch (error) {
    console.error("Error fetching user status:", error);
    return {
      kycStatus: "PENDING",
      accountStatus: "PENDING",
    };
  }
};

/**
 * 3️⃣ GET PENDING ACCOUNTS (Manager/Admin)
 * GET /accounts/pending
 * Response: Array of { accountId, accountNumber, accountType, currency, status, openedAt, userEmail }
 */
export const getPendingAccountsApi = async () => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/accounts/pending`, {
    headers: {
      Authorization: `Bearer ${token}`,
    },
  });

  if (!response.ok) {
    throw new Error("Failed to fetch pending accounts");
  }

  return response.json();
};

/**
 * 4️⃣ APPROVE ACCOUNT (Manager)
 * POST /accounts/approve/{id}
 */
export const approveAccountApi = async (accountId) => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/accounts/approve/${accountId}`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify({}),
  });

  if (!response.ok) {
    throw new Error("Failed to approve account");
  }

  return response.json();
};

/**
 * 5️⃣ REJECT ACCOUNT (Manager)
 * POST /accounts/reject/{id}
 */
export const rejectAccountApi = async (accountId) => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/accounts/reject/${accountId}`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify({}),
  });

  if (!response.ok) {
    throw new Error("Failed to reject account");
  }

  return response.json();
};
