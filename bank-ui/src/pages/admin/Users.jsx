function Users() {
  const users = [
    {
      id: 1,
      name: "Amaan Shaikh",
      email: "amaan@example.com",
      role: "USER",
      kycStatus: "VERIFIED",
    },
    {
      id: 2,
      name: "Rahul Sharma",
      email: "rahul@example.com",
      role: "USER",
      kycStatus: "PENDING",
    },
    {
      id: 3,
      name: "Admin One",
      email: "admin@bank.com",
      role: "ADMIN",
      kycStatus: "VERIFIED",
    },
  ];

  return (
    <div className="page">
      <div className="container">
        {/* PAGE TITLE */}
        <h2 className="fw-semibold mb-4">Users</h2>

        {/* USERS TABLE CARD */}
        <div className="card card-bank p-4">
          <table className="table align-middle mb-0">
            <thead className="table-light">
              <tr>
                <th>Name</th>
                <th>Email</th>
                <th>Role</th>
                <th>KYC Status</th>
              </tr>
            </thead>

            <tbody>
              {users.map((user) => (
                <tr key={user.id}>
                  <td className="fw-medium">{user.name}</td>
                  <td>{user.email}</td>
                  <td>
                    <span className="badge bg-secondary">{user.role}</span>
                  </td>
                  <td>
                    <span
                      className={`badge ${
                        user.kycStatus === "VERIFIED"
                          ? "bg-success"
                          : "bg-warning text-dark"
                      }`}
                    >
                      {user.kycStatus}
                    </span>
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

export default Users;
