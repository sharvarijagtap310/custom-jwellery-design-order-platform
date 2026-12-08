
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function DesignRequest() {
  const navigate = useNavigate();

  const [categories, setCategories] = useState([]);
  const [message, setMessage] = useState("");
  const [loading, setLoading] = useState(false);
  const [image, setImage] = useState(null);

  const [form, setForm] = useState({
    categoryId: "",
    jewelleryType: "",
    goldType: "Yellow Gold",
    purity: "22K",
    size: "",
    approximateWeight: "",
    gemstoneDetails: "",
    additionalDetails: "",
  });

  useEffect(() => {
    const token = localStorage.getItem("token");
    const role = localStorage.getItem("role");

    if (!token || role !== "CUSTOMER") {
      navigate("/");
      return;
    }

    const fetchCategories = async () => {
      try {
        const response = await API.get("/categories");
        setCategories(response.data);
      } catch (error) {
        setMessage("Unable to load categories.");
      }
    };

    fetchCategories();
  }, [navigate]);

  const handleChange = (event) => {
    const { name, value } = event.target;

    setForm((previous) => ({
      ...previous,
      [name]: value,
    }));
  };

  const handleSubmit = async (event) => {
    event.preventDefault();
    setMessage("");

    if (!form.categoryId) {
      setMessage("Please select a jewellery category.");
      return;
    }

    if (!form.jewelleryType.trim()) {
      setMessage("Please enter the jewellery type.");
      return;
    }

    if (image && !["image/jpeg", "image/png"].includes(image.type)) {
      setMessage("Only JPG and PNG images are allowed.");
      return;
    }

    if (image && image.size > 5 * 1024 * 1024) {
      setMessage("Image size must not exceed 5 MB.");
      return;
    }

    try {
      setLoading(true);

      const requestData = {
        ...form,
        categoryId: Number(form.categoryId),
        approximateWeight: form.approximateWeight
          ? Number(form.approximateWeight)
          : null,
      };

      const formData = new FormData();

      formData.append(
        "request",
        new Blob([JSON.stringify(requestData)], {
          type: "application/json",
        })
      );

      if (image) {
        formData.append("image", image);
      }

      await API.post("/design-requests", formData);

      setMessage("Your custom design request was submitted successfully!");

      setForm({
        categoryId: "",
        jewelleryType: "",
        goldType: "Yellow Gold",
        purity: "22K",
        size: "",
        approximateWeight: "",
        gemstoneDetails: "",
        additionalDetails: "",
      });

      setImage(null);

      const fileInput = document.getElementById("referenceImage");
      if (fileInput) fileInput.value = "";
    } catch (error) {
      setMessage(
        error.response?.data?.message ||
        error.response?.data?.error ||
        "Unable to submit your request. Please try again."
      );
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{ maxWidth: "750px", margin: "30px auto", padding: "25px" }}>
      <h1>Place Your Custom Jwellery Order</h1>
      <p>Share your design requirements with us.</p>

      {message && (
        <p style={{ padding: "12px", background: "#f5eee5", borderRadius: "6px" }}>
          {message}
        </p>
      )}

      <form onSubmit={handleSubmit}>
        <label>Jewellery Category *</label>
        <select
          name="categoryId"
          value={form.categoryId}
          onChange={handleChange}
          required
          style={fieldStyle}
        >
          <option value="">Select Category</option>
          {categories.map((category) => (
            <option key={category.id} value={category.id}>
              {category.name}
            </option>
          ))}
        </select>

        <label>Jewellery Type *</label>
        <input
          name="jewelleryType"
          value={form.jewelleryType}
          onChange={handleChange}
          placeholder="Example: Diamond Ring"
          required
          style={fieldStyle}
        />

        <label>Gold Type *</label>
        <select
          name="goldType"
          value={form.goldType}
          onChange={handleChange}
          style={fieldStyle}
        >
          <option>Yellow Gold</option>
          <option>White Gold</option>
          <option>Rose Gold</option>
        </select>

        <label>Gold Purity *</label>
        <select
          name="purity"
          value={form.purity}
          onChange={handleChange}
          style={fieldStyle}
        >
          <option>18K</option>
          <option>22K</option>
        </select>

        <label>Size</label>
        <input
          name="size"
          value={form.size}
          onChange={handleChange}
          placeholder="Example: Ring size 12"
          style={fieldStyle}
        />

        <label>Approximate Weight (grams)</label>
        <input
          type="number"
          name="approximateWeight"
          value={form.approximateWeight}
          onChange={handleChange}
          min="0"
          step="0.01"
          placeholder="Example: 5.5"
          style={fieldStyle}
        />

        <label>Diamond / Gemstone Details</label>
        <textarea
          name="gemstoneDetails"
          value={form.gemstoneDetails}
          onChange={handleChange}
          placeholder="Describe diamonds or gemstones required..."
          rows="3"
          style={fieldStyle}
        />

        <label>Additional Design Instructions</label>
        <textarea
          name="additionalDetails"
          value={form.additionalDetails}
          onChange={handleChange}
          placeholder="Describe your preferred design, pattern, finish, etc."
          rows="4"
          style={fieldStyle}
        />

        <label>Upload Reference Image (JPG/PNG, maximum 5 MB)</label>
        <input
          id="referenceImage"
          type="file"
          accept=".jpg,.jpeg,.png,image/jpeg,image/png"
          onChange={(event) => setImage(event.target.files[0] || null)}
          style={fieldStyle}
        />

        <button
          type="submit"
          disabled={loading}
          style={{
            background: "#8b5e3c",
            color: "white",
            padding: "13px 25px",
            border: "none",
            borderRadius: "7px",
            cursor: "pointer",
            marginTop: "15px",
          }}
        >
          {loading ? "Submitting..." : "Submit Design Request"}
        </button>
      </form>
    </div>
  );
}

const fieldStyle = {
  display: "block",
  width: "100%",
  padding: "11px",
  marginTop: "7px",
  marginBottom: "18px",
  border: "1px solid #ccc",
  borderRadius: "6px",
  boxSizing: "border-box",
};

export default DesignRequest;