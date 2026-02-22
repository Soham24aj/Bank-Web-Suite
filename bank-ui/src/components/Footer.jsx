import { Link } from "react-router-dom";

function Footer() {
  return (
    <footer style={{ backgroundColor: "#0056d7", color: "#dbe6f2" }}>
      <div className="container py-4 text-center">
        <div className="fw-semibold mb-2">
          © 2026 Bank Suite Bank. All rights reserved.
        </div>

        <div className="mb-2">
          <Link to="/privacy" className="mx-2 text-decoration-none text-light">
            Privacy Policy
          </Link>
          |
          <Link to="/terms" className="mx-2 text-decoration-none text-light">
            Terms & Conditions
          </Link>
          |
          <Link to="/security" className="mx-2 text-decoration-none text-light">
            Security Policy
          </Link>
          |
          <Link to="/location" className="mx-2 text-decoration-none text-light">
            Pune , Maharashtra
          </Link>
        </div>

        <div style={{ fontSize: "14px", color: "#b8cbe0" }}>
          <Link to="/support" className="text-decoration-none text-light">
            Customer Support: support@banksuite.com
          </Link>
        </div>
      </div>
    </footer>
  );
}

export default Footer;
