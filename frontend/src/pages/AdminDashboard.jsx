
import { useEffect } from "react";
import { useNavigate } from "react-router-dom";

function AdminDashboard() {
  const navigate = useNavigate();

  const adminName = localStorage.getItem("fullName") || "Administrator";

  useEffect(() => {
    const token = localStorage.getItem("token");
    const role = localStorage.getItem("role");

    if (!token || role !== "ADMIN") {
      navigate("/");
    }
  }, [navigate]);

  const logout = () => {
    localStorage.clear();
    navigate("/");
  };

  return (
    <div className="dashboard-container">
      <header className="dashboard-header">
        <h2>Admin Panel</h2>
        <button onClick={logout}>Logout</button>
      </header>

      <main className="dashboard-content">
        <h1>Welcome, {adminName}!</h1>
        <p>Manage your custom jewellery platform from here.</p>

        <div className="dashboard-menu">
          <button onClick={() => navigate("/admin-customers")}>
            Manage Customers
          </button>

          <button onClick={() => navigate("/admin-designers")}>
            Manage Designers
          </button>

          <button onClick={() => navigate("/admin-categories")}>
            Manage Categories
          </button>

          <button onClick={() => navigate("/admin-requests")}>
            Design Requests
          </button>

          <button onClick={() => navigate("/admin-assignments")}>
            Assign Designers
          </button>

          <button onClick={() => navigate("/admin-quotations")}>
            Manage Quotations
          </button>

          <button onClick={() => navigate("/admin-orders")}>
            Manage Orders
          </button>

          <button onClick={() => navigate("/admin-payments")}>
            Manage Payments
          </button>

          <button onClick={() => navigate("/admin-production")}>
            Production Tracking
          </button>
        </div>
      </main>
    </div>
  );
}

export default AdminDashboard;
