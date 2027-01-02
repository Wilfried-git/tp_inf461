import { Routes, Route, Navigate } from 'react-router-dom'
import LoginIdentify from './pages/LoginIdentify'
import MethodLogin from './pages/MethodLogin'
import Signup from './pages/Signup'
import LoggedIn from './pages/LoggedIn'
import Catalogue from './pages/Catalogue'
import BankDetail from './pages/BankDetail'

export default function App() {
  return (
    <Routes>
      <Route path="/" element={<LoginIdentify />} />
      <Route path="/login/:method" element={<MethodLogin />} />
      <Route path="/inscription" element={<Signup />} />
      <Route path="/catalogue" element={<Catalogue />} />
      <Route path="/catalogue/banque/:code" element={<BankDetail />} />
      <Route path="/espace" element={<LoggedIn />} />
      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  )
}