import { Link } from "react-router-dom";

function Unauthorized() {
  return (
    <div className="page">
      <div className="container text-center mt-5">
        <h3 className="fw-semibold mb-2">Unauthorized</h3>
        <p className="text-muted-custom mb-4">
          You don’t have permission to access this page.
        </p>
        <Link to="/login" className="btn btn-primary">
          Go to Login
        </Link>
      </div>
    </div>
  );
}

export default Unauthorized;
