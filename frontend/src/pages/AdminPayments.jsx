
import { useEffect, useState } from "react";

function AdminPayments() {
  const [payments, setPayments] = useState([]);
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);
  const [message, setMessage] = useState("");
  const [saving, setSaving] = useState(false);

  const [form, setForm] = useState({
    orderId: "",
    amount: "",
    paymentMethod: "UPI",
    transactionReference: "",
    notes: "",
  });

  const token = localStorage.getItem("token");

  const headers = {
    Authorization: `Bearer ${token}`,
    "Content-Type": "application/json",
  };

  const loadData = async () => {
    try {
      setLoading(true);

      const [paymentResponse, orderResponse] = await Promise.all([
        fetch("http://localhost:8080/api/payments", { headers }),
        fetch("http://localhost:8080/api/orders", { headers }),
      ]);

      if (!paymentResponse.ok || !orderResponse.ok) {
        throw new Error("Unable to load payments or orders.");
      }

      const paymentData = await paymentResponse.json();
      const orderData = await orderResponse.json();

      setPayments(paymentData);
      setOrders(orderData);
    } catch (error) {
      setMessage(error.message);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadData();
  }, []);

  const handleChange = (e) => {
    setForm({
      ...form,
      [e.target.name]: e.target.value,
    });
  };

  const recordPayment = async (e) => {
    e.preventDefault();
    setMessage("");

    try {
      setSaving(true);

      const response = await fetch("http://localhost:8080/api/payments", {
        method: "POST",
        headers,
        body: JSON.stringify({
          orderId: Number(form.orderId),
          amount: Number(form.amount),
          paymentMethod: form.paymentMethod,
          transactionReference: form.transactionReference,
          notes: form.notes,
        }),
      });

      const result = await response.json().catch(() => null);

      if (!response.ok) {
        throw new Error(
          typeof result === "string"
            ? result
            : result?.message || "Unable to record payment."
        );
      }

      setMessage("Payment recorded successfully!");

      setForm({
        orderId: "",
        amount: "",
        paymentMethod: "UPI",
        transactionReference: "",
        notes: "",
      });

      await loadData();
    } catch (error) {
      setMessage(error.message);
    } finally {
      setSaving(false);
    }
  };

  if (loading) {
    return <h2>Loading payment records...</h2>;
  }

  return (
    <div style={{ padding: "30px" }}>
      <h1>Manage Payments</h1>
      <p>Record customer payments and view payment history.</p>

      {message && (
        <p style={{ padding: "10px", background: "#f5f0e8" }}>
          {message}
        </p>
      )}

      <h2>Record New Payment</h2>

      <form
        onSubmit={recordPayment}
        style={{
          maxWidth: "500px",
          display: "grid",
          gap: "12px",
          marginBottom: "30px",
        }}
      >
        <label>Select Order</label>

        <select
          name="orderId"
          value={form.orderId}
          onChange={handleChange}
          required
        >
          <option value="">Select an order</option>

          {orders
            .filter((order) => Number(order.remainingBalance) > 0)
            .map((order) => (
              <option key={order.id} value={order.id}>
                {order.orderNumber} - Balance: ₹{order.remainingBalance}
              </option>
            ))}
        </select>

        <label>Payment Amount (₹)</label>

        <input
          type="number"
          name="amount"
          placeholder="Enter payment amount"
          value={form.amount}
          onChange={handleChange}
          min="0.01"
          step="0.01"
          required
        />

        <label>Payment Method</label>

        <select
          name="paymentMethod"
          value={form.paymentMethod}
          onChange={handleChange}
          required
        >
          <option value="UPI">UPI</option>
          <option value="CASH">Cash</option>
          <option value="CARD">Card</option>
          <option value="BANK_TRANSFER">Bank Transfer</option>
          <option value="OTHER">Other</option>
        </select>

        <label>Transaction Reference</label>

        <input
          type="text"
          name="transactionReference"
          placeholder="Enter transaction reference (optional)"
          value={form.transactionReference}
          onChange={handleChange}
        />

        <label>Payment Notes</label>

        <textarea
          name="notes"
          placeholder="Enter payment notes (optional)"
          value={form.notes}
          onChange={handleChange}
          rows="3"
        />

        <button type="submit" disabled={saving}>
          {saving ? "Recording..." : "Record Payment"}
        </button>
      </form>

      <hr />

      <h2>Payment History</h2>

      <button onClick={loadData}>Refresh Payments</button>

      {payments.length === 0 ? (
        <p>No payment records found.</p>
      ) : (
        <div style={{ overflowX: "auto" }}>
          <table
            border="1"
            cellPadding="10"
            cellSpacing="0"
            style={{ width: "100%", marginTop: "20px" }}
          >
            <thead>
              <tr>
                <th>Payment ID</th>
                <th>Order Number</th>
                <th>Amount</th>
                <th>Payment Method</th>
                <th>Transaction Reference</th>
                <th>Notes</th>
                <th>Payment Date</th>
              </tr>
            </thead>

            <tbody>
              {payments.map((payment) => (
                <tr key={payment.id}>
                  <td>{payment.id}</td>
                  <td>{payment.orderNumber}</td>
                  <td>₹{payment.amount}</td>
                  <td>{payment.paymentMethod}</td>
                  <td>{payment.transactionReference || "-"}</td>
                  <td>{payment.notes || "-"}</td>
                  <td>
                    {payment.paymentDate
                      ? new Date(payment.paymentDate).toLocaleDateString()
                      : "-"}
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
}

export default AdminPayments;
