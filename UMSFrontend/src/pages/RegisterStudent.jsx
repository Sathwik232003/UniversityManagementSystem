
import React, { useState } from 'react'
import { api } from '../services/api'

export default function RegisterStudent() {
  // Fixed dropdown values (ID - CODE)
  const departments = [
    { id: 1, code: 'CSE' },
    { id: 2, code: 'EEE' },
    { id: 3, code: 'CIVIL' },
    { id: 4, code: 'MECH' },
    { id: 5, code: 'MBA' },
  ]

  const [form, setForm] = useState({
    rollNumber: '', firstName: '', lastName: '', dateOfBirth: '', admissionyear: '',
    phoneNumber: '', email: '', departmentId: '', userId: ''
  })
  const [message, setMessage] = useState('')
  const [error, setError] = useState('')

  async function onSubmit(e) {
    e.preventDefault()
    setMessage(''); setError('')
    try {
     // console.log(form);
      await api.createStudent({
        
        rollNumber:String(form.rollNumber),
        firstName:String(form.firstName),
        lastName:String(form.lastName),
        dateOfBirth:String(form.dateOfBirth),
        admissionyear:Number(form.admissionyear),
        phoneNumber:String(form.phoneNumber),
        email:String(form.email),
        
      
        departmentId: Number(form.departmentId),
        userId: Number(form.userId),
        
      })
      console.log(form);
      setMessage('Student registered successfully. You can now login and access Student page.')
    } catch (err) { setError(err.message) }
  }

  return (
    <div className="row justify-content-center">
      <div className="col-lg-10">
        <div className="um-card p-4">
          <h3>Register Student</h3>
          <p className="text-muted">Make sure you already have a <strong>User</strong> account. Use your displayed <strong>userId</strong> below.</p>
          <form onSubmit={onSubmit}>
            <div className="row g-3">
              <div className="col-md-4">
                <label className="form-label">Roll Number</label>
                <input className="form-control" value={form.rollNumber} onChange={e=>setForm({...form, rollNumber: e.target.value})} required />
              </div>
              <div className="col-md-4">
                <label className="form-label">First Name</label>
                <input className="form-control" value={form.firstName} onChange={e=>setForm({...form, firstName: e.target.value})} required />
              </div>
              <div className="col-md-4">
                <label className="form-label">Last Name</label>
                <input className="form-control" value={form.lastName} onChange={e=>setForm({...form, lastName: e.target.value})} required />
              </div>
              <div className="col-md-4">
                <label className="form-label">Date of Birth</label>
                <input type="date" className="form-control" value={form.dateOfBirth} onChange={e=>setForm({...form, dateOfBirth: e.target.value})} required />
              </div>
              <div className="col-md-4">
                <label className="form-label">Admission Year</label>
                <input type="number" className="form-control" value={form.admissionyear} onChange={e=>setForm({...form, admissionyear: e.target.value})} required />
              </div>
              <div className="col-md-4">
                <label className="form-label">Phone Number</label>
                <input className="form-control" value={form.phoneNumber} onChange={e=>setForm({...form, phoneNumber: e.target.value})} required />
              </div>
              <div className="col-md-6">
                <label className="form-label">Email</label>
                <input type="email" className="form-control" value={form.email} onChange={e=>setForm({...form, email: e.target.value})} required />
              </div>
              <div className="col-md-3">
                <label className="form-label">Department (ID - Code)</label>
                <select
                  className="form-select"
                  value={form.departmentId}
                  onChange={e=>setForm({...form, departmentId: e.target.value})}
                  required
                >
                  <option value="">Select...</option>
                  {departments.map(d => (
                    <option key={d.id} value={d.id}>{d.id} - {d.code}</option>
                  ))}
                </select>
              </div>
              <div className="col-md-3">
                <label className="form-label">User ID</label>
                <input type="number" className="form-control" value={form.userId} onChange={e=>setForm({...form, userId: e.target.value})} required />
              </div>
            </div>
            <button className="btn btn-success mt-3">Register Student</button>
          </form>
          {error && <div className="alert alert-danger mt-3">{error}</div>}
          {message && <div className="alert alert-info mt-3">{message}</div>}
        </div>
      </div>
    </div>
  )
}
