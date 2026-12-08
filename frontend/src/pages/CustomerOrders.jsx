
import { useEffect, useState } from "react";

const API_URL = "http://localhost:8080/api";

function CustomerOrders() {
  const [orders, setOrders] = useState([]);
  const [approvedQuotations, setApprovedQuotations] = useState([]);
  const [productionRecords, setProductionRecords] = useState({});
  const [loading, setLoading] = useState(true);
  const [message, setMessage] = useState("");

  const token = localStorage.getItem("token");
  const customerId = localStorage.getItem("userId");

  const headers = {
    Authorization: `Bearer ${token}`,
    "Content-Type": "application/json",
  };

  const loadProductionTracking = async (orderList) => {
    const results = await Promise.all(
      orderList.map(async (order) => {
        try {
          const response = await fetch(
            `${API_URL}/production-tracking/order/${order.id}`,
            { headers }
          );

          if (!response.ok) return [order.id, null];

          const data = await response.json();
          return [order.id, data];
        } catch {
          return [order.id, null];
        }
      })
    );

    setProductionRecords(Object.fromEntries(results));
  };

  const loadData = async () => {
    try {
      setLoading(true);
      setMessage("");

      const orderResponse = await fetch(
        `${API_URL}/customer-orders/${customerId}`,
        { headers }
      );

      if (!orderResponse.ok) {
        throw new Error("Unable to load your orders.");
      }

      const orderData = await orderResponse.json();
      setOrders(orderData);

      // Load production tracking for each order
      await loadProductionTracking(orderData);

      const requestResponse = await fetch(
        `${API_URL}/design-requests/customer/${customerId}`,
        { headers }
      );

      if (!requestResponse.ok) {
        throw new Error("Unable to load your design requests.");
      }

      const requests = await requestResponse.json();

      const quotationResults = await Promise.all(
        requests.map(async (request) => {
          try {
            const response = await fetch(
              `${API_URL}/quotations/request/${request.id}`,
              { headers }
            );

            if (!response.ok) return null;

            const quotation = await response.json();

            return quotation.status === "APPROVED"
              ? quotation
              : null;
          } catch {
            return null;
          }
        })
      );

      setApprovedQuotations(
        quotationResults.filter((quotation) => quotation !== null)
      );
    } catch (error) {
      setMessage(error.message);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    if (token && customerId) {
      loadData();
    } else {
      setMessage("Please login as a customer.");
      setLoading(false);
    }
  }, []);

  const createOrder = async (quotationId) => {
    try {
      setMessage("");

      const response = await fetch(`${API_URL}/orders`, {
        method: "POST",
        headers,
        body: JSON.stringify({ quotationId }),
      });

      const result = await response.json();

      if (!response.ok) {
        throw new Error(
          typeof result === "string"
            ? result
            : result.message || result.error || "Unable to create order."
        );
      }

      setMessage("Order created successfully!");
      await loadData();
    } catch (error) {
      setMessage(error.message);
    }
  };

  if (loading) return <h2>Loading your orders...</h2>;

  return (
    <div style={{
      padding: "30px",
      background: "#faf7f1",
      minHeight: "100vh",
      color: "#3b3025"
    }}>
      <h1 style={{ color: "#8b672f" }}>My Orders</h1>

      {message && <p>{message}</p>}

      <h2>Approved Quotations</h2>

      {approvedQuotations.length === 0 ? (
        <p>No approved quotations available for a new order.</p>
      ) : (
        approvedQuotations.map((quotation) => {
          const alreadyOrdered = orders.some(
            (order) => order.quotationId === quotation.id
          );

          return (
            <div key={quotation.id} style={{
              border: "1px solid #ddd",
              padding: "15px",
              marginBottom: "15px",
              borderRadius: "8px",
              background: "white"
            }}>
              <h3>Quotation #{quotation.id}</h3>
              <p>Design Request ID: {quotation.designRequestId}</p>
              <p>Total Amount: ₹{quotation.totalAmount}</p>
              <p>Status: {quotation.status}</p>

              {alreadyOrdered ? (
                <p>Order already created for this quotation.</p>
              ) : (
                <button onClick={() => createOrder(quotation.id)}>
                  Create Order
                </button>
              )}
            </div>
          );
        })
      )}

      <hr />

      <h2>My Order History</h2>

      {orders.length === 0 ? (
        <p>You have not created any orders yet.</p>
      ) : (
        orders.map((order) => {
          const tracking = productionRecords[order.id];

          return (
            <div key={order.id} style={{
              border: "1px solid #ddd",
              padding: "20px",
              marginBottom: "20px",
              borderRadius: "10px",
              background: "white"
            }}>
              <h3 style={{ color: "#8b672f" }}>
                {order.orderNumber}
              </h3>

              <p>Order ID: {order.id}</p>
              <p>Total Amount: ₹{order.totalAmount}</p>
              <p>Advance Paid: ₹{order.advancePaid}</p>
              <p>Remaining Balance: ₹{order.remainingBalance}</p>
              <p>Payment Status: {order.status || "Not available"}</p>
              <p>Order Date: {order.orderDate || "-"}</p>

              <hr />

              <h3>Production Tracking</h3>

              {!tracking ? (
                <p>Production tracking has not been updated yet.</p>
              ) : (
                <>
                  <p>
                    <strong>Current Status: </strong>
                    {tracking.productionStatus?.replaceAll("_", " ")}
                  </p>

                  <p>
                    <strong>Remarks: </strong>
                    {tracking.remarks || "No remarks added."}
                  </p>

                  <p>
                    <strong>Last Updated: </strong>
                    {tracking.lastUpdated
                      ? new Date(tracking.lastUpdated).toLocaleString()
                      : "-"}
                  </p>
                </>
              )}
            </div>
          );
        })
      )}

      <button onClick={loadData} style={{
        background: "#8b672f",
        color: "white",
        border: "none",
        padding: "12px 20px",
        borderRadius: "7px",
        cursor: "pointer"
      }}>
        Refresh Orders & Tracking
      </button>
    </div>
  );
}

export default CustomerOrders;
