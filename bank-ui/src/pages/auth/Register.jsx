import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import { registerApi } from "../../services/authApi";
import { setAuth } from "../../services/auth";

function Register() {
  const navigate = useNavigate();

  const [form, setForm] = useState({
    fullName: "",
    email: "",
    password: "",
    phone: "",
    dob: "",
    addressLine1: "",
    addressLine2: "",
    city: "",
    state: "",
    postalCode: "",
    country: "",
    agreeToTerms: false,
  });

  const [errors, setErrors] = useState({});
  const [apiError, setApiError] = useState("");
  const [loading, setLoading] = useState(false);

  const update = (k, v) => {
    setForm((p) => ({ ...p, [k]: v }));
    setErrors((e) => ({ ...e, [k]: "" })); // clear field error on change
  };

  /* ---------------- VALIDATION ---------------- */

  const validate = () => {
    const e = {};
    const nameRegex = /^[A-Za-z ]+$/;
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    const strongPwd =
      /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[@$!%*?&])[A-Za-z\d@$!%*?&]{8,}$/;

    // Full Name
    if (!form.fullName.trim()) e.fullName = "Full name is required";
    else if (form.fullName.length < 3)
      e.fullName = "Name must be at least 3 characters";
    else if (!nameRegex.test(form.fullName))
      e.fullName = "Name must contain only letters";

    // Email
    if (!form.email) e.email = "Email is required";
    else if (!emailRegex.test(form.email)) e.email = "Invalid email address";

    // Password
    if (!form.password) e.password = "Password is required";
    else if (!strongPwd.test(form.password))
      e.password =
        "Password must be 8+ chars with uppercase, lowercase, number & symbol";

    // DOB (18+)
    if (!form.dob) {
      e.dob = "Date of birth is required";
    } else {
      const dob = new Date(form.dob);
      const today = new Date();
      let age = today.getFullYear() - dob.getFullYear();
      const m = today.getMonth() - dob.getMonth();
      if (m < 0 || (m === 0 && today.getDate() < dob.getDate())) age--;
      if (age < 18) e.dob = "You must be at least 18 years old";
    }

    // Address Line 1
    if (!form.addressLine1.trim())
      e.addressLine1 = "Address Line 1 is required";
    else if (form.addressLine1.length < 5)
      e.addressLine1 = "Address is too short";

    // Address Line 2 (optional)
    if (form.addressLine2 && form.addressLine2.length < 3)
      e.addressLine2 = "Must be at least 3 characters";

    // City
    if (!form.city) e.city = "City is required";
    else if (!nameRegex.test(form.city))
      e.city = "City must contain only letters";

    // State
    if (!form.state) e.state = "State is required";
    else if (!nameRegex.test(form.state))
      e.state = "State must contain only letters";

    // Country
    if (!form.country) e.country = "Country is required";
    else if (!nameRegex.test(form.country))
      e.country = "Country must contain only letters";

    return e;
  };

  /* ---------------- SUBMIT ---------------- */

  const handleSubmit = async (e) => {
    e.preventDefault();
    setApiError("");

    const validationErrors = validate();
    if (Object.keys(validationErrors).length > 0) {
      setErrors(validationErrors);
      return;
    }

    try {
      setLoading(true);
      const authData = await registerApi(form);
      setAuth(authData);
      navigate("/kyc");
    } catch (err) {
      setApiError(err.message || "Registration failed");
    } finally {
      setLoading(false);
    }
  };

  /* ---------------- UI ---------------- */

  return (
    <div className="page">
      <div className="container d-flex justify-content-center">
        <div
          className="card card-bank p-5 mt-5"
          style={{ maxWidth: 520, width: "100%" }}
        >
          <h3 className="fw-semibold text-center mb-2">Create Account</h3>

          {apiError && <div className="alert alert-danger">{apiError}</div>}

          <form onSubmit={handleSubmit} noValidate>
            <input
              className={`form-control mb-1 ${errors.fullName && "is-invalid"}`}
              placeholder="Full Name"
              onChange={(e) => update("fullName", e.target.value)}
            />
            <div className="invalid-feedback mb-2">{errors.fullName}</div>

            <input
              className={`form-control mb-1 ${errors.email && "is-invalid"}`}
              placeholder="Email"
              onChange={(e) => update("email", e.target.value)}
            />
            <div className="invalid-feedback mb-2">{errors.email}</div>

            <input
              className={`form-control mb-1 ${errors.password && "is-invalid"}`}
              type="password"
              placeholder="Password"
              onChange={(e) => update("password", e.target.value)}
            />
            <div className="invalid-feedback mb-2">{errors.password}</div>

            <input
              className={`form-control mb-1 ${errors.dob && "is-invalid"}`}
              type="date"
              onChange={(e) => update("dob", e.target.value)}
            />
            <div className="invalid-feedback mb-2">{errors.dob}</div>

            <input
              className={`form-control mb-1 ${errors.addressLine1 && "is-invalid"}`}
              placeholder="Address Line 1"
              onChange={(e) => update("addressLine1", e.target.value)}
            />
            <div className="invalid-feedback mb-2">{errors.addressLine1}</div>

            <input
              className={`form-control mb-1 ${errors.addressLine2 && "is-invalid"}`}
              placeholder="Address Line 2 (optional)"
              onChange={(e) => update("addressLine2", e.target.value)}
            />
            <div className="invalid-feedback mb-2">{errors.addressLine2}</div>

            <input
              className={`form-control mb-1 ${errors.city && "is-invalid"}`}
              placeholder="City"
              onChange={(e) => update("city", e.target.value)}
            />
            <div className="invalid-feedback mb-2">{errors.city}</div>

            <input
              className={`form-control mb-1 ${errors.state && "is-invalid"}`}
              placeholder="State"
              onChange={(e) => update("state", e.target.value)}
            />
            <div className="invalid-feedback mb-2">{errors.state}</div>

            <input
              className={`form-control mb-3 ${errors.country && "is-invalid"}`}
              placeholder="Country"
              onChange={(e) => update("country", e.target.value)}
            />
            <div className="invalid-feedback mb-3">{errors.country}</div>

            <button
              className="btn btn-primary w-100 fw-semibold"
              disabled={loading}
            >
              {loading ? "Creating..." : "Create Account"}
            </button>
          </form>

          <div className="text-center small mt-3">
            Already have an account? <Link to="/kyc">Login</Link>
          </div>
        </div>
      </div>
    </div>
  );
}

export default Register;
