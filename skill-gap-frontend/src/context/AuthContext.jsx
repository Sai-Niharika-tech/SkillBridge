import { createContext, useState, useEffect, useCallback } from 'react';
import { tokenHelper } from '../utils/tokenHelper';
import { authService } from '../services/authService';

export const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [user, setUser] = useState(tokenHelper.getUser());
  const [loading, setLoading] = useState(false);

  const login = useCallback(async (credentials) => {
    const { data } = await authService.login(credentials);
    tokenHelper.setToken(data.token);
    const userData = {
      id: data.userId,
      username: data.username,
      email: data.email,
      fullName: data.fullName,
    };
    tokenHelper.setUser(userData);
    setUser(userData);
    return data;
  }, []);

  const register = useCallback(async (formData) => {
    const { data } = await authService.register(formData);
    tokenHelper.setToken(data.token);
    const userData = {
      id: data.userId,
      username: data.username,
      email: data.email,
      fullName: data.fullName,
    };
    tokenHelper.setUser(userData);
    setUser(userData);
    return data;
  }, []);

  const logout = useCallback(() => {
    tokenHelper.clear();
    setUser(null);
  }, []);

  const isAuthenticated = !!user && !tokenHelper.isTokenExpired();

  return (
    <AuthContext.Provider value={{ user, login, register, logout, isAuthenticated, loading }}>
      {children}
    </AuthContext.Provider>
  );
}
