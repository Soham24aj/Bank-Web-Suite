const PrivacyPolicy = () => {
  return (
    <div className="container my-5">
      <div className="card shadow-sm border-0">
        <div className="card-body px-4 px-md-5 py-4">
          <h1 className="fs-3 fw-semibold mb-4">Privacy Policy</h1>

          <p className="fs-6 lh-lg text-muted">
            This Privacy Policy explains how our Bank Management System
            collects, uses, and protects your personal information.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">Information We Collect</h2>
          <p className="fs-6 lh-lg text-muted">
            We may collect personal details such as name, email, account
            information, and transaction data for providing banking services.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">How We Use Information</h2>
          <p className="fs-6 lh-lg text-muted">
            Information is used strictly for account management, security, and
            service improvement.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">Data Security</h2>
          <p className="fs-6 lh-lg text-muted">
            We apply standard security practices to protect user data from
            unauthorized access.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">Third-Party Sharing</h2>
          <p className="fs-6 lh-lg text-muted">
            Personal data is never sold or shared except when legally required.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">Policy Updates</h2>
          <p className="fs-6 lh-lg text-muted mb-0">
            This policy may be updated periodically. Continued usage indicates
            acceptance of changes.
          </p>
        </div>
      </div>
    </div>
  );
};

export default PrivacyPolicy;
