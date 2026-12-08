
import React, { lazy, Suspense } from "react";
import { BrowserRouter, Routes, Route, Link } from "react-router-dom";

import Login from "./pages/Login";
import "./App.css";

// Customer Pages
const Register = lazy(() => import("./pages/Register"));
const CustomerDashboard = lazy(() => import("./pages/CustomerDashboard"));
const CustomerQuotations = lazy(() => import("./pages/CustomerQuotations"));
const CustomerOrders = lazy(() => import("./pages/CustomerOrders"));
const DesignRequest = lazy(() => import("./pages/DesignRequest"));
const MyDesignRequests = lazy(() => import("./pages/MyDesignRequests"));

// Admin Pages
const AdminDashboard = lazy(() => import("./pages/AdminDashboard"));
const AdminDesigners = lazy(() => import("./pages/AdminDesigners"));
const AdminCustomers = lazy(() => import("./pages/AdminCustomers"));
const AdminCategories = lazy(() => import("./pages/AdminCategories"));
const AdminRequests = lazy(() => import("./pages/AdminRequests"));
const AdminAssignments = lazy(() => import("./pages/AdminAssignments"));
const AdminQuotations = lazy(() => import("./pages/AdminQuotations"));
const AdminOrders = lazy(() => import("./pages/AdminOrders"));
const AdminPayments = lazy(() => import("./pages/AdminPayments"));
const AdminProduction = lazy(() => import("./pages/AdminProduction"));

// Designer Pages
const DesignerDashboard = lazy(() => import("./pages/DesignerDashboard"));
const DesignerRequests = lazy(() => import("./pages/DesignerRequests"));
const DesignerProposals = lazy(() => import("./pages/DesignerProposals"));
const DesignerProgress = lazy(() => import("./pages/DesignerProgress"));

function App() {
  return (
    <BrowserRouter>
      <div>
        <nav>
          <h2>Custom Jwellery Design</h2>

          <div>
            <Link to="/">Login</Link>
            <Link to="/register">Register</Link>
          </div>
        </nav>

        <Suspense fallback={<p>Loading page...</p>}>
          <Routes>
            {/* Authentication */}
            <Route path="/" element={<Login />} />
            <Route path="/register" element={<Register />} />

            {/* Customer Pages */}
            <Route
              path="/customer-dashboard"
              element={<CustomerDashboard />}
            />
            <Route path="/design-request" element={<DesignRequest />} />
            <Route path="/my-requests" element={<MyDesignRequests />} />
            <Route
              path="/customer-quotations"
              element={<CustomerQuotations />}
            />
            <Route path="/my-orders" element={<CustomerOrders />} />

            {/* Admin Pages */}
            <Route path="/admin-dashboard" element={<AdminDashboard />} />
            <Route path="/admin-designers" element={<AdminDesigners />} />
            <Route path="/admin-customers" element={<AdminCustomers />} />
            <Route path="/admin-categories" element={<AdminCategories />} />
            <Route path="/admin-requests" element={<AdminRequests />} />
            <Route path="/admin-assignments" element={<AdminAssignments />} />
            <Route path="/admin-quotations" element={<AdminQuotations />} />
            <Route path="/admin-orders" element={<AdminOrders />} />
            <Route path="/admin-payments" element={<AdminPayments />} />
            <Route
              path="/admin-production"
              element={<AdminProduction />}
            />

            {/* Designer Pages */}
            <Route
              path="/designer-dashboard"
              element={<DesignerDashboard />}
            />
            <Route path="/designer-requests" element={<DesignerRequests />} />
            <Route path="/designer-proposals" element={<DesignerProposals />} />
            <Route path="/designer-progress" element={<DesignerProgress />} />
          </Routes>
        </Suspense>
      </div>
    </BrowserRouter>
  );
}

export default App;
