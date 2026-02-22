import { Navigate } from "react-router-dom";
import { getRole } from "../services/auth";

function RoleRoute({ role, children }) {
  if (getRole() !== role) {
    return <Navigate to="/unauthorized" replace />;
  }

  return children;
}

export default RoleRoute;
