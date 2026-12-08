# Demo guide and viva notes

Before the demo: run the three SQL scripts again (fresh data), start backend and frontend, and keep two Google accounts ready.

## A. Normal flow
1. Sign in with the **student** account. Header shows "Normal User".
2. Three bills are due: Tuition ₹1,25,000.00 (₹50,000 paid), Hostel ₹45,000.00 (₹25,000 paid in 2 instalments), Library ₹2,500.50 (unpaid).
3. Open Tuition, pay `25000`. Paid, remaining and instalment count update; a new row with a reference appears.
4. Open Library, pay `1000`, then `1500.50`. The bill becomes Paid and leaves the due list.
5. Show the rows: `SELECT * FROM academic_erp.fee_payments ORDER BY bill_id, instalment_no;`
6. Sign out, sign in with the **admin** account: read-only overview of every student's bills.

## B. Exception flows (screen)
| Action | Expected |
|---|---|
| Empty amount, `-5`, `abc`, `10.999`, `0` | Message under the field, nothing sent |
| Amount above the balance | "cannot be more than the remaining balance" |
| Duplicate the tab. Pay a bill fully in tab 1, then pay it in tab 2 | 409 "already fully paid" |
| Sign in with a third Google account (add it as a Google test user) | 403 "not registered" |
| Stop the backend, click Refresh | "Cannot reach the server" |
| Stop MySQL, click Refresh | 503 "database is unavailable" |

## C. Exception flows (server side, proves the backend validates too)
Sign in as the student, open the browser console (F12) and run:
```js
const call = (path, body) => fetch('http://localhost:8080' + path, {
  method: body === undefined ? 'GET' : 'POST',
  headers: { Authorization: 'Bearer ' + sessionStorage.getItem('erp_id_token'), 'Content-Type': 'application/json' },
  body }).then(async r => console.log(r.status, await r.json()));

call('/api/student/bills/1/payments', '{"amount":-10}');      // 400
call('/api/student/bills/1/payments', '{"amount":"abc"}');    // 400
call('/api/student/bills/1/payments', '{}');                  // 400
call('/api/student/bills/1/payments', '{"amount":9999999}');  // 400 overpayment
call('/api/student/bills/xyz');                               // 400
call('/api/student/bills/999');                               // 404
call('/api/student/bills/4');                                 // 404 another student's bill
call('/api/admin/bills');                                     // 403 wrong role
fetch('http://localhost:8080/api/me').then(r => console.log(r.status)); // 401
```
Signed in as admin, the same helper with `call('/api/student/bills')` gives 403.

## D. Where to change the software
| Change | Places |
|---|---|
| Minimum instalment, e.g. ₹500 | `PaymentRequest`, `utils/validateAmount.js` (and decide what happens when less than ₹500 remains) |
| Maximum number of instalments | `StudentFeeService.pay`, show it in `BillDetail.jsx` |
| Payment mode (UPI, card) | alter script, `FeePayment`, `PaymentRequest`, `PaymentResponse`, `BillMapper`, `StudentFeeService`, `api.js`, `PaymentForm.jsx`, `BillDetail.jsx`, design PDF |
| Late fee after due date | `StudentFeeService` and `BillMapper` (remaining amount), `BillSummary`, `BillTable.jsx` |
| New field on a bill | alter and insert scripts, `FeeBill`, `BillSummary`, `BillMapper`, `BillTable.jsx` |
| New role | CHECK constraint, `Role`, `SecurityConfig`, `App.jsx`, a new page and controller |
| Real payment gateway | new service called before saving; add a payment status column and a callback endpoint |
| Frontend address changes | `FRONTEND_ORIGIN`, Google authorised origins, `vite.config.js` |

## E. Likely viva questions
- **Authentication vs authorisation?** Google proves identity; `app_users.role` and `SecurityConfig` decide access.
- **Why is CSRF disabled?** The token is sent in a header that the browser does not attach automatically.
- **How can a student not see another's bill?** The student comes from the verified token, and queries filter by that student's id. No student id is accepted from the client.
- **Two payments at the same moment?** Row lock plus READ_COMMITTED; a unique (bill_id, instalment_no) is a database backstop.
- **Why READ_COMMITTED?** Under MySQL's default REPEATABLE READ, the first plain read fixes a snapshot, so a request that waited for the lock could miss the other instalment.
- **Why BigDecimal and DECIMAL?** float and double cannot represent paise exactly.
- **Why DTOs?** They control what is exposed and avoid lazy-loading and recursion problems.
- **Why not store the paid amount?** It is derived; storing it risks inconsistency. Trade-off: one extra query per bill.
- **Where is dependency injection?** Constructor injection in controllers and services.
- **Validation layers?** React form, `@Valid` on the request, service rules, database constraints.
