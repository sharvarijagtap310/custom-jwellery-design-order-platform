
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function CustomerDashboard() {
  const navigate = useNavigate();
  const [stats, setStats] = useState(null);
  const [message, setMessage] = useState("Loading dashboard...");

  const name = localStorage.getItem("fullName") || "Customer";
  const customerId = localStorage.getItem("userId");

  useEffect(() => {
    const token = localStorage.getItem("token");
    const role = localStorage.getItem("role");

    if (!token || role !== "CUSTOMER") {
      navigate("/");
      return;
    }

    const fetchDashboard = async () => {
      try {
        const response = await API.get(
          `/customer-dashboard/${customerId}`,
          {
            headers: { Authorization: `Bearer ${token}` },
          }
        );

        setStats(response.data);
        setMessage("");
      } catch (error) {
        console.error("Dashboard error:", error);
        setMessage("Unable to load dashboard information.");
      }
    };

    if (customerId) {
      fetchDashboard();
    } else {
      setMessage("Customer details not found. Please login again.");
    }
  }, [customerId, navigate]);

  const logout = () => {
    localStorage.clear();
    navigate("/");
  };

  return (
    <div className="dashboard-container">
      <header className="dashboard-header">
        <h2>My Account</h2>
        <button onClick={logout}>Logout</button>
      </header>

      <main className="dashboard-content">
        <h1>Welcome, {name}!</h1>
        <p>Manage your custom jewellery journey from here.</p>

        {message && <p>{message}</p>}

        {stats && (
          <div className="dashboard-stats">
            <h3>Your Dashboard Overview</h3>

            <div className="stats-grid">
              <div className="stat-card">
                <span>Design Requests</span>
                <h2>{stats.totalDesignRequests}</h2>
                <p>Your submitted designs</p>
              </div>

              <div className="stat-card">
                <span>My Orders</span>
                <h2>{stats.totalOrders}</h2>
                <p>Your jewellery orders</p>
              </div>

              <div className="stat-card">
                <span>Payments</span>
                <h2>{stats.totalPayments}</h2>
                <p>Your payment records</p>
              </div>
            </div>
          </div>
        )}

        <h2 className="section-heading">Start Your Custom Order</h2>

        <div className="dashboard-menu">
          <button
            onClick={() => navigate("/design-request")}
            style={{
              backgroundColor: "#8b5e3c",
              color: "white",
              fontWeight: "bold",
              padding: "15px 25px",
              border: "none",
              borderRadius: "8px",
              cursor: "pointer",
            }}
          >
            + Place New Order
          </button>

          <button onClick={() => navigate("/categories")}>
            Browse Categories
          </button>

          <button onClick={() => navigate("/my-requests")}>
            My Design Requests
          </button>

          <button onClick={() => navigate("/customer-quotations")}>
            My Quotations
          </button>

          <button onClick={() => navigate("/my-orders")}>
            My Orders
          </button>

          <button onClick={() => navigate("/payment-history")}>
            Payment History
          </button>
        </div>
      </main>
    </div>
  );
}

export default CustomerDashboard;