export interface AuthRequest {
  email: string;
  password: string; // For login/register, this is the password. For refresh, it's the refresh token.
}

export interface AuthResponse {
  accessToken: string;
  refreshToken: string | null; // Can be null for some responses
  user: User; // We'll define the User interface below
}

export interface User {
  id: number;
  email: string;
  firstName: string;
  lastName: string;
  bio?: string;
  location?: string;
  // We won't include password or skills in the frontend user object for security and simplicity
  // But we can add computed properties if needed
  getFullName(): string;
}