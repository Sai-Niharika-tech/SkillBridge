import { Navigate } from 'react-router-dom';
import { useAuth } from './hooks/useAuth';

import Home from './pages/Home';
import Login from './pages/Login';
import Register from './pages/Register';
import Dashboard from './pages/Dashboard';
import SkillAnalysis from './pages/SkillAnalysis';
import Recommendations from './pages/Recommendations';

function ProtectedRoute({ children }) {
  const { isAuthenticated } = useAuth();
  return isAuthenticated ? children : <Navigate to="/login" replace />;
}

function GuestRoute({ children }) {
  const { isAuthenticated } = useAuth();
  return !isAuthenticated ? children : <Navigate to="/dashboard" replace />;
}

export const routes = [
  { path: '/', element: <Home /> },
  {
    path: '/login',
    element: <GuestRoute><Login /></GuestRoute>,
  },
  {
    path: '/register',
    element: <GuestRoute><Register /></GuestRoute>,
  },
  {
    path: '/dashboard',
    element: <ProtectedRoute><Dashboard /></ProtectedRoute>,
  },
  {
    path: '/analyze',
    element: <ProtectedRoute><SkillAnalysis /></ProtectedRoute>,
  },
  {
    path: '/recommendations/:analysisId',
    element: <ProtectedRoute><Recommendations /></ProtectedRoute>,
  },
  { path: '*', element: <Navigate to="/" replace /> },
];
