function KYCApproval() {
  const kycRequests = [
    {
      id: 1,
      name: "Rahul Sharma",
      email: "rahul@example.com",
      document: "Aadhaar",
      status: "PENDING",
    },
    {
      id: 2,
      name: "Sneha Patil",
      email: "sneha@example.com",
      document: "PAN",
      status: "PENDING",
    },
  ];

  return (
    <div className="page">
      <div className="container">
        {/* PAGE TITLE */}
        <h2 className="fw-semibold mb-4">KYC Approval</h2>

        {/* KYC TABLE CARD */}
        <div className="card card-bank p-4">
          <table className="table align-middle mb-0">
            <thead className="table-light">
              <tr>
                <th>Name</th>
                <th>Email</th>
                <th>Document</th>
                <th>Status</th>
                <th className="text-end">Action</th>
              </tr>
            </thead>

            <tbody>
              {kycRequests.map((req) => (
                <tr key={req.id}>
                  <td className="fw-medium">{req.name}</td>
                  <td>{req.email}</td>
                  <td>{req.document}</td>
                  <td>
                    <span className="badge bg-warning text-dark">
                      {req.status}
                    </span>
                  </td>
                  <td className="text-end">
                    <button className="btn btn-success btn-sm me-2">
                      Approve
                    </button>
                    <button className="btn btn-outline-danger btn-sm">
                      Reject
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}

export default KYCApproval;
