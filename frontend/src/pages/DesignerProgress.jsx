
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function DesignerProgress() {
  const navigate = useNavigate();

  const [assignments, setAssignments] = useState([]);
  const [message, setMessage] = useState("");
  const [loading, setLoading] = useState(true);

  const token = localStorage.getItem("token");
  const designerId = localStorage.getItem("userId");

  const fetchAssignments = async () => {
    try {
      const response = await API.get(
        `/designer-requests/${designerId}`,
        { headers: { Authorization: `Bearer ${token}` } }
      );

      setAssignments(response.data);
    } catch (error) {
      setMessage(
        error.response?.data?.message || "Unable to load assigned work."
      );
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchAssignments();
  }, []);

  const updateProgress = async (assignmentId, status) => {
    try {
      await API.patch(
        `/designer-assignments/${assignmentId}/progress`,
        { status },
        { headers: { Authorization: `Bearer ${token}` } }
      );

      setMessage("Progress updated successfully!");
      fetchAssignments();
    } catch (error) {
      setMessage(
        error.response?.data?.message || "Unable to update progress."
      );
    }
  };

  if (loading) return <h2>Loading assigned work...</h2>;

  return (
    <div className="dashboard-content">
      <button onClick={() => navigate("/designer-dashboard")}>
        Back to Dashboard
      </button>

      <h1>Designer Progress Tracking</h1>
      <p>View your assigned work and update its progress.</p>

      {message && <p>{message}</p>}

      {assignments.length === 0 ? (
        <p>No assigned work found.</p>
      ) : (
        assignments.map((item) => (
          <div className="dashboard-stats" key={item.assignmentId}>
            <h2>Request #{item.designRequestId}</h2>
            <p><strong>Customer:</strong> {item.customerName}</p>
            <p><strong>Jewellery:</strong> {item.jewelleryType}</p>
            <p><strong>Category:</strong> {item.categoryName}</p>
            <p><strong>Gold Type:</strong> {item.goldType}</p>
            <p><strong>Purity:</strong> {item.purity}</p>
            <p><strong>Current Progress:</strong> {item.assignmentStatus}</p>

            <label>Update Progress:</label>
            <select
              value={item.assignmentStatus || "ASSIGNED"}
              onChange={(e) =>
                updateProgress(item.assignmentId, e.target.value)
              }
            >
              <option value="ASSIGNED">Assigned</option>
              <option value="DESIGNING">Designing</option>
              <option value="DESIGN_READY">Design Ready</option>
              <option value="COMPLETED">Completed</option>
            </select>
          </div>
        ))
      )}
    </div>
  );
}

export default DesignerProgress;
