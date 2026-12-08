-- Constraints and indexes (run after create_fee_tables.sql)
USE academic_erp;

ALTER TABLE app_users
    ADD CONSTRAINT uk_app_users_email UNIQUE (email),
    ADD CONSTRAINT ck_app_users_role CHECK (role IN ('ADMIN', 'USER'));

ALTER TABLE students
    ADD CONSTRAINT uk_students_user UNIQUE (user_id),
    ADD CONSTRAINT uk_students_roll UNIQUE (roll_number),
    ADD CONSTRAINT fk_students_user FOREIGN KEY (user_id) REFERENCES app_users (id);

ALTER TABLE fee_bills
    ADD CONSTRAINT fk_fee_bills_student FOREIGN KEY (student_id) REFERENCES students (id),
    ADD CONSTRAINT ck_fee_bills_total CHECK (total_amount > 0),
    ADD INDEX idx_fee_bills_student (student_id, due_date);

ALTER TABLE fee_payments
    ADD CONSTRAINT fk_fee_payments_bill FOREIGN KEY (bill_id) REFERENCES fee_bills (id),
    ADD CONSTRAINT ck_fee_payments_amount CHECK (amount > 0),
    ADD CONSTRAINT ck_fee_payments_no CHECK (instalment_no > 0),
    ADD CONSTRAINT uk_fee_payments_bill_no UNIQUE (bill_id, instalment_no),
    ADD CONSTRAINT uk_fee_payments_ref UNIQUE (reference_no);
