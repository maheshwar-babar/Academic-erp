import { useCallback, useEffect, useState } from 'react';
import { getCurrentUser } from './api';
import AdminPage from './pages/AdminPage';
import LoginPage from './pages/LoginPage';
import StudentPage from './pages/StudentPage';

const TOKEN_KEY = 'erp_id_token';

export default function App() {
  const [token, setToken] = useState(() => sessionStorage.getItem(TOKEN_KEY));
  const [user, setUser] = useState(null);
  const [error, setError] = useState('');

  const signOut = useCallback((reason = '') => {
    sessionStorage.removeItem(TOKEN_KEY);
    window.google?.accounts?.id?.disableAutoSelect();
    setToken(null);
    setUser(null);
    setError(reason);
  }, []);

  const signIn = useCallback((newToken) => {
    sessionStorage.setItem(TOKEN_KEY, newToken);
    setError('');
    setToken(newToken);
  }, []);

  // Ask the backend who we are. The role always comes from the server.
  useEffect(() => {
    if (!token) return undefined;
    let cancelled = false;
    getCurrentUser(token)
      .then((u) => { if (!cancelled) setUser(u); })
      .catch((err) => { if (!cancelled) signOut(err.message); });
    return () => { cancelled = true; };
  }, [token, signOut]);

  if (!token || !user) {
    return <LoginPage onToken={signIn} error={error} loading={Boolean(token)} />;
  }

  const Page = user.role === 'ADMIN' ? AdminPage : StudentPage;
  return (
    <div className="container">
      <header className="row between">
        <div>
          <h1>Academic ERP – Fee Payment</h1>
          <p>{user.name}{user.rollNumber && ` (${user.rollNumber})`} · {user.email} · {user.role === 'ADMIN' ? 'Admin' : 'Normal User'}</p>
        </div>
        <button className="secondary" onClick={() => signOut()}>Sign out</button>
      </header>
      <Page token={token} onAuthError={signOut} />
    </div>
  );
}
