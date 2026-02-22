import { Link, useNavigate } from "react-router-dom";
import { useEffect, useState } from "react";
import { isAuthenticated, getRole, clearAuth } from "../services/auth";
import { fetchUserStatus } from "../services/accountApi";

/**
 * IMPORTANT:
 *
 * Navbar visibility is NOT a security mechanism.
 * All sensitive pages enforce their own guards.
 */

function Navbar() {
  const navigate = useNavigate();
  const loggedIn = isAuthenticated();
  const role = getRole();

  // user status state
  const [status, setStatus] = useState({
    kycStatus: null,
    accountStatus: null,
  });

  useEffect(() => {
    if (loggedIn && role === "USER") {
      fetchUserStatus()
        .then(setStatus)
        .catch(() => {
          setStatus({ kycStatus: null, accountStatus: null });
        });
    }
  }, [loggedIn, role]);

  const handleLogout = () => {
    clearAuth();
    navigate("/login");
  };

  // badge resolver
  const renderStatusBadge = () => {
    if (!loggedIn || role !== "USER") return null;

    // KYC not completed → go to KYC
    if (status.kycStatus !== "VERIFIED") {
      return (
        <Link
          to="/kyc"
          className="badge bg-warning text-dark text-decoration-none"
          title="Complete KYC"
          style={{ cursor: "pointer" }}
        >
          KYC Pending
        </Link>
      );
    }

    // KYC done but account not active → go to Open Account
    if (status.accountStatus !== "ACTIVE") {
      return (
        <Link
          to="/open-account"
          className="badge bg-info text-dark text-decoration-none"
          title="Open Account"
          style={{ cursor: "pointer" }}
        >
          Account Pending
        </Link>
      );
    }

    return <span className="badge bg-success">Account Active</span>;
  };

  return (
    <nav className="navbar navbar-expand-lg bg-light border-bottom shadow-sm py-2">
      <div className="container">
        {/* BRAND */}
        <Link
          className="navbar-brand d-flex align-items-center gap-2 fw-semibold"
          to="/"
        >
          <span
            className="d-inline-flex align-items-center justify-content-center rounded-circle bg-primary text-white"
            style={{ width: "36px", height: "36px" }}
          >
            🏦
          </span>
          <span className="fs-5">BankMS</span>
        </Link>

        <div className="collapse navbar-collapse show">
          <ul className="navbar-nav ms-auto align-items-center gap-2">
            {/* USER NAV */}
            {loggedIn && role === "USER" && (
              <>
                <li className="nav-item">
                  <Link className="nav-link fw-medium" to="/dashboard">
                    Dashboard
                  </Link>
                </li>
                <li className="nav-item">
                  <Link className="nav-link fw-medium" to="/transactions">
                    Transactions
                  </Link>
                </li>
                <li className="nav-item">
                  <Link className="nav-link fw-medium" to="/transfer">
                    Transfer
                  </Link>
                </li>
                <li className="nav-item">
                  <Link className="nav-link fw-medium" to="/loans">
                    Loans
                  </Link>
                </li>
              </>
            )}

            {/* ADMIN NAV */}
            {loggedIn && role === "ADMIN" && (
              <>
                <li className="nav-item">
                  <Link className="nav-link fw-medium" to="/admin/dashboard">
                    Dashboard
                  </Link>
                </li>
                <li className="nav-item">
                  <Link className="nav-link fw-medium" to="/admin/users">
                    Users
                  </Link>
                </li>
                <li className="nav-item">
                  <Link className="nav-link fw-medium" to="/admin/kyc-approval">
                    KYC
                  </Link>
                </li>
                <li className="nav-item">
                  <Link className="nav-link fw-medium" to="/admin/accounts">
                    Accounts
                  </Link>
                </li>
              </>
            )}

            {/* STATUS BADGE */}
            <li className="nav-item ms-2">{renderStatusBadge()}</li>

            {/* AUTH ACTIONS */}
            {!loggedIn ? (
              <>
                <li className="nav-item">
                  <Link className="nav-link fw-medium" to="/login">
                    Login
                  </Link>
                </li>
                <li className="nav-item">
                  <Link
                    className="btn btn-outline-primary btn-sm px-3"
                    to="/register"
                  >
                    Register
                  </Link>
                </li>
              </>
            ) : (
              <li className="nav-item ms-2">
                <button
                  className="btn btn-outline-danger btn-sm px-3"
                  onClick={handleLogout}
                >
                  Logout
                </button>
              </li>
            )}
          </ul>
        </div>
      </div>
    </nav>
  );
}

export default Navbar;
