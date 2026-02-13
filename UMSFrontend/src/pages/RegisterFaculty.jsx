
import React, { useState } from 'react'
import { api } from '../services/api'

export default function RegisterFaculty() {
  // Fixed dropdown values (ID - CODE)
  const departments = [
    { id: 1, code: 'CSE' },
    { id: 2, code: 'EEE' },
    { id: 3, code: 'CIVIL' },
    { id: 4, code: 'MECH' },
    { id: 5, code: 'MBA' },
  ]

  const [form, setForm] = useState({
    employeeId: '', name: '', designation: '', joiningDate: '',
    phone: '', email: '', departmentId: '', userId: ''
  })
  const [message, setMessage] = useState('')
  const [error, setError] = useState('')

  async function onSubmit(e) {
    e.preventDefault()
    setMessage(''); setError('')
    try {
      await api.createFaculty({
        ...form,
        departmentId: Number(form.departmentId), // <-- numeric submit
        userId: Number(form.userId)
      })
      setMessage('Faculty registered successfully. You can now login and access Faculty page.')
    } catch (err) {
      setError(err.message)
    }
  }

  return (
    <div className="row justify-content-center">
      <div className="col-lg-10">
        <div className="um-card p-4">
          <h3>Register Faculty</h3>
          <p className="text-muted">
            Make sure you already have a <strong>User</strong> account. Use your displayed <strong>userId</strong> below.
          </p>

          <form onSubmit={onSubmit}>
            <div className="row g-3">
              <div className="col-md-3">
                <label className="form-label">Employee ID</label>
                <input
                  className="form-control"
                  value={form.employeeId}
                  onChange={e => setForm({ ...form, employeeId: e.target.value })}
                  required
                />
              </div>

              <div className="col-md-3">
                <label className="form-label">Name</label>
                <input
                  className="form-control"
                  value={form.name}
                  onChange={e => setForm({ ...form, name: e.target.value })}
                  required
                />
              </div>

              <div className="col-md-3">
                <label className="form-label">Designation</label>
                <input
                  className="form-control"
                  value={form.designation}
                  onChange={e => setForm({ ...form, designation: e.target.value })}
                  required
                />
              </div>

              <div className="col-md-3">
                <label className="form-label">Joining Date</label>
                <input
                  type="date"
                  className="form-control"
                  value={form.joiningDate}
                  onChange={e => setForm({ ...form, joiningDate: e.target.value })}
                  required
                />
              </div>

              <div className="col-md-4">
                <label className="form-label">Phone</label>
                <input
                  className="form-control"
                  value={form.phone}
                  onChange={e => setForm({ ...form, phone: e.target.value })}
                  required
                />
              </div>

              <div className="col-md-4">
                <label className="form-label">Email</label>
                <input
                  type="email"
                  className="form-control"
                  value={form.email}
                  onChange={e => setForm({ ...form, email: e.target.value })}
                  required
                />
              </div>

              <div className="col-md-2">
                <label className="form-label">Department (ID - Code)</label>
                <select
                  className="form-select"
                  value={form.departmentId}
                  onChange={e => setForm({ ...form, departmentId: e.target.value })}
                  required
                >
                  <option value="">Select...</option>
                  {departments.map(d => (
                    <option key={d.id} value={d.id}>
                      {d.id} - {d.code}
                    </option>
                  ))}
                </select>
              </div>

              <div className="col-md-2">
                <label className="form-label">User ID</label>
                <input
                  type="number"
                  className="form-control"
                  value={form.userId}
                  onChange={e => setForm({ ...form, userId: e.target.value })}
                  required
                />
              </div>
            </div>

            <button className="btn btn-warning mt-3">Register Faculty</button>
          </form>

          {error && <div className="alert alert-danger mt-3">{error}</div>}
          {message && <div className="alert alert-info mt-3">{message}</div>}
        </div>
      </div>
    </div>
  )
}

