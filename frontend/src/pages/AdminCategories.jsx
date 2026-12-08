
import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function AdminCategories() {
  const navigate = useNavigate();

  const [categories, setCategories] = useState([]);
  const [formData, setFormData] = useState({
    name: "",
    description: ""
  });

  const [message, setMessage] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  const token = localStorage.getItem("token");

  const headers = {
    Authorization: `Bearer ${token}`
  };

  const fetchCategories = async () => {
    try {
      const response = await API.get("/categories");
      setCategories(response.data);
    } catch (err) {
      setError("Unable to load categories.");
    }
  };

  useEffect(() => {
    fetchCategories();
  }, []);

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
        "/categories",
        formData,
        { headers }
      );

      setMessage(response.data.message || "Category added successfully!");

      setFormData({
        name: "",
        description: ""
      });

      await fetchCategories();

    } catch (err) {
      setError(
        err.response?.data?.message ||
        "Unable to add category."
      );
    } finally {
      setLoading(false);
    }
  };

  const handleDelete = async (id) => {
    const confirmDelete = window.confirm(
      "Are you sure you want to delete this category?"
    );

    if (!confirmDelete) return;

    setMessage("");
    setError("");

    try {
      await API.delete(`/categories/${id}`, { headers });

      setMessage("Category deleted successfully!");
      await fetchCategories();

    } catch (err) {
      setError(
        err.response?.data?.message ||
        "Unable to delete category."
      );
    }
  };

  return (
    <div className="dashboard-container">

      <header className="dashboard-header">
        <h2>Manage Categories</h2>

        <button onClick={() => navigate("/admin-dashboard")}>
          Back to Dashboard
        </button>
      </header>

      <main className="dashboard-content">

        <h1>Jewellery Categories</h1>
        <p>Add and manage jewellery categories on your platform.</p>

        <div className="auth-container">
          <h1>Add New Category</h1>

          <form onSubmit={handleSubmit}>

            <input
              type="text"
              name="name"
              placeholder="Category Name (e.g. Rings)"
              value={formData.name}
              onChange={handleChange}
              required
            />

            <textarea
              name="description"
              placeholder="Category Description"
              value={formData.description}
              onChange={handleChange}
              rows="4"
              style={{
                padding: "14px",
                border: "1px solid #ded2c1",
                borderRadius: "6px",
                fontFamily: "inherit"
              }}
            />

            <button type="submit" disabled={loading}>
              {loading ? "Adding..." : "Add Category"}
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

        <h2 className="section-heading">All Categories</h2>

        <div className="dashboard-stats">

          <h3>Total Categories: {categories.length}</h3>

          {categories.length === 0 ? (
            <p>No categories available.</p>
          ) : (

            <div style={{ overflowX: "auto" }}>

              <table style={{
                width: "100%",
                borderCollapse: "collapse",
                textAlign: "left"
              }}>

                <thead>
                  <tr>
                    <th style={cellStyle}>ID</th>
                    <th style={cellStyle}>Category Name</th>
                    <th style={cellStyle}>Description</th>
                    <th style={cellStyle}>Action</th>
                  </tr>
                </thead>

                <tbody>
                  {categories.map((category) => (
                    <tr key={category.id}>
                      <td style={cellStyle}>{category.id}</td>
                      <td style={cellStyle}>{category.name}</td>
                      <td style={cellStyle}>
                        {category.description || "No description"}
                      </td>
                      <td style={cellStyle}>
                        <button
                          onClick={() => handleDelete(category.id)}
                          style={{ background: "#a94442" }}
                        >
                          Delete
                        </button>
                      </td>
                    </tr>
                  ))}
                </tbody>

              </table>

            </div>
          )}

          <button
            onClick={fetchCategories}
            style={{ marginTop: "20px" }}
          >
            Refresh Categories
          </button>

        </div>

      </main>
    </div>
  );
}

const cellStyle = {
  padding: "14px",
  borderBottom: "1px solid #eadfcf"
};

export default AdminCategories;
