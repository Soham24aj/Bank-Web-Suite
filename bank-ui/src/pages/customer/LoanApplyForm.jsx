import { useEffect, useMemo, useState } from "react";
import { useLocation, useNavigate, useParams } from "react-router-dom";
import axios from "axios";

const BASE_URL = "http://localhost:8084";

function calculateEmi(P, annualRate, n) {
  const principal = Number(P || 0);
  const rate = Number(annualRate || 0);
  const months = Number(n || 0);

  if (principal <= 0 || rate <= 0 || months <= 0) return 0;

  const r = rate / 12 / 100;
  return Math.round(
    (principal * r * Math.pow(1 + r, months)) / (Math.pow(1 + r, months) - 1),
  );
}

export default function LoanApplyForm() {
  const { type } = useParams();
  const { state } = useLocation();
  const navigate = useNavigate();

  // ---------------- STATE ----------------
  const [form, setForm] = useState({
    productCode: state?.productCode || type || "",
    principalAmount: state?.principalAmount || "",
    interestRate: state?.interestRate || "",
    tenureMonths: state?.tenureMonths || "",

    applicantDob: "",
    applicantMobile: "",
    applicantMonthlyIncome: "",
    applicantCity: "",
    remarks: "",

    termsAccepted: false,
  });

  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [success, setSuccess] = useState(null);

  // ---------------- DERIVED ----------------
  const emiAmount = useMemo(
    () =>
      calculateEmi(form.principalAmount, form.interestRate, form.tenureMonths),
    [form],
  );

  const tenureLabel = useMemo(() => {
    const m = Number(form.tenureMonths || 0);
    const y = Math.floor(m / 12);
    const mm = m % 12;
    return `${y} year${y !== 1 ? "s" : ""} ${mm} month${mm !== 1 ? "s" : ""}`;
  }, [form.tenureMonths]);

  // ---------------- HANDLERS ----------------
  const onChange = (e) => {
    const { name, value, type, checked } = e.target;
    setForm((prev) => ({
      ...prev,
      [name]: type === "checkbox" ? checked : value,
    }));
  };

  const validate = () => {
    if (!form.applicantDob) return "Date of birth is required";
    if (!/^\d{10}$/.test(form.applicantMobile))
      return "Mobile number must be 10 digits";
    if (!form.applicantMonthlyIncome || form.applicantMonthlyIncome <= 0)
      return "Monthly income must be greater than 0";
    if (!form.applicantCity) return "City is required";
    if (!form.termsAccepted) return "Please accept the Terms & Conditions";

    return "";
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");
    setSuccess(null);

    const msg = validate();
    if (msg) {
      setError(msg);
      return;
    }

    const payload = {
      productCode: form.productCode,
      principalAmount: Number(form.principalAmount),
      interestRate: Number(form.interestRate),
      tenureMonths: Number(form.tenureMonths),

      applicantDob: form.applicantDob,
      applicantMobile: form.applicantMobile,
      applicantMonthlyIncome: Number(form.applicantMonthlyIncome),
      applicantCity: form.applicantCity,
      remarks: form.remarks,
    };

    try {
      setLoading(true);
      const res = await axios.post(`${BASE_URL}/loan/apply`, payload);
      setSuccess(res.data);
    } catch (err) {
      setError(
        err?.response?.data?.message ||
          err.message ||
          "Loan application failed",
      );
    } finally {
      setLoading(false);
    }
  };

  // ---------------- UI ----------------
  return (
    <div className="page bg-light">
      <div className="container py-5">
        <div className="card card-bank p-5 rounded-4 shadow-sm">
          <div className="d-flex justify-content-between align-items-start mb-4">
            <div>
              <h3 className="fw-semibold">Apply for {form.productCode} Loan</h3>
              <p className="text-muted mb-0">
                EMI: <strong>₹{emiAmount.toLocaleString()}</strong> •{" "}
                {tenureLabel}
              </p>
            </div>
          </div>

          <form onSubmit={handleSubmit}>
            {/* LOAN SUMMARY */}
            <div className="row g-3 mb-4">
              <div className="col-md-3">
                <label className="form-label">Product</label>
                <input
                  className="form-control"
                  value={form.productCode}
                  readOnly
                />
              </div>

              <div className="col-md-3">
                <label className="form-label">Loan Amount (₹)</label>
                <input
                  className="form-control"
                  name="principalAmount"
                  value={form.principalAmount}
                  onChange={onChange}
                  type="number"
                />
              </div>

              <div className="col-md-3">
                <label className="form-label">Interest (%)</label>
                <input
                  className="form-control"
                  name="interestRate"
                  value={form.interestRate}
                  onChange={onChange}
                  type="number"
                  step="0.01"
                />
              </div>

              <div className="col-md-3">
                <label className="form-label">Tenure (months)</label>
                <input
                  className="form-control"
                  name="tenureMonths"
                  value={form.tenureMonths}
                  onChange={onChange}
                  type="number"
                />
                <small className="text-muted">{tenureLabel}</small>
              </div>
            </div>

            <hr />

            {/* APPLICANT DETAILS */}
            <h5 className="fw-semibold mb-3">Applicant Details</h5>

            <div className="row g-3">
              <div className="col-md-6">
                <label className="form-label">Date of Birth *</label>
                <input
                  type="date"
                  name="applicantDob"
                  className="form-control"
                  value={form.applicantDob}
                  onChange={onChange}
                />
              </div>

              <div className="col-md-6">
                <label className="form-label">Mobile Number *</label>
                <input
                  type="tel"
                  name="applicantMobile"
                  className="form-control"
                  value={form.applicantMobile}
                  onChange={onChange}
                />
              </div>

              <div className="col-md-6">
                <label className="form-label">Monthly Income (₹) *</label>
                <input
                  type="number"
                  name="applicantMonthlyIncome"
                  className="form-control"
                  value={form.applicantMonthlyIncome}
                  onChange={onChange}
                />
              </div>

              <div className="col-md-6">
                <label className="form-label">City *</label>
                <input
                  type="text"
                  name="applicantCity"
                  className="form-control"
                  value={form.applicantCity}
                  onChange={onChange}
                />
              </div>

              <div className="col-12">
                <label className="form-label">Remarks</label>
                <textarea
                  className="form-control"
                  rows="3"
                  name="remarks"
                  value={form.remarks}
                  onChange={onChange}
                />
              </div>
            </div>

            <div className="form-check mt-4">
              <input
                className="form-check-input"
                type="checkbox"
                name="termsAccepted"
                checked={form.termsAccepted}
                onChange={onChange}
              />
              <label className="form-check-label">
                I agree to the Terms & Conditions of Bank Suite
              </label>
            </div>

            {error && <div className="alert alert-danger mt-4">{error}</div>}

            {success && (
              <div className="alert alert-success mt-4">
                Loan submitted successfully ✅
                <div className="mt-2">
                  <strong>Loan Ref:</strong> {success.loanRef}
                </div>
              </div>
            )}

            <button className="btn btn-primary mt-4 px-4" disabled={loading}>
              {loading ? "Submitting..." : "Confirm & Submit"}
            </button>
          </form>
        </div>
      </div>
    </div>
  );
}
