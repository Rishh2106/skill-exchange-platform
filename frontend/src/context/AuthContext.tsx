import React, { createContext, useContext, useState, useEffect } from 'react';
import { AuthService } from '../services/auth.service';
import { AuthResponse } from '../types/auth.types';

interface AuthContextProps {
  user: AuthResponse['user'] | null;
  loading: boolean;
  login: (email: string, password: string) => Promise<void>;
  register: (email: string, password: string, firstName: string, lastName: string) => Promise<void>;
  logout: () => void;
}

const AuthContext = createContext<AuthContextProps | undefined>(undefined);

export const useAuth = () => {
  const context = useContext(AuthContext);
  if (!context) {
    throw new Error('useAuth must be used within an AuthProvider');
  }
  return context;
};

export const AuthProvider = ({ children }: { children: React.ReactNode }) => {
  const [user, setUser] = useState<AuthResponse['user'] | null>(null);
  const [loading, setLoading] = useState<boolean>(true);

  useEffect(() => {
    // Check if there's a token in localStorage and try to refresh or get user data
    const token = AuthService.getToken();
    if (token) {
      // In a real app, we would decode the token or fetch user data
      // For now, we'll just set a dummy user
      setUser({ id: 1, email: 'test@example.com', firstName: 'Test', lastName: User, getFullName: () => 'Test User' });
    }
    setLoading(false);
  }, []);

  const login = async (email: string, password: string) => {
    setLoading(true);
    try {
      const response = await AuthService.login({ email, password });
      setUser(response.user);
      AuthService.storeToken(response.accessToken);
      AuthService.storeRefreshToken(response.refreshToken || '');
    } finally {
      setLoading(false);
    }
  };

  const register = async (email: string, password: string, firstName: string, lastName: string) => {
    setLoading(true);
    try {
      const response = await AuthService.register({ email, password });
      setUser(response.user);
      AuthService.storeToken(response.accessToken);
      AuthService.storeRefreshToken(response.refreshToken || '');
    } finally {
      setLoading(false);
    }
  };

  const logout = () => {
    setUser(null);
    AuthService.clearTokens();
  };

  if (loading) {
    return <div>Loading...</div>;
  }

  return (
    <AuthContext.Provider value={{ user, loading, login, register, logout }}>
      {children}
    </AuthContext.Provider>
  );
};