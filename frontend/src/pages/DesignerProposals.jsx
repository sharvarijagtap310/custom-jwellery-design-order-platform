
import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function DesignerProposals() {
  const navigate = useNavigate();

  const [requests, setRequests] = useState([]);
  const [proposals, setProposals] = useState([]);

  const [formData, setFormData] = useState({
    designRequestId: "",
    designDescription: "",
    designImagePath: ""
  });

  const [message, setMessage] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  const token = localStorage.getItem("token");

  const headers = {
    Authorization: `Bearer ${token}`
  };

  const fetchData = async () => {
    try {
      setError("");

      const [requestResponse, proposalResponse] = await Promise.all([
        API.get("/designer-requests/" + localStorage.getItem("userId"), {
          headers
        }),
        API.get("/design-proposals", { headers })
      ]);

      setRequests(
        Array.isArray(requestResponse.data) ? requestResponse.data : []
      );

      setProposals(
        Array.isArray(proposalResponse.data) ? proposalResponse.data : []
      );

    } catch (err) {
      setError(
        err.response?.data?.message ||
        (typeof err.response?.data === "string"
          ? err.response.data
          : "Unable to load proposal information.")
      );
    }
  };

  useEffect(() => {
    fetchData();
  }, []);

  const submittedRequestIds = proposals.map(
    proposal => Number(proposal.designRequestId)
  );

  const availableRequests = requests.filter(
    request => !submittedRequestIds.includes(Number(request.designRequestId))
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
        "/design-proposals",
        {
          designRequestId: Number(formData.designRequestId),
          designDescription: formData.designDescription,
          designImagePath: formData.designImagePath
        },
        { headers }
      );

      setMessage("Design proposal submitted successfully!");

      setFormData({
        designRequestId: "",
        designDescription: "",
        designImagePath: ""
      });

      await fetchData();

    } catch (err) {
      const data = err.response?.data;

      setError(
        typeof data === "string"
          ? data
          : data?.message || "Unable to submit design proposal."
      );
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="dashboard-container">

      <header className="dashboard-header">
        <h2>Design Proposals</h2>

        <button onClick={() => navigate("/designer-dashboard")}>
          Back to Dashboard
        </button>
      </header>

      <main className="dashboard-content">

        <h1>Submit Design Proposal</h1>
        <p>Prepare and submit your proposed jewellery designs.</p>

        <div className="auth-container">

          <h1>New Proposal</h1>

          <form onSubmit={handleSubmit}>

            <select
              name="designRequestId"
              value={formData.designRequestId}
              onChange={handleChange}
              required
              style={fieldStyle}
            >
              <option value="">Select Assigned Request</option>

              {availableRequests.map(request => (
                <option
                  key={request.designRequestId}
                  value={request.designRequestId}
                >
                  Request #{request.designRequestId} - {request.jewelleryType}
                </option>
              ))}
            </select>

            <textarea
              name="designDescription"
              placeholder="Describe your proposed jewellery design..."
              value={formData.designDescription}
              onChange={handleChange}
              rows="5"
              required
              style={fieldStyle}
            />

            <input
              type="text"
              name="designImagePath"
              placeholder="Design image path (optional)"
              value={formData.designImagePath}
              onChange={handleChange}
              style={fieldStyle}
            />

            <button type="submit" disabled={loading}>
              {loading ? "Submitting..." : "Submit Proposal"}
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

          {availableRequests.length === 0 && (
            <p style={{ marginTop: "15px" }}>
              No requests available for a new proposal.
            </p>
          )}

        </div>

        <h2 className="section-heading">My Submitted Proposals</h2>

        <div className="dashboard-stats">

          <h3>Total Proposals: {proposals.length}</h3>

          {proposals.length === 0 ? (
            <p>No proposals submitted yet.</p>
          ) : (
            proposals.map((proposal, index) => (
              <div key={proposal.id || index} style={proposalStyle}>
                <h3>
                  Request #{proposal.designRequestId || "-"}
                </h3>

                <p>
                  <strong>Description:</strong>{" "}
                  {proposal.designDescription || "-"}
                </p>

                <p>
                  <strong>Status:</strong>{" "}
                  {proposal.status || "-"}
                </p>

                <p>
                  <strong>Image Path:</strong>{" "}
                  {proposal.designImagePath || "Not provided"}
                </p>
              </div>
            ))
          )}

        </div>

      </main>
    </div>
  );
}

const fieldStyle = {
  width: "100%",
  padding: "14px",
  border: "1px solid #ded2c1",
  borderRadius: "6px",
  background: "#fffefa",
  fontSize: "14px",
  fontFamily: "inherit"
};

const proposalStyle = {
  padding: "20px",
  borderBottom: "1px solid #eadfcf",
  lineHeight: "2"
};

export default DesignerProposals;
