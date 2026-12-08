
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function CustomerQuotations() {
  const navigate = useNavigate();

  const [requests, setRequests] = useState([]);
  const [quotations, setQuotations] = useState([]);
  const [message, setMessage] = useState("");
  const [loading, setLoading] = useState(true);

  const token = localStorage.getItem("token");
  const customerId = localStorage.getItem("userId");

  const headers = {
    Authorization: `Bearer ${token}`,
  };

  const fetchQuotations = async () => {
    try {
      const requestResponse = await API.get(
        `/customer-orders/${customerId}`,
        { headers }
      );

      // Load the customer's design requests separately.
      const designResponse = await API.get(
        `/design-requests/customer/${customerId}`,
        { headers }
      );

      setRequests(designResponse.data);

      const results = await Promise.all(
        designResponse.data.map(async (request) => {
          try {
            const response = await API.get(
              `/quotations/request/${request.id}`,
              { headers }
            );

            return response.data;
          } catch {
            return null;
          }
        })
      );

      setQuotations(results.filter(Boolean));
    } catch (error) {
      setMessage(
        error.response?.data?.message ||
        "Unable to load quotations. Please try again."
      );
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchQuotations();
  }, []);

  const respondToQuotation = async (quotationId, decision) => {
    const confirmed = window.confirm(
      `Are you sure you want to ${decision.toLowerCase()} this quotation?`
    );

    if (!confirmed) return;

    try {
      await API.put(
        `/quotations/${quotationId}/decision`,
        null,
        {
          params: { decision },
          headers,
        }
      );

      setMessage(`Quotation ${decision.toLowerCase()}ed successfully!`);
      fetchQuotations();
    } catch (error) {
      setMessage(
        error.response?.data?.message ||
        "Unable to submit your decision."
      );
    }
  };

  if (loading) {
    return <div className="dashboard-content">Loading quotations...</div>;
  }

  return (
    <div className="dashboard-content">
      <button onClick={() => navigate("/customer-dashboard")}>
        Back to Dashboard
      </button>

      <h1>My Quotations</h1>
      <p>View and respond to quotations prepared for your designs.</p>

      {message && <p>{message}</p>}

      {quotations.length === 0 ? (
        <div className="dashboard-stats">
          <h3>No quotations available yet.</h3>
          <p>Your quotations will appear here once the Admin prepares them.</p>
        </div>
      ) : (
        quotations.map((quotation) => (
          <div className="dashboard-stats" key={quotation.id}>
            <h2>Quotation #{quotation.id}</h2>

            <p><strong>Design Request:</strong> #{quotation.designRequestId}</p>
            <p><strong>Customer:</strong> {quotation.customerName}</p>

            <hr />

            <p>Gold Cost: ₹{quotation.goldCost}</p>
            <p>Making Charges: ₹{quotation.makingCharges}</p>
            <p>Gemstone Cost: ₹{quotation.gemstoneCost}</p>
            <p>Other Charges: ₹{quotation.otherCharges}</p>

            <h2>Total Amount: ₹{quotation.totalAmount}</h2>

            <p><strong>Admin Notes:</strong> {quotation.adminNotes || "No additional notes"}</p>
            <p><strong>Status:</strong> {quotation.status}</p>
            <p><strong>Date:</strong> {quotation.createdAt?.replace("T", " ")}</p>

            {quotation.status === "PENDING" && (
              <div style={{ display: "flex", gap: "12px", marginTop: "20px" }}>
                <button
                  onClick={() =>
                    respondToQuotation(quotation.id, "APPROVED")
                  }
                >
                  Approve Quotation
                </button>

                <button
                  onClick={() =>
                    respondToQuotation(quotation.id, "REJECTED")
                  }
                  style={{ background: "#a94442" }}
                >
                  Reject Quotation
                </button>
              </div>
            )}
          </div>
        ))
      )}
    </div>
  );
}

export default CustomerQuotations;
