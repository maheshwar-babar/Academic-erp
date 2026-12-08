# Project context

Paste or attach this file in a future Claude conversation, together with the project ZIP.

## 1. Purpose and scope
Individual mini project for CSE 513-B (Enterprise Software Development).
**Only Use Case 6.1, Student Fee Payment:** "Allow the student to login to the portal and display the students bills which are due. Every student may have a different bill amount or even multiple bills. Allow the student to pay the bill in multiple instalments and track all of them towards the total payment."

Out of scope: fee create/update/delete (6.2), bill history page and receipts (6.3), salary (6.4) and all other use cases. There is no real payment gateway: a payment records an instalment.

Because the deliverables require Admin and Normal User roles, the Admin has one **read-only** screen showing payment progress of all bills. Admin cannot pay, add or edit anything.

Deliverable constraints: individual project; web front end and backend; Google OAuth with RBAC and separate email accounts for the two roles; validation and exception handling (expected errors must not give 500); database design as one PDF (class diagram, OR mapping, create/alter/insert scripts); individual demo and viva. All money is in Indian Rupees. Database is MySQL.

## 2. Technology
Java 17 or newer, Spring Boot 3.5 (Web, Data JPA, Validation, OAuth2 Resource Server), Maven, MySQL 8.0.16 or newer (needed for CHECK constraints), React 18 with Vite 6, Node.js 20 or newer, Google Identity Services.

## 3. Folder structure
```
backend/pom.xml
backend/src/main/resources/application.properties
backend/src/main/java/com/academicerp/fee/
    config/      Google token check, roles, CORS, 401/403 responses
    controller/  REST endpoints
    service/     business rules and entity-to-DTO mapping
    repository/  Spring Data JPA interfaces
    entity/      JPA classes
    dto/         request and response records
    exception/   ApiException and the global handler
frontend/src/
    App.jsx, api.js, main.jsx, styles.css
    pages/       LoginPage, StudentPage, AdminPage
    components/  GoogleLoginButton, BillTable, BillDetail, PaymentForm
    utils/       rupee/date formatting, amount validation
database/        create, alter and insert scripts
docs/            diagrams, database design PDF, demo guide
```

## 4. Database
| Table | Columns |
|---|---|
| app_users | id, email (unique), role (ADMIN/USER) |
| students | id, user_id (FK, unique), roll_number (unique), full_name |
| fee_bills | id, student_id (FK), title, total_amount, due_date |
| fee_payments | id, bill_id (FK), instalment_no, amount, paid_at, reference_no (unique) |

Paid amount, remaining balance, instalment count and status are calculated from fee_payments. Diagrams are in `docs/diagrams/`.

## 5. Application flow
1. React shows the Google button. Google returns an **ID token** (a signed JWT).
2. React keeps it in sessionStorage and sends `Authorization: Bearer <token>` with every call (`src/api.js`).
3. Spring Security verifies signature, expiry, issuer, audience (our client ID) and verified email.
4. The email is looked up in `app_users` to get the role (`SecurityConfig`).
5. Controller, then service, then repository, then MySQL. DTOs go back as JSON.
6. Paying: one transaction locks the bill row (`SELECT ... FOR UPDATE`), adds up earlier instalments, rejects a paid bill or an overpayment, and inserts the instalment. Isolation is READ_COMMITTED so a request that waited for the lock sees the newest instalments.

| Method and path | Who | Result |
|---|---|---|
| GET /api/me | any registered account | name, email, role |
| GET /api/student/bills | USER | own bills with a balance |
| GET /api/student/bills/{id} | USER | one own bill with its instalments |
| POST /api/student/bills/{id}/payments, body `{"amount":"5000.00"}` | USER | 201 and the updated bill |
| GET /api/admin/bills | ADMIN | all bills (read only) |

Errors are JSON: `{"status":400,"message":"...","fieldErrors":{}}`. Codes: 400 invalid input or overpayment, 401 not signed in or expired, 403 wrong role or unregistered account, 404 bill missing or not yours, 405/415 wrong method or content type, 409 already paid or conflicting update, 503 database unavailable.

## 6. Setup

### 6.1 Google OAuth client ID
1. In Google Cloud Console create or select a project.
2. Configure the OAuth consent screen (External). While it is in Testing, add both demo Gmail accounts as test users.
3. Credentials > Create credentials > OAuth client ID > Web application.
4. Authorised JavaScript origins: `http://localhost:5173` and `http://localhost`.
5. Copy the Client ID. No client secret is needed.

### 6.2 MySQL
First edit the two email variables at the top of `database/insert_fee_data.sql` (two different Google accounts: Admin and Student). Then, from the project root:
```
mysql -u root -p
SOURCE database/create_fee_tables.sql;
SOURCE database/alter_fee_tables.sql;
SOURCE database/insert_fee_data.sql;
EXIT;
```
The create script drops and recreates `academic_erp`, so running all three again resets the demo.

### 6.3 Environment configuration
| Variable | Used by | Default |
|---|---|---|
| GOOGLE_CLIENT_ID | backend | required |
| DB_URL | backend | jdbc:mysql://localhost:3306/academic_erp |
| DB_USERNAME | backend | root |
| DB_PASSWORD | backend | empty |
| FRONTEND_ORIGIN | backend | http://localhost:5173 |
| VITE_GOOGLE_CLIENT_ID | frontend/.env | required |
| VITE_API_BASE_URL | frontend/.env | http://localhost:8080 |

### 6.4 Run the backend (terminal 1; needs Maven 3.6.3+)
macOS / Linux:
```
cd backend
export GOOGLE_CLIENT_ID="your-id.apps.googleusercontent.com"
export DB_PASSWORD="your-mysql-password"
mvn spring-boot:run
```
Windows PowerShell:
```
cd backend
$env:GOOGLE_CLIENT_ID="your-id.apps.googleusercontent.com"
$env:DB_PASSWORD="your-mysql-password"
mvn spring-boot:run
```

### 6.5 Run the frontend (terminal 2)
```
cd frontend
cp .env.example .env
npm install
npm run dev
```
(Windows Command Prompt: `copy .env.example .env`.) Put the Client ID in `.env`, then open http://localhost:5173. The first `mvn` and `npm install` runs need internet.

## 7. Verification status when generated
- The full Maven build, Spring Boot start-up, MySQL scripts, real Google login and the Vite build were **not run**: the generating environment had no Spring libraries, no MySQL server and no package downloads.
- Java sources were type-checked against small hand-written stand-ins for the framework classes, and the payment rules and token claim checks were run against in-memory repositories.
- The React code was bundled with esbuild (React 19 available there; the project declares React 18) and tested in Chromium against a mock API and a mock Google button.
- No automated tests are included in the project, and there is no package-lock.json until you run `npm install` (commit it afterwards).

## 8. Possible issues
- `origin_mismatch` or no Google button: check the authorised origins and `frontend/.env`; restart `npm run dev`.
- "Not registered": the signed-in email differs from the one in `app_users`.
- ID tokens expire after about one hour; the app then asks you to sign in again.
- sessionStorage is readable by injected scripts (XSS). React escapes output; a production system could use an HttpOnly cookie session with CSRF protection instead.
