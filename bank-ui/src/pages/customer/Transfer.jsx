import { useState } from "react";
import RequireActiveAccount from "../../components/RequireActiveAccount";

/**
 * ACCESS NOTE:
 *
 * This page requires an ACTIVE bank account.
 *
 * Enforcement:
 * - UI links are hidden via Navbar
 * - HARD redirect enforced via RequireActiveAccount
 *
 * Reason:
 * - Backend does not allow transactions for PENDING accounts
 *
 * BACKEND LIMITATION:
 * - No fund transfer API exists yet
 *
 * REQUIRED API (to enable real transfers):
 * - POST /api/transactions/transfer
 *   {
 *     beneficiaryAccountNumber,
 *     amount,
 *     remark
 *   }
 *
 * DO NOT enable actual money transfer
 * until backend validation + balance checks exist.
 */

function Transfer() {
  // 🔹 Form state (dynamic, frontend-only for now)
  const [beneficiaryAccount, setBeneficiaryAccount] = useState("");
  const [amount, setAmount] = useState("");
  const [remark, setRemark] = useState("");

  const handleSubmit = (e) => {
    e.preventDefault();

    /**
     * TODO: Enable real transfer once backend API exists
     *
     * Required:
     * - POST /api/transactions/transfer
     * - Backend must:
     *   - validate sufficient balance
     *   - prevent self-transfer
     *   - log transaction
     *
     * For now:
     * - Prevent submission
     * - Log intent for review/testing
     */

    console.warn("TRANSFER ATTEMPT (BLOCKED)", {
      beneficiaryAccount,
      amount,
      remark,
    });

    alert(
      "Fund transfer is not enabled yet. This feature will be available once backend support is added.",
    );
  };

  return (
    <RequireActiveAccount>
      <div className="page">
        <div className="container">
          {/* PAGE TITLE */}
          <h2 className="fw-semibold mb-4">Fund Transfer</h2>

          {/* TRANSFER CARD */}
          <div className="card card-bank p-5" style={{ maxWidth: 560 }}>
            <form onSubmit={handleSubmit}>
              {/* BENEFICIARY ACCOUNT */}
              <div className="mb-4">
                <label className="form-label text-muted-custom small">
                  Beneficiary Account Number
                </label>
                <input
                  type="text"
                  className="form-control"
                  placeholder="Enter account number"
                  value={beneficiaryAccount}
                  onChange={(e) => setBeneficiaryAccount(e.target.value)}
                  required
                />
                {/* TODO: Validate beneficiary existence via backend */}
              </div>

              {/* AMOUNT */}
              <div className="mb-4">
                <label className="form-label text-muted-custom small">
                  Amount
                </label>
                <input
                  type="number"
                  className="form-control"
                  placeholder="₹0.00"
                  value={amount}
                  onChange={(e) => setAmount(e.target.value)}
                  min="1"
                  required
                />
                {/* TODO: Validate amount against available balance */}
              </div>

              {/* REMARK */}
              <div className="mb-5">
                <label className="form-label text-muted-custom small">
                  Remark (optional)
                </label>
                <input
                  type="text"
                  className="form-control"
                  placeholder="e.g. Rent payment"
                  value={remark}
                  onChange={(e) => setRemark(e.target.value)}
                />
              </div>

              {/* ACTION */}
              <button
                type="submit"
                className="btn btn-primary w-100 fw-semibold py-2"
              >
                Transfer Money
              </button>

              {/* INFO NOTE */}
              <div className="text-muted-custom small text-center mt-3">
                Fund transfer will be enabled once backend support is available.
              </div>
            </form>
          </div>
        </div>
      </div>
    </RequireActiveAccount>
  );
}

export default Transfer;
