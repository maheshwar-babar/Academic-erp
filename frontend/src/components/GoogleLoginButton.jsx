import { useEffect, useRef, useState } from 'react';

const CLIENT_ID = import.meta.env.VITE_GOOGLE_CLIENT_ID;

/** Shows the official "Sign in with Google" button and passes the ID token to the app. */
export default function GoogleLoginButton({ onToken }) {
  const holder = useRef(null);
  const [error, setError] = useState('');

  useEffect(() => {
    if (!CLIENT_ID) {
      setError('VITE_GOOGLE_CLIENT_ID is not set. See frontend/.env.example.');
      return undefined;
    }
    let attempts = 0;
    const timer = setInterval(() => {
      if (window.google?.accounts?.id) {
        clearInterval(timer);
        window.google.accounts.id.initialize({
          client_id: CLIENT_ID,
          callback: (result) => onToken(result.credential),
        });
        window.google.accounts.id.renderButton(holder.current, { theme: 'outline', size: 'large' });
      } else if (++attempts > 50) {
        clearInterval(timer);
        setError('Google Sign-In could not be loaded. Check your internet connection and reload.');
      }
    }, 100);
    return () => clearInterval(timer);
  }, [onToken]);

  return (
    <>
      <div ref={holder} />
      {error && <p className="alert error" role="alert">{error}</p>}
    </>
  );
}
