// import React, { useState } from 'react'
// import { useNavigate } from 'react-router-dom'
// import { useAuth } from '../context/AuthContext'

// export default function Login() {
//   const [form, setForm] = useState({ username: '', password: '' })
//   const [busy, setBusy] = useState(false)
//   const [error, setError] = useState('')
//   const navigate = useNavigate()
//   const { login } = useAuth()

//   async function onSubmit(e) {
//     e.preventDefault()
//     setBusy(true); setError('')
//     try {
//       const info = await login(form)
//       if (info.role === 'ADMIN') navigate('/admin')
//       else if (info.role === 'STUDENT') navigate('/student')
//       else if (info.role === 'FACULTY') navigate('/faculty')
//       else navigate('/')
//     } catch (err) { setError(err.message) } finally { setBusy(false) }
//   }

//   return (
//     <div className="row justify-content-center">
//       <div className="col-md-6">
//         <div className="um-card p-4">
//           <h3>Login</h3>
//           <form onSubmit={onSubmit}>
//             <div className="mb-3">
//               <label className="form-label">Username</label>
//               <input className="form-control" value={form.username} onChange={e=>setForm({...form, username: e.target.value})} required />
//             </div>
//             <div className="mb-3">
//               <label className="form-label">Password</label>
//               <input type="password" className="form-control" value={form.password} onChange={e=>setForm({...form, password: e.target.value})} required />
//             </div>
//             {error && <div className="alert alert-danger">{error}</div>}
//             <button className="btn btn-primary" disabled={busy}>{busy? 'Signing in...' : 'Login'}</button>
//           </form>
//         </div>
//       </div>
//     </div>
//   )
// }

import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";

export default function Login() {
  const [form, setForm] = useState({ username: "", password: "", role: "" }); // role added
  const [busy, setBusy] = useState(false);
  const [error, setError] = useState("");
  const navigate = useNavigate();
  const { login } = useAuth();

  async function onSubmit(e) {
    e.preventDefault();
    setBusy(true);
    setError("");
    try {
      // Role is a formality: do NOT send it to the backend
      const info = await login({
        username: form.username,
        password: form.password,
      });
      console.log(info);
      // Navigate based on role returned by backend (unchanged logic)
      if (info.role === "ADMIN") navigate("/admin");
      else if (info.role === "STUDENT") navigate("/student");
      else if (info.role === "FACULTY") navigate("/faculty");
      else navigate("/");
    } catch (err) {
      setError(err.message);
    } finally {
      setBusy(false);
    }
  }

  return (
    <div className="row justify-content-center">
      <div className="col-md-6">
        <div className="um-card p-4">
          <h3>Login</h3>
          <form onSubmit={onSubmit}>
            <div className="mb-3">
              <label className="form-label" htmlFor="username">
                Username
              </label>
              <input
                id="username"
                className="form-control"
                value={form.username}
                onChange={(e) => setForm({ ...form, username: e.target.value })}
                required
              />
            </div>

            <div className="mb-3">
              <label className="form-label" htmlFor="password">
                Password
              </label>
              <input
                id="password"
                type="password"
                className="form-control"
                value={form.password}
                onChange={(e) => setForm({ ...form, password: e.target.value })}
                required
              />
            </div>

            {/* Formality role dropdown (required, but no backend effect) */}
            <div className="mb-3">
              <label className="form-label" htmlFor="role">
                Role
              </label>
              <select
                id="role"
                className="form-select"
                value={form.role}
                onChange={(e) => setForm({ ...form, role: e.target.value })}
                required
              >
                <option value="" disabled>
                  Select role
                </option>
                <option value="STUDENT">STUDENT</option>
                <option value="ADMIN">ADMIN</option>
                <option value="FACULTY">FACULTY</option>
              </select>
            </div>

            {error && <div className="alert alert-danger">{error}</div>}

            <button className="btn btn-primary" disabled={busy}>
              {busy ? "Signing in..." : "Login"}
            </button>
          </form>
        </div>
      </div>
    </div>
  );
}
