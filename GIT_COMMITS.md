# Git commit plan

Unzip both archives side by side. Work inside `academic-erp-empty`; copy files from `academic-erp-complete` into **the same relative path**. A folder ending in `/` means copy all files inside it. Show hidden files so that `.env.example` is visible. Never commit `.env`.

Notes: stages 2 to 9 build up the backend (`mvn compile` in `backend` should work after each; run the app after stage 9). Stages 10 to 13 build the frontend, which runs after stage 13.

Before committing stage 1, edit nothing secret into the scripts. If you have already put your real email addresses in `insert_fee_data.sql`, restore the placeholders first if the repository will be public.

## Commit 0: initialise the repository

Files: the ones already in the empty project.

```
cd academic-erp-empty
git init
git add .
git commit -m "chore: add empty project structure"
```

## Commit 1: Add MySQL scripts

Copy from the complete project:
- `database/`
  - `database/alter_fee_tables.sql`
  - `database/create_fee_tables.sql`
  - `database/insert_fee_data.sql`

```
git add database/
git commit -m "chore(db): add MySQL create, alter and sample data scripts"
git status
```

## Commit 2: Bootstrap the Spring Boot backend

Copy from the complete project:
- `backend/pom.xml`
- `backend/src/main/resources/application.properties`
- `backend/src/main/java/com/academicerp/fee/FeePaymentApplication.java`

```
git add backend/pom.xml backend/src/main/resources/application.properties backend/src/main/java/com/academicerp/fee/FeePaymentApplication.java
git commit -m "feat(backend): bootstrap Spring Boot with MySQL configuration"
git status
```

## Commit 3: Add JPA entities

Copy from the complete project:
- `backend/src/main/java/com/academicerp/fee/entity/`
  - `backend/src/main/java/com/academicerp/fee/entity/AppUser.java`
  - `backend/src/main/java/com/academicerp/fee/entity/FeeBill.java`
  - `backend/src/main/java/com/academicerp/fee/entity/FeePayment.java`
  - `backend/src/main/java/com/academicerp/fee/entity/Role.java`
  - `backend/src/main/java/com/academicerp/fee/entity/Student.java`

```
git add backend/src/main/java/com/academicerp/fee/entity/
git commit -m "feat(backend): add JPA entities for users, students, bills and instalments"
git status
```

## Commit 4: Add repositories

Copy from the complete project:
- `backend/src/main/java/com/academicerp/fee/repository/`
  - `backend/src/main/java/com/academicerp/fee/repository/AppUserRepository.java`
  - `backend/src/main/java/com/academicerp/fee/repository/FeeBillRepository.java`
  - `backend/src/main/java/com/academicerp/fee/repository/FeePaymentRepository.java`
  - `backend/src/main/java/com/academicerp/fee/repository/StudentRepository.java`

```
git add backend/src/main/java/com/academicerp/fee/repository/
git commit -m "feat(backend): add repositories with bill row locking"
git status
```

## Commit 5: Add exception handling

Copy from the complete project:
- `backend/src/main/java/com/academicerp/fee/exception/`
  - `backend/src/main/java/com/academicerp/fee/exception/ApiException.java`
  - `backend/src/main/java/com/academicerp/fee/exception/ErrorResponse.java`
  - `backend/src/main/java/com/academicerp/fee/exception/GlobalExceptionHandler.java`

```
git add backend/src/main/java/com/academicerp/fee/exception/
git commit -m "feat(backend): add consistent error responses and global exception handler"
git status
```

## Commit 6: Add DTOs and validation

Copy from the complete project:
- `backend/src/main/java/com/academicerp/fee/dto/`
  - `backend/src/main/java/com/academicerp/fee/dto/BillDetail.java`
  - `backend/src/main/java/com/academicerp/fee/dto/BillSummary.java`
  - `backend/src/main/java/com/academicerp/fee/dto/PaymentRequest.java`
  - `backend/src/main/java/com/academicerp/fee/dto/PaymentResponse.java`
  - `backend/src/main/java/com/academicerp/fee/dto/UserResponse.java`

```
git add backend/src/main/java/com/academicerp/fee/dto/
git commit -m "feat(backend): add request and response DTOs with amount validation"
git status
```

## Commit 7: Add business services

Copy from the complete project:
- `backend/src/main/java/com/academicerp/fee/service/`
  - `backend/src/main/java/com/academicerp/fee/service/AdminFeeService.java`
  - `backend/src/main/java/com/academicerp/fee/service/BillMapper.java`
  - `backend/src/main/java/com/academicerp/fee/service/StudentFeeService.java`
  - `backend/src/main/java/com/academicerp/fee/service/UserService.java`

