import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { fetchUserStatus } from "../services/accountApi";

/**
 * HARD GUARD: ACTIVE ACCOUNT REQUIRED
 *
 * Enforces backend-driven account state.
 * Navbar hiding links is NOT sufficient.
 *
 * Redirects to /dashboard if account is not ACTIVE.
 */
function RequireActiveAccount({ children }) {
  const navigate = useNavigate();
  const [loading, setLoading] = useState(true);

  useEffect(() => {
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
        <div className="container py-5 text-center">
          Checking account status...
        </div>
      </div>
    );
  }

  return children;
}

export default RequireActiveAccount;
