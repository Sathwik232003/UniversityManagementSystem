import React, { createContext, useContext, useEffect, useMemo, useState } from 'react';
import { api } from '../services/api';
 
const AuthContext = createContext();
 
export function AuthProvider({ children }) {
  const [user, setUser] = useState(() => {
    const saved = localStorage.getItem('ums_user');
    return saved ? JSON.parse(saved) : null;
  });
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);
 
  async function login({ username, password }) {
    setLoading(true); setError(null);
    try {
      await api.login({ username, password });
      const users = await api.getAllUsers();
      const me = (users || []).find(u => u?.username === username);
      if (!me) throw new Error('User not found in /api/university/users after login.');
      const info = { userId: me.id || me.userId || me._id, username: me.username, role: me.role || me.userRole || 'USER', status: me.status, email: me.email };
      setUser(info);
      localStorage.setItem('ums_user', JSON.stringify(info));
      return info;
    } catch (e) {
      setError(e.message);
      throw e;
    } finally { setLoading(false); }
  }
 
  function logout() {
    api.logout();
    setUser(null);
  }
 
  const value = useMemo(() => ({ user, setUser, login, logout, loading, error }), [user, loading, error]);
  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}
 
export function useAuth() { return useContext(AuthContext); }