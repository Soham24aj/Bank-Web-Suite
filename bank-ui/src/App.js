import { BrowserRouter , Routes , Route} from "react-router-dom";
import "./styles/theme.css";


//Common Imports
import Navbar from "./components/Navbar";
import Footer from "./components/Footer";
import ProtectedRoute from "./routes/ProtectedRoute";
import RoleRoute from "./routes/RoleRoute";

//Authentication Imports
import Login from "./pages/auth/Login";
import Register from "./pages/auth/Register";
import Kyc from "./pages/auth/kyc";

//Customer Imports
import Dashboard from "./pages/customer/Dashboard";
import Profile from "./pages/customer/Profile";
import Loans from "./pages/customer/Loan";
import Transactions from "./pages/customer/Transactions";
import Transfer from "./pages/customer/Transfer";
import LoanApplyForm from "./pages/customer/LoanApplyForm";
import OpenAccount from "./pages/customer/OpenAccount";


//Admin Imports
import AdminDashboard from "./pages/admin/AdminDashboard";
import Users from "./pages/admin/Users";
import KYCApproval from "./pages/admin/KYCApproval";
import Accounts from "./pages/admin/Accounts";

//Footer Imports
import PrivacyPolicy from "./pages/footer/PrivacyPolicy";
import TermsAndConditions from "./pages/footer/TermsAndConditions";
import SecurityPolicy from "./pages/footer/SecurityPolicy";
import Location from "./pages/footer/Location";
import Support from "./pages/footer/Support";

//Service Imports
import Unauthorized from "./routes/Unauthorized";

function App() {
return(
<BrowserRouter>
  <Navbar />
    
    <Routes>
      {/*Authentication Routes*/}
      <Route path="/"element={<Login />} />
      <Route path="/login"element={<Login />} />
      <Route path="/register" element={<Register />} />
      <Route path="kyc" element={<Kyc />} />
      <Route path="/unauthorized" element={<Unauthorized />} />

      {/*Customer Routes*/}
      <Route path="/loans" element={  
      <ProtectedRoute>
        <RoleRoute role="USER">
          <Loans />
        </RoleRoute>
      </ProtectedRoute>} />

      <Route path="open-account" element={
        <OpenAccount />} />

      <Route path="/dashboard" element={
      <ProtectedRoute>
        <RoleRoute role="USER">
          <Dashboard />
        </RoleRoute>
      </ProtectedRoute>}/>

      <Route path="/transactions" element={
      <ProtectedRoute>
        <RoleRoute role="USER">
          <Transactions />
        </RoleRoute>
      </ProtectedRoute>}/>

      <Route path="/transfer" element={
        <ProtectedRoute>
          <RoleRoute role="USER">
            <Transfer />
          </RoleRoute>
      </ProtectedRoute>}/>

      <Route path="/profile" element={
      <ProtectedRoute>
        <RoleRoute role="USER">
         <Profile />
        </RoleRoute>
      </ProtectedRoute>}/>
      
      <Route path="/loans/:type/apply" element={
        <ProtectedRoute>
          <RoleRoute role="USER">
            <LoanApplyForm />
          </RoleRoute  >
        </ProtectedRoute>} />


    
    {/*Admin Routes*/}
      <Route path="/admin/dashboard" element={
        <ProtectedRoute>
          <RoleRoute role="ADMIN">
            <AdminDashboard />
          </RoleRoute>
        </ProtectedRoute>}/>

      <Route path="/admin/users" element={
        <ProtectedRoute>
          <RoleRoute role="ADMIN">
        <Users />
      </RoleRoute>
      </ProtectedRoute>}/>

      <Route path="/admin/kyc-approval" element={
        <ProtectedRoute>
          <RoleRoute role="ADMIN">
            <KYCApproval />
          </RoleRoute>
        </ProtectedRoute>}/>

      <Route path="/admin/accounts" element={
        <ProtectedRoute>
          <RoleRoute role="ADMIN">
            <Accounts />
          </RoleRoute>
        </ProtectedRoute>}/>

      {/*Footer Routes*/}
      <Route path="/privacy" element={
        <PrivacyPolicy />}/>

      <Route path="/terms" element={
        <TermsAndConditions />}/> 

      <Route path="/security" element={
        <SecurityPolicy />}/>

      <Route path="/location" element={
        <Location />}/>

      <Route path="/support" element={
        <Support />}/>

    </Routes>

  <Footer/>
</BrowserRouter>
  );
}

export default App;
