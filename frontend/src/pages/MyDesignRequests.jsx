
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function MyDesignRequests() {
  const navigate = useNavigate();

  const [requests, setRequests] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const customerId = localStorage.getItem("userId");

  useEffect(() => {
    const role = localStorage.getItem("role");
    const token = localStorage.getItem("token");

    if (!token || role !== "CUSTOMER") {
      navigate("/");
      return;
    }

    const fetchRequests = async () => {
      try {
        setLoading(true);
        setError("");

        const response = await API.get(
          `/design-requests/customer/${customerId}`
        );

        setRequests(
          Array.isArray(response.data) ? response.data : []
        );
      } catch (err) {
        console.error("My Design Requests Error:", err);

        setError(
          err.response?.data?.message ||
          err.response?.data?.error ||
          "Unable to load your design requests."
        );
      } finally {
        setLoading(false);
      }
    };

    if (customerId) {
      fetchRequests();
    } else {
      setError("Customer ID not found. Please log in again.");
      setLoading(false);
    }
  }, [customerId, navigate]);

  return (
    <div className="page-container">
      <h2>My Design Requests</h2>

      <p>
        View your submitted custom jewellery designs and
        track the designer's progress.
      </p>

      <button onClick={() => navigate("/customer-dashboard")}>
        Back to Dashboard
      </button>

      {loading && <p>Loading your requests...</p>}

      {error && (
        <p style={{ color: "red" }}>
          {error}
        </p>
      )}

      {!loading && !error && requests.length === 0 && (
        <p>You have not submitted any design requests yet.</p>
      )}

      <div className="requests-list">
        {requests.map((request) => (
          <div className="request-card" key={request.id}>
            <h3>{request.jewelleryType}</h3>

            <p>
              <strong>Request ID:</strong> {request.id}
            </p>

            <p>
              <strong>Category:</strong>{" "}
              {request.categoryName || "N/A"}
            </p>

            <p>
              <strong>Gold Type:</strong>{" "}
              {request.goldType || "N/A"}
            </p>

            <p>
              <strong>Purity:</strong>{" "}
              {request.purity || "N/A"}
            </p>

            <p>
              <strong>Size:</strong>{" "}
              {request.size || "N/A"}
            </p>

            <p>
              <strong>Approximate Weight:</strong>{" "}
              {request.approximateWeight || "N/A"}
            </p>

            <p>
              <strong>Gemstone Details:</strong>{" "}
              {request.gemstoneDetails || "None"}
            </p>

            <p>
              <strong>Additional Details:</strong>{" "}
              {request.additionalDetails || "None"}
            </p>

            <hr />

            <p>
              <strong>Request Status:</strong>{" "}
              {request.status || "PENDING"}
            </p>

            <p>
              <strong>Designer Progress:</strong>{" "}
              {request.designerProgress || "NOT_ASSIGNED"}
            </p>

            <p>
              <strong>Submitted On:</strong>{" "}
              {request.createdAt
                ? new Date(request.createdAt).toLocaleString()
                : "N/A"}
            </p>
          </div>
        ))}
      </div>
    </div>
  );
}

export default MyDesignRequests;
