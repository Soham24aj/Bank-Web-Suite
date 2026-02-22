import { getToken } from "./auth";

const API_BASE = "http://localhost:8080";

/**
 * 1️⃣ GET TRANSACTION MINI STATEMENT
 * GET /tx/mini-statement?accountId=5001&limit=10
 * 
 * Response: Array of LedgerEntry
 */
export const getMiniStatementApi = async (accountId, limit = 10) => {
  const token = getToken();

  const response = await fetch(
    `${API_BASE}/tx/mini-statement?accountId=${accountId}&limit=${limit}`,
    {
      headers: {
        Authorization: `Bearer ${token}`,
      },
    }
  );

  if (!response.ok) {
    throw new Error("Failed to fetch mini statement");
  }

  return response.json();
};

/**
 * 2️⃣ GET TRANSACTION HISTORY
 * GET /tx/history?accountId=5001&from=2026-01-01T00:00:00Z&to=2026-02-01T00:00:00Z
 * 
 * Response: Array of LedgerEntry
 */
export const getTransactionHistoryApi = async (accountId, from, to) => {
  const token = getToken();
  const fromISO = new Date(from).toISOString();
  const toISO = new Date(to).toISOString();

  const response = await fetch(
    `${API_BASE}/tx/history?accountId=${accountId}&from=${fromISO}&to=${toISO}`,
    {
      headers: {
        Authorization: `Bearer ${token}`,
      },
    }
  );

  if (!response.ok) {
    throw new Error("Failed to fetch transaction history");
  }

  return response.json();
};

/**
 * 3️⃣ DEPOSIT
 * POST /tx/deposit
 * 
 * Request: DepositRequest (accountId, amount, narration)
 * Response: DepositResponse
 */
export const depositApi = async (data) => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/tx/deposit`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify(data),
  });

  if (!response.ok) {
    throw new Error("Failed to process deposit");
  }

  return response.json();
};

/**
 * 4️⃣ WITHDRAW
 * POST /tx/withdraw
 * 
 * Request: WithdrawRequest (accountId, amount, narration)
 * Response: WithdrawResponse
 */
export const withdrawApi = async (data) => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/tx/withdraw`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify(data),
  });

  if (!response.ok) {
    throw new Error("Failed to process withdrawal");
  }

  return response.json();
};

/**
 * 5️⃣ TRANSFER
 * POST /tx/transfer
 * 
 * Request: TransferRequest (fromAccountId, toAccountId, amount, narration)
 * Response: TransferResponse
 */
export const transferApi = async (data) => {
  const token = getToken();

  const response = await fetch(`${API_BASE}/tx/transfer`, {
    method: "POST",
    headers: {
      Authorization: `Bearer ${token}`,
      "Content-Type": "application/json",
    },
    body: JSON.stringify(data),
  });

  if (!response.ok) {
    throw new Error("Failed to process transfer");
  }

  return response.json();
};
