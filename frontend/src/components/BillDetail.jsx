import PaymentForm from './PaymentForm';
import { formatDate, formatINR, statusLabel } from '../utils/format';

export default function BillDetail({ detail, busy, onPay, onClose }) {
  const { bill, payments } = detail;
  return (
    <section className="card">
      <div className="row between">
        <h2>{bill.title}</h2>
        <button className="secondary" onClick={onClose}>Close</button>
      </div>
      <p>Due {formatDate(bill.dueDate)} · <span className={`badge ${bill.status}`}>{statusLabel(bill.status)}</span></p>
      <dl className="totals">
        <div><dt>Total bill</dt><dd>{formatINR(bill.totalAmount)}</dd></div>
        <div><dt>Paid so far</dt><dd>{formatINR(bill.paidAmount)}</dd></div>
        <div><dt>Remaining</dt><dd>{formatINR(bill.remainingAmount)}</dd></div>
        <div><dt>Instalments paid</dt><dd>{bill.instalmentsPaid}</dd></div>
      </dl>
      <progress value={bill.paidAmount} max={bill.totalAmount} aria-label="Amount paid" />

      <h3>Instalments towards this bill</h3>
      {payments.length === 0 ? <p>No instalments paid yet.</p> : (
        <div className="table-wrap">
          <table>
            <thead><tr><th>No.</th><th>Date</th><th>Reference</th><th className="num">Amount</th></tr></thead>
            <tbody>
              {payments.map((p) => (
                <tr key={p.instalmentNo}>
                  <td>{p.instalmentNo}</td><td>{formatDate(p.paidAt)}</td>
                  <td>{p.referenceNo}</td><td className="num">{formatINR(p.amount)}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      {bill.remainingAmount > 0
        ? <PaymentForm remaining={bill.remainingAmount} busy={busy} onPay={onPay} />
        : <p className="alert success">This bill is fully paid.</p>}
    </section>
  );
}
