import { useAuth } from './context/AuthContext';
import { useState } from 'react';
import reactLogo from './assets/react.svg';
import viteLogo from './assets/vite.svg';
import './App.css';

function App() {
  const { user, loading, login, register, logout } = useAuth();
  const [showLogin, setShowLogin] = useState(true);
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [firstName, setFirstName] = useState('');
  const [lastName, setLastName] = useState('');

  if (loading) {
    return <div className="app">Loading...</div>;
  }

  const handleLogin = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      await login(email, password);
      // Reset form
      setEmail('');
      setPassword('');
    } catch (err) {
      alert('Login failed: ' + err);
    }
  };

  const handleRegister = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      await register(email, password, firstName, lastName);
      // Reset form
      setEmail('');
      setPassword('');
      setFirstName('');
      setLastName('');
    } catch (err) {
      alert('Registration failed: ' + err);
    }
  };

  return (
    <div className="app">
      <header className="app-header">
        <h1>Skill Exchange Platform</h1>
        {user ? (
          <div className="user-info">
            <p>Welcome, {user.getFullName()}!</p>
            <button onClick={logout}>Logout</button>
          </div>
        ) : (
          <>
            <h2>{showLogin ? 'Login' : 'Register'}</h2>
            <form onSubmit={showLogin ? handleLogin : handleRegister}>
              <div>
                <label>Email:</label>
                <input
                  type="email"
                  value={email}
                  onChange={(e) => setEmail(e.target.value)}
                  required
                />
              </div>
              <div>
                <label>Password:</label>
                <input
                  type="password"
                  value={password}
                  onChange={(e) => setPassword(e.target.value)}
                  required
                />
              </div>
              {!showLogin && (
                <>
                  <div>
                    <label>First Name:</label>
                    <input
                      type="text"
                      value={firstName}
                      onChange={(e) => setFirstName(e.target.value)}
                      required
                    />
                  </div>
                  <div>
                    <label>Last Name:</label>
                    <input
                      type="text"
                      value={lastName}
                      onChange={(e) => setLastName(e.target.value)}
                      required
                    />
                  </div>
                </>
              )}
              <button type="submit">{showLogin ? 'Login' : 'Register'}</button>
              <button type="button" onClick={() => setShowLogin(!showLogin)}>
                {showLogin ? 'Register' : 'Login'}
              </button>
            </form>
          </>
        )}
      </header>

      <main>
        {user ? (
          <div className="main-content">
            <h2>Dashboard</h2>
            <p>Welcome to your skill exchange dashboard!</p>
            {/* TODO: Add skill management, matching, etc. */}
          </div>
        ) : null}
      </main>
    </div>
  );
}

export default App;