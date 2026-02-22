import { useState } from "react";
import { useNavigate } from "react-router-dom";

function Kyc() {
  const navigate = useNavigate();
  const [form, setForm] = useState({
    documentType: "",
    documentNumber: "",
    documentFile: null,
  });

  const [error, setError] = useState("");

  const update = (k, v) => setForm((p) => ({ ...p, [k]: v }));

  const validateDocumentNumber = (type, value) => {
    const rules = {
      AADHAR: /^\d{12}$/,
      PAN: /^[A-Z]{5}[0-9]{4}[A-Z]{1}$/,
      PASSPORT: /^[A-Z][0-9]{7}$/,
    };

    if (!rules[type]) return false;
    return rules[type].test(value);
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    setError("");

    if (!form.documentType) return setError("Document type is required");

    if (!form.documentNumber.trim())
      return setError("Document number is required");

    if (!validateDocumentNumber(form.documentType, form.documentNumber)) {
      if (form.documentType === "AADHAR")
        return setError("Aadhar number must be 12 digits");

      if (form.documentType === "PAN")
        return setError("Invalid PAN format (e.g. ABCDE1234F)");

      if (form.documentType === "PASSPORT")
        return setError("Invalid passport number format");
    }

    if (!form.documentFile) return setError("Document file is required");

    /**
     * Backend-ready payload:
     * POST /api/kyc
     * Content-Type: multipart/form-data
     */
    const kycPayload = new FormData();
    kycPayload.append("documentType", form.documentType);
    kycPayload.append("documentNumber", form.documentNumber);
    kycPayload.append("documentFile", form.documentFile);

    console.log("KYC FORM DATA:", [...kycPayload.entries()]);
    // KYC submitted successfully
    // Redirect to Open Account page
    navigate("/open-account");
  };

  return (
    <div className="container my-5">
      <div className="card shadow-sm border-0">
        <div className="card-body px-4 px-md-5 py-4">
          <h1 className="fs-3 fw-semibold mb-3">KYC Verification</h1>

          <p className="text-muted mb-4">
            As per banking regulations, KYC verification is mandatory to
            activate your account.
          </p>

          {error && <div className="alert alert-danger">{error}</div>}

          <form onSubmit={handleSubmit} encType="multipart/form-data">
            <div className="mb-3">
              <label className="form-label">Document Type</label>
              <select
                className="form-select"
                value={form.documentType}
                onChange={(e) => update("documentType", e.target.value)}
              >
                <option value="">Select</option>
                <option value="AADHAR">Aadhar Card</option>
                <option value="PAN">PAN Card</option>
                <option value="PASSPORT">Passport</option>
              </select>
            </div>

            <div className="mb-3">
              <label className="form-label">Document Number</label>
              <input
                type="text"
                className="form-control"
                value={form.documentNumber}
                onChange={(e) =>
                  update(
                    "documentNumber",
                    form.documentType === "PAN"
                      ? e.targetvalue.toUpperCase()
                      : e.target.value,
                  )
                }
              />
            </div>

            <div className="mb-4">
              <label className="form-label">Upload Document</label>
              <input
                type="file"
                className="form-control"
                accept=".jpg,.jpeg,.png,.pdf"
                onChange={(e) => update("documentFile", e.target.files[0])}
              />
              <div className="form-text">Accepted formats: JPG, PNG, PDF</div>
            </div>

            <button className="btn btn-primary w-100 fw-semibold">
              Submit KYC
            </button>
          </form>
        </div>
      </div>
    </div>
  );
}

export default Kyc;
