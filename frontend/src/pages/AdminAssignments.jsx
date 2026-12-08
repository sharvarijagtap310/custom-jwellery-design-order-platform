
import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function AdminAssignments() {
  const navigate = useNavigate();

  const [requests, setRequests] = useState([]);
  const [designers, setDesigners] = useState([]);
  const [assignments, setAssignments] = useState([]);

  const [formData, setFormData] = useState({
    designRequestId: "",
    designerId: "",
    notes: ""
  });

  const [message, setMessage] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  const token = localStorage.getItem("token");
  const headers = { Authorization: `Bearer ${token}` };

  const fetchData = async () => {
    try {
      setError("");

      const [requestResponse, designerResponse, assignmentResponse] =
        await Promise.all([
          API.get("/design-requests", { headers }),
          API.get("/admin/designers", { headers }),
          API.get("/designer-assignments", { headers })
        ]);

      setRequests(Array.isArray(requestResponse.data)
        ? requestResponse.data : []);

      setDesigners(Array.isArray(designerResponse.data)
        ? designerResponse.data : []);

      setAssignments(Array.isArray(assignmentResponse.data)
        ? assignmentResponse.data : []);

    } catch (err) {
      setError(
        err.response?.data?.message ||
        (typeof err.response?.data === "string"
          ? err.response.data
          : "Unable to load assignment information.")
      );
    }
  };

  useEffect(() => {
    fetchData();
  }, []);

  const assignedRequestIds = assignments.map((assignment) =>
    Number(
      assignment.designRequest?.id ??
      assignment.designRequestId
    )
  );

  const unassignedRequests = requests.filter(
    (request) => !assignedRequestIds.includes(Number(request.id))
  );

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
      const response = await API.post(
        "/designer-assignments",
        {
          designRequestId: Number(formData.designRequestId),
          designerId: Number(formData.designerId),
          notes: formData.notes
        },
        { headers }
      );

      setMessage(
        typeof response.data === "string"
          ? response.data
          : response.data.message || "Designer assigned successfully!"
      );

      setFormData({
        designRequestId: "",
        designerId: "",
        notes: ""
      });

      await fetchData();

    } catch (err) {
      const data = err.response?.data;

      setError(
        typeof data === "string"
          ? data
          : data?.message || "Assignment failed. Please check the selected request and designer."
      );
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="dashboard-container">
      <header className="dashboard-header">
        <h2>Assign Designers</h2>
        <button onClick={() => navigate("/admin-dashboard")}>
          Back to Dashboard
        </button>
      </header>

      <main className="dashboard-content">
        <h1>Designer Assignment</h1>
        <p>Assign jewellery designers to customer design requests.</p>

        <div className="auth-container">
          <h1>New Assignment</h1>

          <p>
            Available requests: {unassignedRequests.length}
          </p>

          <form onSubmit={handleSubmit}>
            <select
              name="designRequestId"
              value={formData.designRequestId}
              onChange={handleChange}
              required
              style={selectStyle}
            >
              <option value="">Select Design Request</option>

              {unassignedRequests.map((request) => (
                <option key={request.id} value={request.id}>
                  Request #{request.id} - {request.jewelleryType || "Custom Design"}
                </option>
              ))}
            </select>

            <select
              name="designerId"
              value={formData.designerId}
              onChange={handleChange}
              required
              style={selectStyle}
            >
              <option value="">Select Designer</option>

              {designers.map((designer) => (
                <option key={designer.id} value={designer.id}>
                  {designer.fullName} ({designer.email})
                </option>
              ))}
            </select>

            <textarea
              name="notes"
              placeholder="Assignment Notes (Optional)"
              value={formData.notes}
              onChange={handleChange}
              rows="4"
              style={selectStyle}
            />

            <button type="submit" disabled={loading}>
              {loading ? "Assigning..." : "Assign Designer"}
            </button>
          </form>

          {message && (
            <p style={{ color: "green", marginTop: "15px" }}>
              {message}
            </p>
          )}

          {error && (
            <p style={{ color: "red", marginTop: "15px" }}>
              {error}
            </p>
          )}
        </div>

        <h2 className="section-heading">Existing Assignments</h2>

        <div className="dashboard-stats">
          <h3>Total Assignments: {assignments.length}</h3>

          {assignments.length === 0 ? (
            <p>No assignments found.</p>
          ) : (
            <div style={{ overflowX: "auto" }}>
              <table style={tableStyle}>
                <thead>
                  <tr>
                    <th style={cellStyle}>Assignment ID</th>
                    <th style={cellStyle}>Request ID</th>
                    <th style={cellStyle}>Designer</th>
                    <th style={cellStyle}>Status</th>
                    <th style={cellStyle}>Notes</th>
                  </tr>
                </thead>

                <tbody>
                  {assignments.map((assignment) => (
                    <tr key={assignment.id}>
                      <td style={cellStyle}>{assignment.id}</td>
                      <td style={cellStyle}>
                        {assignment.designRequest?.id || "-"}
                      </td>
                      <td style={cellStyle}>
                        {assignment.designer?.fullName || "-"}
                      </td>
                      <td style={cellStyle}>
                        {assignment.status || "ASSIGNED"}
                      </td>
                      <td style={cellStyle}>
                        {assignment.notes || "-"}
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}

          <button onClick={fetchData} style={{ marginTop: "20px" }}>
            Refresh Assignments
          </button>
        </div>
      </main>
    </div>
  );
}

const selectStyle = {
  width: "100%",
  padding: "14px",
  border: "1px solid #ded2c1",
  borderRadius: "6px",
  background: "#fffefa",
  fontSize: "14px",
  fontFamily: "inherit"
};

const tableStyle = {
  width: "100%",
  borderCollapse: "collapse",
  textAlign: "left"
};

const cellStyle = {
  padding: "14px",
  borderBottom: "1px solid #eadfcf",
  whiteSpace: "nowrap"
};

export default AdminAssignments;
