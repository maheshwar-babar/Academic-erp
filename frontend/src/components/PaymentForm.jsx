import { useState } from 'react';
import { validateAmount } from '../utils/validateAmount';
import { formatINR } from '../utils/format';

export default function PaymentForm({ remaining, busy, onPay }) {
  const [amount, setAmount] = useState('');
  const [error, setError] = useState('');

  async function submit(event) {
    event.preventDefault();
    const problem = validateAmount(amount, remaining);
    setError(problem);
    if (problem) return;
    if (await onPay(amount.trim())) setAmount('');
  }

  return (
    <form onSubmit={submit} noValidate>
      <label htmlFor="amount">Instalment amount (₹)</label>
      <div className="row">
        <input id="amount" inputMode="decimal" value={amount} disabled={busy}
               placeholder={`Up to ${formatINR(remaining)}`}
               onChange={(e) => { setAmount(e.target.value); setError(''); }} />
        <button type="submit" disabled={busy}>{busy ? 'Processing…' : 'Pay'}</button>
      </div>
      {error && <p className="field-error" role="alert">{error}</p>}
      <p><small>Demo payment: the instalment is recorded, no real money is transferred.</small></p>
    </form>
  );
}
