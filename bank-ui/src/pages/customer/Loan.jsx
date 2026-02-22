import { useEffect, useState } from "react";
import RequireActiveAccount from "../../components/RequireActiveAccount";

/**
 * LOANS PAGE
 *
 * RULES FOLLOWED:
 * - Layout NOT changed
 * - No fake loan data
 * - Dynamic behavior only where backend supports it
 * - All missing data clearly marked (code + UI)
 *
 * CURRENT BACKEND CAPABILITY:
 * - Loan application submission ONLY
 *
 * MISSING BACKEND APIs (REQUIRED FOR FULL PAGE):
 * - GET /api/loans/my
 *   → list of applied loans
 * - GET /api/loans/{loanId}
 *   → loan details, status, EMI info
 */

function Loans() {
  // 🔹 Placeholder for future dynamic loan data
  // DO NOT populate until backend provides read API
  const [loans, setLoans] = useState([]);

  useEffect(() => {
    /**
     * TODO: Fetch user's loan applications
     *
     * Required API:
     * - GET /api/loans/my
     *
     * Expected response:
     * [
     *   {
     *     id,
     *     type,
     *     amount,
     *     tenure,
     *     status
     *   }
     * ]
     *
     * For now:
     * - Keep empty
     * - Show honest empty state
     */
  }, []);

  return (
    <RequireActiveAccount>
      <div className="page">
        <div className="container">
          {/* ================= PAGE HEADER ================= */}
          <div className="mb-4">
            <h3 className="fw-semibold">Loans</h3>
            <p className="text-muted-custom mb-0">
              Manage and track your loan applications
            </p>
          </div>

          {/* ================= APPLY LOAN CTA ================= */}
          <div className="card card-soft p-4 mb-4">
            <div className="d-flex justify-content-between align-items-center">
              <div>
                <div className="fw-semibold">Apply for a Loan</div>
                <div className="text-muted-custom small">
                  Choose a loan type and submit an application
                </div>
              </div>

              {/* 
                NOTE:
                - This button SHOULD navigate to loan application form
                - Loan submission API exists
                - Loan listing API does NOT exist yet
              */}
              <a href="/loans/apply" className="btn btn-primary">
                Apply Loan
              </a>
            </div>
          </div>

          {/* ================= LOAN LIST ================= */}
          <div className="card card-bank p-4">
            {loans.length === 0 ? (
              <div className="text-muted-custom text-center py-5">
                No loan applications found.
                <br />
                <small className="text-muted">
                  Your submitted loans will appear here once available.
                </small>
                {/*
                  TODO:
                  - Populate this section using:
                    GET /api/loans/my

                  NOTE:
                  - Do NOT show fake loans
                  - Do NOT assume loan approval
                */}
              </div>
            ) : (
              <table className="table align-middle mb-0">
                <thead>
                  <tr>
                    <th>Loan Type</th>
                    <th>Amount</th>
                    <th>Tenure</th>
                    <th>Status</th>
                  </tr>
                </thead>
                <tbody>
                  {loans.map((loan) => (
                    <tr key={loan.id}>
                      <td>{loan.type}</td>
                      <td>₹{loan.amount}</td>
                      <td>{loan.tenure} months</td>
                      <td>
                        <span className="badge bg-info text-dark">
                          {loan.status}
                        </span>
                      </td>
                    </tr>
                  ))}
                </tbody>

                {/*
                  READY FOR FUTURE:
                  - Table structure is final
                  - Only data source is missing
                  - No UI change required later
                */}
              </table>
            )}
          </div>
        </div>
      </div>
    </RequireActiveAccount>
  );
}

export default Loans;
