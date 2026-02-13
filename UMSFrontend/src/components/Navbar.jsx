
import React from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

export default function Navbar() {
  const { user, logout } = useAuth();
  const navigate = useNavigate();
  return (
    <nav className="navbar navbar-expand-lg navbar-dark bg-primary">
      <div className="container">
        <Link className="navbar-brand um-nav-brand" to="/">University MS</Link>
        <button className="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#umNav" aria-controls="umNav" aria-expanded="false" aria-label="Toggle navigation">
          <span className="navbar-toggler-icon"></span>
        </button>
        <div className="collapse navbar-collapse" id="umNav">
          <ul className="navbar-nav me-auto mb-2 mb-lg-0">
            {!user&& <li className="nav-item"><Link className="nav-link" to="/">Home</Link></li>}
            {user?.role === 'ADMIN' && <li className="nav-item"><Link className="nav-link" to="/admin">Admin</Link></li>}
            {user?.role === 'STUDENT' && <li className="nav-item"><Link className="nav-link" to="/student">Student</Link></li>}
            {user?.role === 'FACULTY' && <li className="nav-item"><Link className="nav-link" to="/faculty">Faculty</Link></li>}
          </ul>
          <div className="d-flex">
            {!user && (
              <>
                <Link className="btn btn-outline-light me-2" to="/login">Login</Link>
              </>
            )}
            {user && (
              <div className="d-flex align-items-center">
                <span className="text-white me-3">{user.username} ({user.role})</span>
                <button className="btn btn-light" onClick={() => { logout(); navigate('/'); }}>Logout</button>
              </div>
            )}
          </div>
        </div>
      </div>
    </nav>
  )
}
