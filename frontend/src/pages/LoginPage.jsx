import GoogleLoginButton from '../components/GoogleLoginButton';

export default function LoginPage({ onToken, error, loading }) {
  return (
    <main className="card login">
      <h1>Academic ERP</h1>
      <p>Student Fee Payment</p>
      {error && <p className="alert error" role="alert">{error}</p>}
      {loading ? <p>Signing in…</p> : <GoogleLoginButton onToken={onToken} />}
    </main>
  );
}
