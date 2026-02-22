const SecurityPolicy = () => {
  return (
    <div className="container my-5">
      <div className="card shadow-sm border-0">
        <div className="card-body px-4 px-md-5 py-4">
          <h1 className="fs-3 fw-semibold mb-4">Security Policy</h1>

          <p className="fs-6 lh-lg text-muted">
            This Security Policy outlines the measures implemented to protect
            user data, system integrity, and financial information within the
            Bank Management System.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">Data Protection</h2>
          <p className="fs-6 lh-lg text-muted">
            All sensitive data is protected using industry-standard security
            practices, including encryption and secure storage mechanisms.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">Access Control</h2>
          <p className="fs-6 lh-lg text-muted">
            Access to system resources is restricted based on user roles and
            permissions. Unauthorized access attempts are monitored and logged.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">
            Authentication & Authorization
          </h2>
          <p className="fs-6 lh-lg text-muted">
            Strong authentication mechanisms are enforced to ensure that only
            authorized users can access their accounts and perform operations.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">System Monitoring</h2>
          <p className="fs-6 lh-lg text-muted">
            Continuous monitoring is performed to detect suspicious activities,
            vulnerabilities, and potential security threats.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">Policy Updates</h2>
          <p className="fs-6 lh-lg text-muted mb-0">
            This security policy may be updated periodically to address emerging
            threats and regulatory requirements.
          </p>
        </div>
      </div>
    </div>
  );
};

export default SecurityPolicy;
