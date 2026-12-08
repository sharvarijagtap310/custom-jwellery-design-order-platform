
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function DesignerRequests() {
  const navigate = useNavigate();

  const [requests, setRequests] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const designerId = localStorage.getItem("userId");

  useEffect(() => {
    const token = localStorage.getItem("token");
    const role = localStorage.getItem("role");

    if (!token || role !== "DESIGNER") {
      navigate("/");
      return;
    }

    const fetchRequests = async () => {
      try {
        setLoading(true);
        setError("");

        const response = await API.get(
          `/designer-requests/${designerId}`
        );

        setRequests(Array.isArray(response.data) ? response.data : []);
      } catch (err) {
        console.error("Designer requests error:", err);

        setError(
          err.response?.data?.message ||
          err.response?.data?.error ||
          "Unable to load assigned requests."
        );
      } finally {
        setLoading(false);
      }
    };

    if (designerId) {
      fetchRequests();
    } else {
      setError("Designer ID not found. Please log in again.");
      setLoading(false);
    }
  }, [designerId, navigate]);

  return (
    <div className="page-container" style={containerStyle}>
      <h1>My Assigned Design Requests</h1>

      <p>View the jewellery design requests assigned to you.</p>

      <button
        onClick={() => navigate("/designer-dashboard")}
        style={buttonStyle}
      >
        Back to Designer Dashboard
      </button>

      {loading && <p>Loading assigned requests...</p>}

      {error && (
        <p style={{ color: "red", marginTop: "20px" }}>
          {error}
        </p>
      )}

      {!loading && !error && requests.length === 0 && (
        <p>No design requests have been assigned to you yet.</p>
      )}

      <div>
        {requests.map((request) => (
          <div key={request.assignmentId} style={cardStyle}>
            <h2>{request.jewelleryType || "Custom Jewellery Request"}</h2>

            <p><strong>Request ID:</strong> {request.designRequestId}</p>
            <p><strong>Customer:</strong> {request.customerName || "N/A"}</p>
            <p><strong>Category:</strong> {request.categoryName || "N/A"}</p>
            <p><strong>Gold Type:</strong> {request.goldType || "N/A"}</p>
            <p><strong>Purity:</strong> {request.purity || "N/A"}</p>
            <p><strong>Size:</strong> {request.size || "N/A"}</p>
            <p>
              <strong>Approximate Weight:</strong>{" "}
              {request.approximateWeight || "N/A"}
            </p>
            <p>
              <strong>Gemstone Details:</strong>{" "}
              {request.gemstoneDetails || "None"}
            </p>
            <p>
              <strong>Additional Instructions:</strong>{" "}
              {request.additionalDetails || "None"}
            </p>
            <p>
              <strong>Assignment Status:</strong>{" "}
              {request.assignmentStatus || "ASSIGNED"}
            </p>
            <p>
              <strong>Assignment Notes:</strong>{" "}
              {request.assignmentNotes || "No notes"}
            </p>
          </div>
        ))}
      </div>
    </div>
  );
}

const containerStyle = {
  maxWidth: "850px",
  margin: "30px auto",
  padding: "25px",
};

const cardStyle = {
  background: "#fff",
  padding: "22px",
  marginTop: "20px",
  borderRadius: "12px",
  boxShadow: "0 4px 15px rgba(0,0,0,0.08)",
  borderLeft: "5px solid #8b672f",
};

const buttonStyle = {
  background: "#8b672f",
  color: "#fff",
  border: "none",
  padding: "12px 20px",
  borderRadius: "6px",
  cursor: "pointer",
};

export default DesignerRequests;