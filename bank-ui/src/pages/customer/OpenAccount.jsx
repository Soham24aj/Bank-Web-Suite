import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { openAccountApi } from "../../services/accountApi";

function OpenAccount() {
  const navigate = useNavigate();

  const [form, setForm] = useState({
    type: "",
    currency: "INR",
  });

  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  const update = (k, v) => setForm((p) => ({ ...p, [k]: v }));

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");

    if (!form.type) return setError("Please select an account type");

    try {
      setLoading(true);

      /**
       * DTO sent to backend:
       * {
       *   type: "SAVINGS" | "CURRENT" | "FIXED_DEPOSIT",
       *   currency: "INR"
       * }
       *
       * POST /api/accounts
       */
      try {
        setLoading(true);

        await openAccountApi(form);

        // Account created with status = PENDING
        navigate("/dashboard");
      } catch (err) {
        setError(err.response?.data?.message || "Failed to open account");
      } finally {
        setLoading(false);
      }
    } catch (err) {
      setError("Failed to open account");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container my-5">
      <div className="card shadow-sm border-0">
        <div className="card-body px-4 px-md-5 py-4">
          <h1 className="fs-3 fw-semibold mb-3">Open a New Account</h1>

          <p className="text-muted mb-4">
            Choose the type of account you want to open. Your request will be
            reviewed before activation.
          </p>

          {error && <div className="alert alert-danger">{error}</div>}

          <form onSubmit={handleSubmit}>
            {/* Account Type */}
            <div className="mb-3">
              <label className="form-label">Account Type</label>
              <select
                className="form-select"
                value={form.type}
                onChange={(e) => update("type", e.target.value)}
              >
                <option value="">Select account type</option>
                <option value="SAVINGS">Savings Account</option>
                <option value="CURRENT">Current Account</option>
                <option value="FIXED_DEPOSIT">Fixed Deposit</option>
              </select>
            </div>

            {/* Currency */}
            <div className="mb-4">
              <label className="form-label">Currency</label>
              <input
                type="text"
                className="form-control"
                value={form.currency}
                disabled
              />
            </div>

            <button
              className="btn btn-primary w-100 fw-semibold"
              disabled={loading}
            >
              {loading ? "Submitting..." : "Open Account"}
            </button>
          </form>
        </div>
      </div>
    </div>
  );
}

export default OpenAccount;
