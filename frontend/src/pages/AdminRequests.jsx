
import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function AdminRequests() {
  const navigate = useNavigate();

  const [requests, setRequests] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const fetchRequests = async () => {
    setLoading(true);
    setError("");

    try {
      const token = localStorage.getItem("token");

      const response = await API.get("/design-requests", {
        headers: {
          Authorization: `Bearer ${token}`
        }
      });

      setRequests(Array.isArray(response.data) ? response.data : []);
    } catch (err) {
      setError(
        err.response?.data?.message ||
        "Unable to load design requests."
      );
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchRequests();
  }, []);

  return (
    <div className="dashboard-container">

      <header className="dashboard-header">
        <h2>Design Requests</h2>

        <button onClick={() => navigate("/admin-dashboard")}>
          Back to Dashboard
        </button>
      </header>

      <main className="dashboard-content">

        <h1>Customer Design Requests</h1>
        <p>View custom jewellery designs submitted by customers.</p>

        <div className="dashboard-stats">
          <h3>Total Requests: {requests.length}</h3>
        </div>

        {error && (
          <p style={{ color: "red", marginBottom: "20px" }}>
            {error}
          </p>
        )}

        <div className="dashboard-stats">

          {loading ? (
            <p>Loading design requests...</p>
          ) : requests.length === 0 ? (
            <p>No design requests found.</p>
          ) : (

            <div style={{ overflowX: "auto" }}>

              <table style={{
                width: "100%",
                borderCollapse: "collapse",
                textAlign: "left"
              }}>

                <thead>
                  <tr>
                    <th style={cellStyle}>Request ID</th>
                    <th style={cellStyle}>Customer</th>
                    <th style={cellStyle}>Category</th>
                    <th style={cellStyle}>Jewellery Type</th>
                    <th style={cellStyle}>Gold Type</th>
                    <th style={cellStyle}>Purity</th>
                    <th style={cellStyle}>Size</th>
                    <th style={cellStyle}>Approx. Weight</th>
                    <th style={cellStyle}>Status</th>
                  </tr>
                </thead>

                <tbody>
                  {requests.map((request) => (
                    <tr key={request.id}>
                      <td style={cellStyle}>{request.id}</td>

                      <td style={cellStyle}>
                        {request.customer?.fullName ||
                         request.customerName ||
                         "Customer"}
                      </td>

                      <td style={cellStyle}>
                        {request.category?.name || "Not specified"}
                      </td>

                      <td style={cellStyle}>
                        {request.jewelleryType || "-"}
                      </td>

                      <td style={cellStyle}>
                        {request.goldType || "-"}
                      </td>

                      <td style={cellStyle}>
                        {request.purity || "-"}
                      </td>

                      <td style={cellStyle}>
                        {request.size || "-"}
                      </td>

                      <td style={cellStyle}>
                        {request.approximateWeight
                          ? `${request.approximateWeight} g`
                          : "-"}
                      </td>

                      <td style={cellStyle}>
                        {request.status || "PENDING"}
                      </td>
                    </tr>
                  ))}
                </tbody>

              </table>

            </div>
          )}

          <button
            onClick={fetchRequests}
            disabled={loading}
            style={{ marginTop: "20px" }}
          >
            Refresh Requests
          </button>

        </div>

      </main>
    </div>
  );
}

const cellStyle = {
  padding: "14px",
  borderBottom: "1px solid #eadfcf",
  whiteSpace: "nowrap"
};

export default AdminRequests;
