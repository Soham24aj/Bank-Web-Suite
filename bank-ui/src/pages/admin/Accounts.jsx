function Accounts() {
  const accounts = [
    {
      id: 1,
      name: "Amaan Shaikh",
      accountNumber: "1234567890",
      type: "Savings",
      status: "ACTIVE",
    },
    {
      id: 2,
      name: "Rahul Sharma",
      accountNumber: "9876543210",
      type: "Current",
      status: "PENDING",
    },
    {
      id: 3,
      name: "Sneha Patil",
      accountNumber: "4567891230",
      type: "Savings",
      status: "FROZEN",
    },
  ];

  return (
    <div className="page">
      <div className="container">
        {/* PAGE TITLE */}
        <h2 className="fw-semibold mb-4">Accounts</h2>

        {/* ACCOUNTS TABLE CARD */}
        <div className="card card-bank p-4">
          <table className="table align-middle mb-0">
            <thead className="table-light">
              <tr>
                <th>Customer</th>
                <th>Account Number</th>
                <th>Type</th>
                <th>Status</th>
                <th className="text-end">Action</th>
              </tr>
            </thead>

            <tbody>
              {accounts.map((acc) => (
                <tr key={acc.id}>
                  <td className="fw-medium">{acc.name}</td>
                  <td>{acc.accountNumber}</td>
                  <td>{acc.type}</td>
                  <td>
                    {acc.status === "ACTIVE" && (
                      <span className="badge bg-success">ACTIVE</span>
                    )}
                    {acc.status === "PENDING" && (
                      <span className="badge bg-warning text-dark">
                        PENDING
                      </span>
                    )}
                    {acc.status === "FROZEN" && (
                      <span className="badge bg-danger">FROZEN</span>
                    )}
                  </td>

                  <td className="text-end">
                    {acc.status === "PENDING" && (
                      <button className="btn btn-success btn-sm">
                        Approve
                      </button>
                    )}

                    {acc.status === "ACTIVE" && (
                      <button className="btn btn-outline-danger btn-sm">
                        Freeze
                      </button>
                    )}

                    {acc.status === "FROZEN" && (
                      <span className="text-muted-custom small">No action</span>
                    )}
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

export default Accounts;
