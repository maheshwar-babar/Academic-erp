import { useCallback, useEffect, useState } from 'react';
import { getBill, getDueBills, payBill } from '../api';
import BillDetail from '../components/BillDetail';
import BillTable from '../components/BillTable';
import { formatINR } from '../utils/format';

export default function StudentPage({ token, onAuthError }) {
  const [bills, setBills] = useState(null);
  const [detail, setDetail] = useState(null);
  const [error, setError] = useState('');
  const [message, setMessage] = useState('');
  const [busy, setBusy] = useState(false);

  const fail = useCallback((err) => {
    if (err.status === 401) onAuthError(err.message);
    else setError(err.message);
  }, [onAuthError]);

  const loadBills = useCallback(async () => {
    try {
      setBills(await getDueBills(token));
    } catch (err) {
      fail(err);
    }
  }, [token, fail]);

  useEffect(() => { loadBills(); }, [loadBills]);

  async function open(id) {
    setError('');
    setMessage('');
    try {
      setDetail(await getBill(token, id));
    } catch (err) {
      setDetail(null);
      fail(err);
    }
  }

  /** Returns true on success so that the form can clear itself. */
  async function pay(amount) {
    const id = detail.bill.id;
    setBusy(true);
    setError('');
    setMessage('');
    try {
      setDetail(await payBill(token, id, amount));
      setMessage(`Instalment of ${formatINR(Number(amount))} paid successfully.`);
      await loadBills();
      return true;
    } catch (err) {
      fail(err);
      // The bill may have changed (for example paid from another tab), so reload it.
      if (err.status === 400 || err.status === 409) {
        try { setDetail(await getBill(token, id)); } catch (e) { fail(e); }
        await loadBills();
      }
      return false;
    } finally {
      setBusy(false);
    }
  }

  const totalDue = (bills || []).reduce((sum, b) => sum + b.remainingAmount, 0);

  return (
    <main>
      {error && <p className="alert error" role="alert">{error}</p>}
      {message && <p className="alert success" role="status">{message}</p>}
      <section className="card">
        <div className="row between">
          <h2>Bills due</h2>
          <button className="secondary" onClick={() => { setError(''); loadBills(); }}>Refresh</button>
        </div>
        {bills === null && !error && <p>Loading…</p>}
        {bills?.length === 0 && <p>You have no bills due.</p>}
        {bills?.length > 0 && (
          <>
            <p>Total amount due: <strong>{formatINR(totalDue)}</strong></p>
            <BillTable bills={bills} onSelect={busy ? () => {} : open} />
          </>
        )}
      </section>
      {detail && (
        <BillDetail key={detail.bill.id} detail={detail} busy={busy} onPay={pay}
                    onClose={() => setDetail(null)} />
      )}
    </main>
  );
}
