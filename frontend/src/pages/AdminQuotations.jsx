
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function AdminQuotations() {
  const navigate = useNavigate();

  const [requests, setRequests] = useState([]);
  const [quotations, setQuotations] = useState([]);
  const [message, setMessage] = useState("");
  const [loading, setLoading] = useState(true);

  const [form, setForm] = useState({
    designRequestId: "",
    goldCost: "",
    makingCharges: "",
    gemstoneCost: "",
    otherCharges: "",
    adminNotes: ""
  });

  const token = localStorage.getItem("token");

  const headers = {
    Authorization: `Bearer ${token}`
  };

  const fetchData = async () => {
    try {
      const [requestResponse, quotationResponse] = await Promise.all([
        API.get("/design-requests", { headers }),
        API.get("/quotations", { headers })
      ]);

      setRequests(requestResponse.data);
      setQuotations(quotationResponse.data);
    } catch (error) {
      setMessage(
        error.response?.data?.message ||
        "Unable to load design requests or quotations."
      );
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchData();
  }, []);

  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value
    });
  };

  const createQuotation = async (e) => {
    e.preventDefault();
    setMessage("");

    if (!form.designRequestId) {
      setMessage("Please select a design request.");
      return;
    }

    try {
      await API.post(
        "/quotations",
        {
          designRequestId: Number(form.designRequestId),
          goldCost: Number(form.goldCost),
          makingCharges: Number(form.makingCharges),
          gemstoneCost: Number(form.gemstoneCost),
          otherCharges: Number(form.otherCharges),
          adminNotes: form.adminNotes
        },
        { headers }
      );

      setMessage("Quotation created successfully!");

      setForm({
        designRequestId: "",
        goldCost: "",
        makingCharges: "",
        gemstoneCost: "",
        otherCharges: "",
        adminNotes: ""
      });

      fetchData();
    } catch (error) {
      setMessage(
        error.response?.data?.message ||
        "Unable to create quotation."
      );
    }
  };

  if (loading) {
    return <div className="dashboard-content">Loading quotations...</div>;
  }

  const availableRequests = requests.filter(
    (request) =>
      !quotations.some(
        (quotation) =>
          Number(quotation.designRequestId) === Number(request.id)
      )
  );

  return (
    <div className="dashboard-content">

      <button onClick={() => navigate("/admin-dashboard")}>
        Back to Dashboard
      </button>

      <h1>Quotation Management</h1>
      <p>Create quotations for customer design requests.</p>

      {message && (
        <p style={{ margin: "20px 0", fontWeight: "600" }}>
          {message}
        </p>
      )}

      <div className="dashboard-stats">
        <h2>Create New Quotation</h2>

        <form
          onSubmit={createQuotation}
          style={{
            display: "grid",
            gap: "15px",
            maxWidth: "600px",
            marginTop: "20px"
          }}
        >
          <label>Select Design Request</label>

          <select
            name="designRequestId"
            value={form.designRequestId}
            onChange={handleChange}
            required
          >
            <option value="">Select Request</option>

            {availableRequests.map((request) => (
              <option key={request.id} value={request.id}>
                Request #{request.id} - {request.jewelleryType || "Custom Design"}
              </option>
            ))}
          </select>

          {availableRequests.length === 0 && (
            <p>No requests available for a new quotation.</p>
          )}

          <label>Gold Cost (₹)</label>
          <input
            type="number"
            name="goldCost"
            placeholder="Enter gold cost"
            min="0"
            step="0.01"
            value={form.goldCost}
            onChange={handleChange}
            required
          />

          <label>Making Charges (₹)</label>
          <input
            type="number"
            name="makingCharges"
            placeholder="Enter making charges"
            min="0"
            step="0.01"
            value={form.makingCharges}
            onChange={handleChange}
            required
          />

          <label>Gemstone Cost (₹)</label>
          <input
            type="number"
            name="gemstoneCost"
            placeholder="Enter gemstone cost"
            min="0"
            step="0.01"
            value={form.gemstoneCost}
            onChange={handleChange}
            required
          />

          <label>Other Charges (₹)</label>
          <input
            type="number"
            name="otherCharges"
            placeholder="Enter other charges"
            min="0"
            step="0.01"
            value={form.otherCharges}
            onChange={handleChange}
            required
          />

          <label>Admin Notes</label>
          <textarea
            name="adminNotes"
            placeholder="Enter quotation details or instructions"
            rows="4"
            value={form.adminNotes}
            onChange={handleChange}
          />

          <button
            type="submit"
            disabled={availableRequests.length === 0}
          >
            Create Quotation
          </button>
        </form>
      </div>

      <h2 className="section-heading">All Quotations</h2>

      {quotations.length === 0 ? (
        <p>No quotations created yet.</p>
      ) : (
        quotations.map((quotation) => (
          <div className="dashboard-stats" key={quotation.id}>
            <h3>Quotation #{quotation.id}</h3>

            <p>Request ID: {quotation.designRequestId}</p>
            <p>Customer: {quotation.customerName}</p>
            <p>Gold Cost: ₹{quotation.goldCost}</p>
            <p>Making Charges: ₹{quotation.makingCharges}</p>
            <p>Gemstone Cost: ₹{quotation.gemstoneCost}</p>
            <p>Other Charges: ₹{quotation.otherCharges}</p>

            <h2>Total: ₹{quotation.totalAmount}</h2>

            <p>Status: {quotation.status}</p>
          </div>
        ))
      )}

    </div>
  );
}

export default AdminQuotations;
