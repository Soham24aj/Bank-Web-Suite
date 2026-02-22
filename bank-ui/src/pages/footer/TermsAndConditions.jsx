const TermsAndConditions = () => {
  return (
    <div className="container my-5">
      <div className="card shadow-sm border-0">
        <div className="card-body px-4 px-md-5 py-4">
          <h1 className="fs-3 fw-semibold mb-4">Terms & Conditions</h1>

          <p className="fs-6 lh-lg text-muted">
            These Terms and Conditions govern your use of the Bank Management
            System. By accessing or using this system, you agree to comply with
            these terms.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">User Responsibilities</h2>
          <p className="fs-6 lh-lg text-muted">
            Users are responsible for maintaining the confidentiality of their
            account credentials and for all activities performed under their
            account.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">Account Usage</h2>
          <p className="fs-6 lh-lg text-muted">
            The system must be used only for lawful banking purposes. Any misuse
            or unauthorized access may result in suspension or termination.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">System Availability</h2>
          <p className="fs-6 lh-lg text-muted">
            We strive to ensure uninterrupted service, but we do not guarantee
            continuous availability due to maintenance or technical issues.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">Limitation of Liability</h2>
          <p className="fs-6 lh-lg text-muted">
            The bank shall not be held liable for any indirect or consequential
            losses arising from the use of this system.
          </p>

          <h2 className="fs-5 fw-semibold mt-4">Changes to Terms</h2>
          <p className="fs-6 lh-lg text-muted mb-0">
            These terms may be updated at any time. Continued use of the system
            constitutes acceptance of the revised terms.
          </p>
        </div>
      </div>
    </div>
  );
};

export default TermsAndConditions;
