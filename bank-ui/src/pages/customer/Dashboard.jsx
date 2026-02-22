import { useEffect, useState } from "react";
import { fetchUserStatus } from "../../services/accountApi";
import { DEV_BYPASS_ACCOUNT_GUARD } from "../../config/devConfig.js";
import { useNavigate } from "react-router-dom";

/**
 * DASHBOARD IMPLEMENTATION NOTES
 *
 * RULE:
 * - Do NOT change layout.
 * - Make everything dynamic that backend allows.
 * - For unavailable data:
 *   - keep UI
 *   - show placeholder
 *   - COMMENT what API is required
 */

function Dashboard() {
  // 🔹 Dynamic state (REAL backend data)
  const [accountStatus, setAccountStatus] = useState(null);
  const [loading, setLoading] = useState(true);
  const navigate = useNavigate();

  useEffect(() => {
    // DEV MODE: allow routing/navigation testing
    if (DEV_BYPASS_ACCOUNT_GUARD) {
      setLoading(false);
      return;
    }

    fetchUserStatus()
      .then(({ accountStatus }) => {
        if (accountStatus !== "ACTIVE") {
          navigate("/dashboard", { replace: true });
        }
      })
      .catch((err) => {
        console.error("Account status check failed", err);
        navigate("/dashboard", { replace: true });
      })
      .finally(() => setLoading(false));
  }, [navigate]);

  if (loading) {
    return (
      <div className="page">
        <div className="container py-5 text-center">Loading dashboard...</div>
      </div>
    );
  }

  return (
    <div className="page">
      <div className="container">
        {/* ================= HERO CARD ================= */}
        <div className="card card-bank p-5 position-relative mb-5">
          <div className="text-muted-custom small">Available Balance</div>

          <h1 className="fw-bold text-primary mt-1">
            ₹0
            {/* TODO: Replace with real balance
                Requires: GET /api/accounts/me → balance */}
          </h1>

          <div className="text-muted-custom small">
            Savings Account • XXXX-XXXX
            {/* TODO: Replace with real accountType & accountNumber
                Requires: GET /api/accounts/me */}
          </div>

          <span
            className={`badge position-absolute top-0 end-0 m-4 px-3 py-2 ${
              accountStatus === "ACTIVE" ? "bg-success" : "bg-warning text-dark"
            }`}
          >
            {accountStatus}
            {/* Dynamic: derived from GET /api/accounts/status */}
          </span>
        </div>

        {/* ================= STATS ================= */}
        <div className="row mb-5">
          <div className="col-md-4">
            <div className="card card-soft p-4 text-center">
              <div className="text-muted-custom small mb-1">
                Total Transactions
              </div>
              <div className="fw-bold fs-5 text-dark">—</div>
              {/* TODO: Requires GET /api/transactions/stats */}
            </div>
          </div>

          <div className="col-md-4">
            <div className="card card-soft p-4 text-center">
              <div className="text-muted-custom small mb-1">Last Credit</div>
              <div className="fw-bold fs-5 text-dark">—</div>
              {/* TODO: Requires GET /api/transactions/stats */}
            </div>
          </div>

          <div className="col-md-4">
            <div className="card card-soft p-4 text-center">
              <div className="text-muted-custom small mb-1">Last Debit</div>
              <div className="fw-bold fs-5 text-dark">—</div>
              {/* TODO: Requires GET /api/transactions/stats */}
            </div>
          </div>
        </div>

        {/* ================= RECENT ACTIVITY ================= */}
        <div className="card card-bank p-5">
          <h5 className="fw-semibold mb-4">Recent Activity</h5>

          <div className="text-muted-custom text-center py-4">
            No transactions to display.
            <br />
            <small className="text-muted">
              Transaction history will appear here once available.
            </small>
            {/* TODO: Requires GET /api/transactions/account/{accountId} */}
          </div>
        </div>
      </div>
    </div>
  );
}

export default Dashboard;
