import { AuthResponse, AuthRequest } from '../types/auth.types';

const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080/api';

export class AuthService {
  static async register(request: AuthRequest): Promise<AuthResponse> {
    const response = await fetch(`${API_URL}/auth/register`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(request),
    });

    if (!response.ok) {
      const error = await response.text();
      throw new Error(error || 'Registration failed');
    }

    return response.json();
  }

  static async login(request: AuthRequest): Promise<AuthResponse> {
    const response = await fetch(`${API_URL}/auth/login`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(request),
    });

    if (!response.ok) {
      const error = await response.text();
      throw new Error(error || 'Login failed');
    }

    return response.json();
  }

  static async refresh(refreshToken: string): Promise<{ accessToken: string }> {
    const response = await fetch(`${API_URL}/auth/refresh`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({ email: '', password: refreshToken }), // Using password field for refresh token
    });

    if (!response.ok) {
      const error = await response.text();
      throw new Error(error || 'Token refresh failed');
    }

    return response.json();
  }

  static storeToken(token: string): void {
    localStorage.setItem('access_token', token);
  }

  static getToken(): string | null {
    return localStorage.getItem('access_token');
  }

  static storeRefreshToken(token: string): void {
    localStorage.setItem('refresh_token', token);
  }

  static getRefreshToken(): string | null {
    return localStorage.getItem('refresh_token');
  }

  static clearTokens(): void {
    localStorage.removeItem('access_token');
    localStorage.removeItem('refresh_token');
  }

  static isAuthenticated(): boolean {
    return !!this.getToken();
  }
}