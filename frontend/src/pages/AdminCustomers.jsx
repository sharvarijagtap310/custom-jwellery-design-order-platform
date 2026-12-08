
import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function AdminCustomers() {
  const navigate = useNavigate();

  const [customers, setCustomers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const fetchCustomers = async () => {
    setLoading(true);
    setError("");

    try {
      const token = localStorage.getItem("token");

      const response = await API.get("/admin/customers", {
        headers: {
          Authorization: `Bearer ${token}`
        }
      });

      setCustomers(response.data);
    } catch (err) {
      setError(
        err.response?.data?.message ||
        "Unable to load customers."
      );
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchCustomers();
  }, []);

  return (
    <div className="dashboard-container">

      <header className="dashboard-header">
        <h2>Manage Customers</h2>

        <button onClick={() => navigate("/admin-dashboard")}>
          Back to Dashboard
        </button>
      </header>

      <main className="dashboard-content">

        <h1>Registered Customers</h1>
        <p>View and manage customers registered on your platform.</p>

        <div className="dashboard-stats">
          <h3>Total Customers: {customers.length}</h3>
        </div>

        {error && (
          <p style={{ color: "red", marginBottom: "20px" }}>
            {error}
          </p>
        )}

        <div className="dashboard-stats">

          {loading ? (
            <p>Loading customers...</p>
          ) : customers.length === 0 ? (
            <p>No customers found.</p>
          ) : (

            <div style={{ overflowX: "auto" }}>

              <table style={{
                width: "100%",
                borderCollapse: "collapse",
                textAlign: "left"
              }}>

                <thead>
                  <tr>
                    <th style={cellStyle}>ID</th>
                    <th style={cellStyle}>Full Name</th>
                    <th style={cellStyle}>Email</th>
                    <th style={cellStyle}>Phone</th>
                    <th style={cellStyle}>Role</th>
                  </tr>
                </thead>

                <tbody>
                  {customers.map((customer) => (
                    <tr key={customer.id}>
                      <td style={cellStyle}>{customer.id}</td>
                      <td style={cellStyle}>{customer.fullName}</td>
                      <td style={cellStyle}>{customer.email}</td>
                      <td style={cellStyle}>
                        {customer.phone || "Not provided"}
                      </td>
                      <td style={cellStyle}>{customer.role}</td>
                    </tr>
                  ))}
                </tbody>

              </table>

            </div>
          )}

          <button
            onClick={fetchCustomers}
            disabled={loading}
            style={{ marginTop: "20px" }}
          >
            Refresh Customers
          </button>

        </div>

      </main>
    </div>
  );
}

const cellStyle = {
  padding: "14px",
  borderBottom: "1px solid #eadfcf"
};

export default AdminCustomers;
