
import { useEffect, useState } from "react";

const API_URL = "http://localhost:8080/api";

function AdminProduction() {
  const token = localStorage.getItem("token");

  const [orders, setOrders] = useState([]);
  const [tracking, setTracking] = useState([]);
  const [orderId, setOrderId] = useState("");
  const [productionStatus, setProductionStatus] = useState("CONFIRMED");
  const [remarks, setRemarks] = useState("");
  const [message, setMessage] = useState("");
  const [loading, setLoading] = useState(false);

  const statuses = [
    "CONFIRMED",
    "IN_PRODUCTION",
    "QUALITY_CHECK",
    "READY",
    "DELIVERED"
  ];

  const headers = {
    Authorization: `Bearer ${token}`,
    "Content-Type": "application/json"
  };

  const loadData = async () => {
    try {
      const [ordersResponse, trackingResponse] = await Promise.all([
        fetch(`${API_URL}/orders`, { headers }),
        fetch(`${API_URL}/production-tracking`, { headers })
      ]);

      if (!ordersResponse.ok || !trackingResponse.ok) {
        throw new Error("Unable to load production data.");
      }

      const ordersData = await ordersResponse.json();
      const trackingData = await trackingResponse.json();

      setOrders(ordersData);
      setTracking(trackingData);
    } catch (error) {
      setMessage(error.message);
    }
  };

  useEffect(() => {
    loadData();
  }, []);

  const updateProduction = async (e) => {
    e.preventDefault();
    setMessage("");

    if (!orderId) {
      setMessage("Please select an order.");
      return;
    }

    setLoading(true);

    try {
      const response = await fetch(`${API_URL}/production-tracking`, {
        method: "POST",
        headers,
        body: JSON.stringify({
          orderId: Number(orderId),
          productionStatus,
          remarks
        })
      });

      const result = await response.json().catch(() => null);

      if (!response.ok) {
        throw new Error(
          typeof result === "string"
            ? result
            : result?.message || "Failed to update production status."
        );
      }

      setMessage("Production status updated successfully!");
      setRemarks("");
      await loadData();
    } catch (error) {
      setMessage(error.message);
    } finally {
      setLoading(false);
    }
  };

  const cardStyle = {
    background: "#ffffff",
    padding: "18px",
    borderRadius: "12px",
    boxShadow: "0 2px 10px rgba(0,0,0,0.06)",
    marginBottom: "18px"
  };

  const inputStyle = {
    width: "100%",
    padding: "11px",
    marginTop: "7px",
    marginBottom: "15px",
    border: "1px solid #d8d0c4",
    borderRadius: "7px",
    boxSizing: "border-box"
  };

  return (
    <div style={{
      minHeight: "100vh",
      background: "#faf7f1",
      padding: "30px",
      color: "#3b3025"
    }}>
      <div style={{ maxWidth: "1100px", margin: "auto" }}>

        <h1 style={{ color: "#8b672f" }}>
          Production Tracking
        </h1>

        <p>Manage and update the production progress of customer orders.</p>

        {message && (
          <div style={{
            ...cardStyle,
            color: message.toLowerCase().includes("success")
              ? "green"
              : "#b42318"
          }}>
            {message}
          </div>
        )}

        <div style={cardStyle}>
          <h2>Update Production Status</h2>

          <form onSubmit={updateProduction}>
            <label>Select Order</label>

            <select
              value={orderId}
              onChange={(e) => setOrderId(e.target.value)}
              style={inputStyle}
              required
            >
              <option value="">-- Select an order --</option>

              {orders.map((order) => (
                <option key={order.id} value={order.id}>
                  {order.orderNumber} - {order.customerName || "Customer"}
                </option>
              ))}
            </select>

            <label>Production Status</label>

            <select
              value={productionStatus}
              onChange={(e) => setProductionStatus(e.target.value)}
              style={inputStyle}
            >
              {statuses.map((status) => (
                <option key={status} value={status}>
                  {status.replaceAll("_", " ")}
                </option>
              ))}
            </select>

            <label>Remarks</label>

            <textarea
              value={remarks}
              onChange={(e) => setRemarks(e.target.value)}
              placeholder="Enter production remarks..."
              rows="3"
              style={inputStyle}
            />

            <button
              type="submit"
              disabled={loading}
              style={{
                background: "#8b672f",
                color: "white",
                padding: "12px 22px",
                border: "none",
                borderRadius: "7px",
                cursor: "pointer"
              }}
            >
              {loading ? "Updating..." : "Update Production"}
            </button>
          </form>
        </div>

        <div style={cardStyle}>
          <h2>Production Records</h2>

          {tracking.length === 0 ? (
            <p>No production records available yet.</p>
          ) : (
            <div style={{ overflowX: "auto" }}>
              <table style={{
                width: "100%",
                borderCollapse: "collapse",
                minWidth: "650px"
              }}>
                <thead>
                  <tr style={{ background: "#eee5d8" }}>
                    <th style={{ padding: "12px" }}>Order Number</th>
                    <th style={{ padding: "12px" }}>Status</th>
                    <th style={{ padding: "12px" }}>Remarks</th>
                    <th style={{ padding: "12px" }}>Last Updated</th>
                  </tr>
                </thead>

                <tbody>
                  {tracking.map((record) => (
                    <tr key={record.id}>
                      <td style={{ padding: "12px", borderBottom: "1px solid #eee" }}>
                        {record.orderNumber}
                      </td>
                      <td style={{ padding: "12px", borderBottom: "1px solid #eee" }}>
                        {record.productionStatus?.replaceAll("_", " ")}
                      </td>
                      <td style={{ padding: "12px", borderBottom: "1px solid #eee" }}>
                        {record.remarks || "-"}
                      </td>
                      <td style={{ padding: "12px", borderBottom: "1px solid #eee" }}>
                        {record.lastUpdated
                          ? new Date(record.lastUpdated).toLocaleString()
                          : "-"}
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}
        </div>

      </div>
    </div>
  );
}

export default AdminProduction;
