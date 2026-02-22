function AdminDashboard() {
  const stats = [
    { label: "Total Users", value: 124 },
    { label: "Pending KYC", value: 8 },
    { label: "Active Accounts", value: 96 },
    { label: "Frozen Accounts", value: 3 },
  ];

  const pendingKyc = [
    { id: 1, name: "Rahul Sharma", document: "Aadhaar" },
    { id: 2, name: "Sneha Patil", document: "PAN" },
  ];

  return (
    <div className="page">
      <div className="container">
        {/* PAGE TITLE */}
        <h2 className="fw-semibold mb-4">Admin Dashboard</h2>

        {/* ================= STATS ================= */}
        <div className="row mb-5">
          {stats.map((stat, index) => (
            <div className="col-md-3" key={index}>
              <div className="card card-soft p-4 text-center">
                <div className="text-muted-custom small mb-1">{stat.label}</div>
                <div className="fs-4 fw-bold">{stat.value}</div>
              </div>
            </div>
          ))}
        </div>

        {/* ================= PENDING ACTIONS ================= */}
        <div className="row">
          {/* PENDING KYC */}
          <div className="col-md-6 mb-4">
            <div className="card card-bank p-4">
              <h5 className="fw-semibold mb-3">Pending KYC Requests</h5>

              {pendingKyc.length === 0 ? (
                <div className="text-muted-custom">No pending KYC requests</div>
              ) : (
                pendingKyc.map((req) => (
                  <div
                    key={req.id}
                    className="d-flex justify-content-between align-items-center py-2 border-bottom"
                  >
                    <div>
                      <div className="fw-medium">{req.name}</div>
                      <div className="text-muted-custom small">
                        {req.document}
                      </div>
                    </div>

                    <button className="btn btn-sm btn-primary">Review</button>
                  </div>
                ))
              )}
            </div>
          </div>

          {/* QUICK LINKS */}
          <div className="col-md-6 mb-4">
            <div className="card card-bank p-4">
              <h5 className="fw-semibold mb-3">Quick Actions</h5>

              <div className="d-grid gap-3">
                <button className="btn btn-outline-primary">Go to Users</button>
                <button className="btn btn-outline-primary">
                  Review KYC Requests
                </button>
                <button className="btn btn-outline-primary">
                  Manage Accounts
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

export default AdminDashboard;
