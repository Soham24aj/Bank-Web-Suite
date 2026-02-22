import { useEffect, useState } from "react";
import RequireActiveAccount from "../../components/RequireActiveAccount";

/**
 * TRANSACTIONS PAGE
 *
 * RULES FOLLOWED:
 * - Layout NOT changed
 * - No fake/static transactions
 * - Dynamic behavior only where backend allows
 * - Missing data clearly marked for later implementation
 *
 * CURRENT BACKEND LIMITATION:
 * - No API exists to fetch transaction list
 *
 * REQUIRED API (for full functionality):
 * - GET /api/transactions/account/{accountId}
 */

function Transactions() {
  // 🔹 Placeholder state for future dynamic data
  // DO NOT populate until backend API exists
  const [transactions, setTransactions] = useState([]);

  useEffect(() => {
    /**
     * TODO: Fetch transactions from backend
     *
     * Required:
     * - GET /api/transactions/account/{accountId}
     *
     * Example:
     * fetchTransactions().then(setTransactions);
     *
     * For now:
     * - Keep empty array
     * - Show honest empty state
     */
  }, []);

  return (
    <RequireActiveAccount>
      <div className="page">
        <div className="container">
          {/* ================= PAGE HEADER ================= */}
          <div className="mb-4">
            <h3 className="fw-semibold">Transactions</h3>
            <p className="text-muted-custom mb-0">
              View your recent transaction history
            </p>
          </div>

          {/* ================= TRANSACTIONS LIST ================= */}
          <div className="card card-bank p-4">
            {transactions.length === 0 ? (
              <div className="text-muted-custom text-center py-5">
                No transactions available.
                <br />
                <small className="text-muted">
                  Your transaction history will appear here once transactions
                  are made.
                </small>
                {/* 
                  TODO:
                  - Populate this list using:
                    GET /api/transactions/account/{accountId}

                  Expected response shape:
                  [
                    {
                      id,
                      type,
                      description,
                      amount,
                      createdAt
                    }
                  ]
                */}
              </div>
            ) : (
              <table className="table align-middle mb-0">
                <thead>
                  <tr>
                    <th>Date</th>
                    <th>Description</th>
                    <th className="text-end">Amount</th>
                  </tr>
                </thead>
                <tbody>
                  {transactions.map((txn) => (
                    <tr key={txn.id}>
                      <td>{txn.createdAt}</td>
                      <td>{txn.description}</td>
                      <td
                        className={`text-end fw-semibold ${
                          txn.amount < 0 ? "text-danger" : "text-success"
                        }`}
                      >
                        ₹{txn.amount}
                      </td>
                    </tr>
                  ))}
                </tbody>

                {/* 
                  NOTE:
                  - This table rendering is READY
                  - Only data source is missing
                  - No UI change required when API is added
                */}
              </table>
            )}
          </div>
        </div>
      </div>
    </RequireActiveAccount>
  );
}

export default Transactions;
