
import React, { useState } from 'react'
import { api } from '../services/api'

export default function RegisterUser() {
  const [form, setForm] = useState({ username: '', password: '', email: '', role: '', status: '' })
  const [message, setMessage] = useState('')
  const [userId, setUserId] = useState(null)
  const [error, setError] = useState('')

  async function onSubmit(e) {
    e.preventDefault()
    setMessage(''); setError('')
    try {
      
        const res = await api.registerUser(form);
// res should be { id: <number>, username, ... } or { message, userId }
console.log(res);
        const uid = res?.id ?? res?.userId;
        if (uid != null) {
        setUserId(uid);
        setMessage('User registration successful. Your userId is shown below. Please register for your role (Student / Faculty).');
      } else {
      setMessage('User registration successful. Could not resolve userId automatically.');
}

    } catch (err) { setError(err.message) }
  }

  return (
    <div className="row justify-content-center">
      <div className="col-md-8">
        <div className="um-card p-4">
          <h3>Register User</h3>
          <form onSubmit={onSubmit}>
            <div className="row g-3">
              <div className="col-md-6">
                <label className="form-label">Username</label>
                <input className="form-control" value={form.username} onChange={e=>setForm({...form, username: e.target.value})} required />
              </div>
              <div className="col-md-6">
                <label className="form-label">Email</label>
                <input type="email" className="form-control" value={form.email} onChange={e=>setForm({...form, email: e.target.value})} required />
              </div>
              <div className="col-md-6">
                <label className="form-label">Password</label>
                <input type="password" className="form-control" value={form.password} onChange={e=>setForm({...form, password: e.target.value})} required />
              </div>
              <div className="col-md-3">
                <label className="form-label">Role</label>
                <select className="form-select" value={form.role} onChange={e=>setForm({...form, role: e.target.value})} required>
                  <option value="">Select Role</option>
                  <option value="STUDENT">STUDENT</option>
                  <option value="FACULTY">FACULTY</option>
                </select>
              </div>
              <div className="col-md-3">
                <label className="form-label">Status</label>
                <input className="form-control" value={form.status} onChange={e=>setForm({...form, status: e.target.value})} placeholder="e.g., ACTIVE" required />
              </div>
            </div>
            <button className="btn btn-success mt-3">Register</button>
          </form>
          {error && <div className="alert alert-danger mt-3">{error}</div>}
          {message && <div className="alert alert-info mt-3">{message}</div>}
          {userId !== null && (
            <div className="alert alert-primary mt-3">
              <strong>Your User ID:</strong> {userId}
            </div>
          )}
        </div>
      </div>
    </div>
  )
}
