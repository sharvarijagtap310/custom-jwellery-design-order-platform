
import { useEffect } from "react";
import { useNavigate } from "react-router-dom";

function DesignerDashboard() {
  const navigate = useNavigate();

  const designerName = localStorage.getItem("fullName") || "Designer";

  useEffect(() => {
    const token = localStorage.getItem("token");
    const role = localStorage.getItem("role");

    if (!token || role !== "DESIGNER") {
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
        <h2>Designer Panel</h2>
        <button onClick={logout}>Logout</button>
      </header>

      <main className="dashboard-content">
        <h1>Welcome, {designerName}!</h1>
        <p>Manage your assigned jewellery design requests.</p>

        <div className="dashboard-menu">
          <button onClick={() => navigate("/designer-requests")}>
            My Assigned Requests
          </button>

          <button onClick={() => navigate("/designer-proposals")}>
            My Design Proposals
          </button>

          <button onClick={() => navigate("/designer-progress")}>
            Update Design Progress
          </button>
        </div>
      </main>
    </div>
  );
}

export default DesignerDashboard;