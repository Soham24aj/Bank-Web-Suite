const Support = () => {
  const supportEmail = "support@bankms.com";
  const subject = encodeURIComponent(
    "Support Request - Bank Management System",
  );
  const body = encodeURIComponent(
    "Hello Support Team,\n\n" +
      "I need assistance with the following issue:\n\n" +
      "Issue Description:\n" +
      "\n\n" +
      "Regards,\n" +
      "Name:\n" +
      "Registered Email:\n",
  );

  return (
    <div className="container my-5">
      <div className="card shadow-sm border-0">
        <div className="card-body px-4 px-md-5 py-4">
          <h1 className="fs-3 fw-semibold mb-4">Support</h1>

          <p className="fs-6 lh-lg text-muted mb-4">
            If you need help with your account or services, please contact our
            support team via email. Our representatives will respond during
            working hours.
          </p>

          {/* Help Topics */}
          <h2 className="fs-5 fw-semibold mb-3">Common Support Topics</h2>

          <ul className="text-muted mb-4">
            <li>Account & profile issues</li>
            <li>Transaction or payment problems</li>
            <li>Login & security concerns</li>
            <li>Loans, cards, and services</li>
          </ul>

          {/* Contact Info */}
          <h2 className="fs-5 fw-semibold mb-3">Contact Support</h2>

          <p className="fs-6 lh-lg text-muted">
            📧 Email: <strong>{supportEmail}</strong>
            <br />
            🕒 Working Hours: Mon – Fri, 9:00 AM – 6:00 PM
          </p>

          <a
            href="https://mail.google.com/mail/?view=cm&fs=1&to=support@bankms.com&su=Support%20Request%20-%20Bank%20Management%20System"
            target="_blank"
            rel="noopener noreferrer"
            className="btn btn-primary mt-3"
          >
            Contact Support via Gmail
          </a>
        </div>
      </div>
    </div>
  );
};

export default Support;
