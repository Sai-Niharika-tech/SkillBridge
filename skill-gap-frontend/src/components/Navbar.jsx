import { Link, useNavigate, useLocation } from 'react-router-dom';
import { useAuth } from '../hooks/useAuth';
import { LogOut, LayoutDashboard, Zap, User } from 'lucide-react';
import './Navbar.css';

export default function Navbar() {
  const { user, logout, isAuthenticated } = useAuth();
  const navigate = useNavigate();
  const location = useLocation();

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  const isActive = (path) => location.pathname === path;

  return (
    <nav className="navbar">
      <div className="navbar-inner container">
        <Link to="/" className="navbar-brand">
          <div className="brand-icon">
            <Zap size={16} fill="currentColor" />
          </div>
          <span>SkillBridge</span>
        </Link>

        <div className="navbar-links">
          {isAuthenticated ? (
            <>
              <Link to="/dashboard" className={`nav-link ${isActive('/dashboard') ? 'active' : ''}`}>
                <LayoutDashboard size={15} />
                Dashboard
              </Link>
              <Link to="/analyze" className={`nav-link ${isActive('/analyze') ? 'active' : ''}`}>
                <Zap size={15} />
                Analyze
              </Link>
              <div className="nav-divider" />
              <div className="nav-user">
                <div className="user-avatar">
                  {user?.fullName?.[0] || user?.username?.[0] || <User size={14} />}
                </div>
                <span className="user-name">{user?.fullName || user?.username}</span>
              </div>
              <button className="btn btn-ghost btn-sm nav-logout" onClick={handleLogout}>
                <LogOut size={14} />
                Logout
              </button>
            </>
          ) : (
            <>
              <Link to="/login" className="btn btn-ghost btn-sm">Login</Link>
              <Link to="/register" className="btn btn-primary btn-sm">Get Started</Link>
            </>
          )}
        </div>
      </div>
    </nav>
  );
}
