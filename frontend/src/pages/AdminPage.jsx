import { useEffect, useState } from 'react';
import { getAllBills } from '../api';
import BillTable from '../components/BillTable';

export default function AdminPage({ token, onAuthError }) {
  const [bills, setBills] = useState(null);
  const [error, setError] = useState('');

  useEffect(() => {
    getAllBills(token)
      .then(setBills)
      .catch((err) => (err.status === 401 ? onAuthError(err.message) : setError(err.message)));
  }, [token, onAuthError]);

  return (
    <main className="card">
      <h2>Fee payment overview (read only)</h2>
      {error && <p className="alert error" role="alert">{error}</p>}
      {bills === null && !error && <p>Loading…</p>}
      {bills?.length === 0 && <p>There are no bills.</p>}
      {bills?.length > 0 && <BillTable bills={bills} showStudent />}
    </main>
  );
}
