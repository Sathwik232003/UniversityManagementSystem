
import React from 'react'
import { Link } from 'react-router-dom'

export default function Home() {
  return (
    <div className="row g-4">
      <div className="col-12">
        <div className="p-5 bg-white um-card">
          <h1 className="um-title">Welcome to University Management System</h1>
          <p className="um-subtitle">Login or register to get started. Register a User first, then re-register as Student or Faculty using the displayed <strong>userId</strong>. Admins do not re-register.</p>
          <div className="d-flex flex-wrap gap-2 mt-3">
            <Link to="/login" className="btn btn-primary um-btn">Login</Link>
            <Link to="/register-user" className="btn btn-outline-primary um-btn">User Register</Link>
            {/* <Link to="/register-student" className="btn btn-outline-success um-btn">Student Register</Link>
            <Link to="/register-faculty" className="btn btn-outline-warning um-btn">Faculty Register</Link> */}
          </div>
        </div>
      </div>
    </div>
  )
}
