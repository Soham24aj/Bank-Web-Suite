import { useEffect, useState } from "react";
import { fetchUserStatus } from "../../services/accountApi";

/**
 * PROFILE PAGE
 *
 * RULES FOLLOWED:
 * - Layout NOT changed
 * - Only real backend data is shown dynamically
 * - Missing data is clearly marked (UI + code comments)
 *
 * CURRENT BACKEND LIMITATION:
 * - No API exists to fetch user profile details
 *
 * REQUIRED API (for full profile):
 * - GET /api/users/me
 *   → fullName, email, dob, address, etc.
 */

function Profile() {
  // 🔹 Real backend-backed state
  const [accountStatus, setAccountStatus] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchUserStatus()
      .then((res) => {
        setAccountStatus(res.accountStatus); // ACTIVE | PENDING
      })
      .catch((err) => {
        console.error("Profile: failed to fetch account status", err);
      })
      .finally(() => setLoading(false));
  }, []);

  if (loading) {
    return (
      <div className="page">
        <div className="container py-5 text-center">Loading profile...</div>
      </div>
    );
  }

  return (
    <div className="page">
      <div className="container">
        {/* ================= PAGE HEADER ================= */}
        <div className="mb-4">
          <h3 className="fw-semibold">Profile</h3>
          <p className="text-muted-custom mb-0">
            View your personal and account information
          </p>
        </div>

        {/* ================= PROFILE CARD ================= */}
        <div className="card card-bank p-5 mb-5">
          <div className="row g-4">
            <div className="col-md-6">
              <div className="text-muted-custom small">Full Name</div>
              <div className="fw-semibold">—</div>
              {/* TODO: Requires GET /api/users/me → fullName */}
            </div>

            <div className="col-md-6">
              <div className="text-muted-custom small">Email</div>
              <div className="fw-semibold">—</div>
              {/* TODO: Requires GET /api/users/me → email */}
            </div>

            <div className="col-md-6">
              <div className="text-muted-custom small">Date of Birth</div>
              <div className="fw-semibold">—</div>
              {/* TODO: Requires GET /api/users/me → dob */}
            </div>

            <div className="col-md-6">
              <div className="text-muted-custom small">Address</div>
              <div className="fw-semibold">—</div>
              {/* TODO: Requires GET /api/users/me → address fields */}
            </div>
          </div>
        </div>

        {/* ================= ACCOUNT STATUS ================= */}
        <div className="card card-soft p-4">
          <div className="d-flex justify-content-between align-items-center">
            <div>
              <div className="text-muted-custom small">Account Status</div>
              <div className="fw-semibold">{accountStatus}</div>
            </div>

            <span
              className={`badge px-3 py-2 ${
                accountStatus === "ACTIVE"
                  ? "bg-success"
                  : "bg-warning text-dark"
              }`}
            >
              {accountStatus}
              {/* Dynamic: derived from GET /api/accounts/status */}
            </span>
          </div>

          {accountStatus !== "ACTIVE" && (
            <div className="text-muted-custom small mt-3">
              Some banking features will remain unavailable until your account
              is activated.
            </div>
          )}
        </div>
      </div>
    </div>
  );
}

export default Profile;
