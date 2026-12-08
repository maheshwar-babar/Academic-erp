import { formatDate, formatINR, statusLabel } from '../utils/format';

/** Used by both roles. A student gets a "View / Pay" button; an admin sees student columns. */
export default function BillTable({ bills, onSelect, showStudent = false }) {
  return (
    <div className="table-wrap">
      <table>
        <thead>
          <tr>
            {showStudent && <th>Student</th>}
            <th>Bill</th>
            <th>Due date</th>
            <th className="num">Total</th>
            <th className="num">Paid</th>
            <th className="num">Remaining</th>
            <th className="num">Instalments</th>
            <th>Status</th>
            {onSelect && <th />}
          </tr>
        </thead>
        <tbody>
          {bills.map((bill) => (
            <tr key={bill.id}>
              {showStudent && <td>{bill.studentName}<br /><small>{bill.rollNumber}</small></td>}
              <td>{bill.title}</td>
              <td>{formatDate(bill.dueDate)}</td>
              <td className="num">{formatINR(bill.totalAmount)}</td>
              <td className="num">{formatINR(bill.paidAmount)}</td>
              <td className="num">{formatINR(bill.remainingAmount)}</td>
              <td className="num">{bill.instalmentsPaid}</td>
              <td><span className={`badge ${bill.status}`}>{statusLabel(bill.status)}</span></td>
              {onSelect && <td><button onClick={() => onSelect(bill.id)}>View / Pay</button></td>}
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