```
git add backend/src/main/java/com/academicerp/fee/service/
git commit -m "feat(backend): add instalment payment rules and services"
git status
```

## Commit 8: Add security

Copy from the complete project:
- `backend/src/main/java/com/academicerp/fee/config/`
  - `backend/src/main/java/com/academicerp/fee/config/GoogleTokenValidator.java`
  - `backend/src/main/java/com/academicerp/fee/config/SecurityConfig.java`
  - `backend/src/main/java/com/academicerp/fee/config/SecurityErrorHandler.java`
  - `backend/src/main/java/com/academicerp/fee/config/UserLookupFailedException.java`

```
git add backend/src/main/java/com/academicerp/fee/config/
git commit -m "feat(security): add Google token verification and role based access"
git status
```

## Commit 9: Add REST controllers

Copy from the complete project:
- `backend/src/main/java/com/academicerp/fee/controller/`
  - `backend/src/main/java/com/academicerp/fee/controller/AdminFeeController.java`
  - `backend/src/main/java/com/academicerp/fee/controller/StudentFeeController.java`
  - `backend/src/main/java/com/academicerp/fee/controller/UserController.java`

```
git add backend/src/main/java/com/academicerp/fee/controller/
git commit -m "feat(backend): expose user, student fee and admin endpoints"
git status
```

## Commit 10: Set up the React project

Copy from the complete project:
- `frontend/package.json`
- `frontend/vite.config.js`
- `frontend/index.html`
- `frontend/.env.example`

```
git add frontend/package.json frontend/vite.config.js frontend/index.html frontend/.env.example
git commit -m "chore(frontend): set up Vite React project"
git status
```

## Commit 11: Add API client and helpers

Copy from the complete project:
- `frontend/src/api.js`
- `frontend/src/utils/`
  - `frontend/src/utils/format.js`
  - `frontend/src/utils/validateAmount.js`

```
git add frontend/src/api.js frontend/src/utils/
git commit -m "feat(frontend): add API client, rupee formatting and amount validation"
git status
```

## Commit 12: Add components

Copy from the complete project:
- `frontend/src/components/`
  - `frontend/src/components/BillDetail.jsx`
  - `frontend/src/components/BillTable.jsx`
  - `frontend/src/components/GoogleLoginButton.jsx`
  - `frontend/src/components/PaymentForm.jsx`

```
git add frontend/src/components/
git commit -m "feat(frontend): add login button, bill table, bill detail and payment form"
git status
```

## Commit 13: Add pages and app shell

Copy from the complete project:
- `frontend/src/pages/`
  - `frontend/src/pages/AdminPage.jsx`
  - `frontend/src/pages/LoginPage.jsx`
  - `frontend/src/pages/StudentPage.jsx`
- `frontend/src/App.jsx`
- `frontend/src/main.jsx`
- `frontend/src/styles.css`

```
git add frontend/src/pages/ frontend/src/App.jsx frontend/src/main.jsx frontend/src/styles.css
git commit -m "feat(frontend): add login, student and admin pages"
git status
```

## Commit 14: Add database design

Copy from the complete project:
- `docs/diagrams/`
  - `docs/diagrams/class_diagram.mmd`
  - `docs/diagrams/class_diagram.png`
  - `docs/diagrams/logical_schema.mmd`
  - `docs/diagrams/logical_schema.png`
  - `docs/diagrams/payment_sequence.mmd`
  - `docs/diagrams/payment_sequence.png`
- `docs/database/`
  - `docs/database/Database_Design.pdf`

```
git add docs/diagrams/ docs/database/
git commit -m "docs: add class diagram, logical schema and database design PDF"
git status
```

## Commit 15: Add project documentation

Copy from the complete project:
- `docs/DEMO_GUIDE.md`
- `README.md`
- `PROJECT_CONTEXT.md`
- `GIT_COMMITS.md`

```
git add docs/DEMO_GUIDE.md README.md PROJECT_CONTEXT.md GIT_COMMITS.md
git rm -r -q --ignore-unmatch "*.gitkeep"
git commit -m "docs: add setup, context, demo guide and commit plan"
git status
```

## After the last commit

Run `npm install` in `frontend`, then:

```
git add frontend/package-lock.json
git commit -m "chore(frontend): lock dependency versions"
```
