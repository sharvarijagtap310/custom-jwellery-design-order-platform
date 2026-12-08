
import { useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function Login() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [message, setMessage] = useState("");
  const navigate = useNavigate();

  const handleLogin = async (e) => {
    e.preventDefault();
    setMessage("");

    try {
      const response = await API.post("/auth/login", {
        email,
        password,
      });

      localStorage.setItem("token", response.data.token);
      localStorage.setItem("role", response.data.role);
      localStorage.setItem("userId", response.data.id);
      localStorage.setItem("fullName", response.data.fullName);
      localStorage.setItem("email", response.data.email);

      setMessage("Login successful!");

      if (response.data.role === "CUSTOMER") {
        navigate("/customer-dashboard");
      } else if (response.data.role === "ADMIN") {
        navigate("/admin-dashboard");
      } else if (response.data.role === "DESIGNER") {
        navigate("/designer-dashboard");
      }
    } catch (error) {
      setMessage(
        error.response?.data?.message ||
        "Login failed. Please check your email and password."
      );
    }
  };

  return (
    <div className="auth-container">
      <h1>Welcome Back</h1>
      <p>Login to your Custom Jwellery account</p>

      <form onSubmit={handleLogin}>
        <input
          type="email"
          placeholder="Email Address"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          required
        />

        <input
          type="password"
          placeholder="Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
          required
        />

        <button type="submit">Login</button>
      </form>

      {message && <p>{message}</p>}
    </div>
  );
}

export default Login;
