
import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function AdminDesigners() {
  const navigate = useNavigate();

  const [formData, setFormData] = useState({
    fullName: "",
    email: "",
    phone: "",
    password: ""
  });

  const [designers, setDesigners] = useState([]);
  const [message, setMessage] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);
  const [listLoading, setListLoading] = useState(true);

  const fetchDesigners = async () => {
    setListLoading(true);
    setError("");

    try {
      const token = localStorage.getItem("token");

      const response = await API.get("/admin/designers", {
        headers: {
          Authorization: `Bearer ${token}`
        }
      });

      setDesigners(response.data);
    } catch (err) {
      setError(
        err.response?.data?.message ||
        "Unable to load designers."
      );
    } finally {
      setListLoading(false);
    }
  };

  useEffect(() => {
    fetchDesigners();
  }, []);

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setMessage("");
    setError("");
    setLoading(true);

    try {
      const token = localStorage.getItem("token");

      const response = await API.post(
        "/admin/designers",
        formData,
        {
          headers: {
            Authorization: `Bearer ${token}`
          }
        }
      );

      setMessage(response.data.message);

      setFormData({
        fullName: "",
        email: "",
        phone: "",
        password: ""
      });

      await fetchDesigners();

    } catch (err) {
      setError(
        err.response?.data?.message ||
        "Unable to create Designer account."
      );
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="dashboard-container">

      <header className="dashboard-header">
        <h2>Manage Designers</h2>

        <button onClick={() => navigate("/admin-dashboard")}>
          Back to Dashboard
        </button>
      </header>

      <main className="dashboard-content">

        <h1>Create Designer Account</h1>
        <p>Add a new jewellery designer to your platform.</p>

        <div className="auth-container">
          <h1>Designer Registration</h1>
          <p>Enter the designer's details below.</p>

          <form onSubmit={handleSubmit}>

            <input
              type="text"
              name="fullName"
              placeholder="Full Name"
              value={formData.fullName}
              onChange={handleChange}
              required
            />

            <input
              type="email"
              name="email"
              placeholder="Email Address"
              value={formData.email}
              onChange={handleChange}
              required
            />

            <input
              type="tel"
              name="phone"
              placeholder="Phone Number"
              value={formData.phone}
              onChange={handleChange}
            />

            <input
              type="password"
              name="password"
              placeholder="Set Password (minimum 8 characters)"
              value={formData.password}
              onChange={handleChange}
              minLength={8}
              required
            />

            <button type="submit" disabled={loading}>
              {loading ? "Creating..." : "Create Designer"}
            </button>

          </form>

          {message && (
            <p style={{ color: "green", marginTop: "18px" }}>
              {message}
            </p>
          )}

          {error && (
            <p style={{ color: "red", marginTop: "18px" }}>
              {error}
            </p>
          )}
        </div>

        {/* DESIGNERS LIST */}

        <h2 className="section-heading">
          All Jewellery Designers
        </h2>

        <div className="dashboard-stats">

          <h3>Total Designers: {designers.length}</h3>

          {listLoading ? (
            <p>Loading designers...</p>
          ) : designers.length === 0 ? (
            <p>No designers found.</p>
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
                  {designers.map((designer) => (
                    <tr key={designer.id}>
                      <td style={cellStyle}>{designer.id}</td>
                      <td style={cellStyle}>{designer.fullName}</td>
                      <td style={cellStyle}>{designer.email}</td>
                      <td style={cellStyle}>
                        {designer.phone || "Not provided"}
                      </td>
                      <td style={cellStyle}>{designer.role}</td>
                    </tr>
                  ))}
                </tbody>

              </table>

            </div>
          )}

          <button
            onClick={fetchDesigners}
            disabled={listLoading}
            style={{ marginTop: "20px" }}
          >
            Refresh List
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

export default AdminDesigners;
