-- Sample data (all amounts in Indian Rupees)
USE academic_erp;

-- >>> EDIT THESE TWO LINES: use two DIFFERENT real Google accounts, in lower case <<<
SET @admin_email   = 'your.admin.account@gmail.com';
SET @student_email = 'your.student.account@gmail.com';

INSERT INTO app_users (id, email, role) VALUES
    (1, @admin_email,   'ADMIN'),
    (2, @student_email, 'USER'),
    (3, 'second.student@example.com', 'USER');  -- only used to show that bills are private

INSERT INTO students (id, user_id, roll_number, full_name) VALUES
    (1, 2, 'MT2026001', 'Demo Student'),
    (2, 3, 'MT2026002', 'Second Student');

INSERT INTO fee_bills (id, student_id, title, total_amount, due_date) VALUES
    (1, 1, 'Tuition Fee - Semester 1', 125000.00, '2027-01-15'),
    (2, 1, 'Hostel Fee - Semester 1',   45000.00, '2027-01-31'),
    (3, 1, 'Library Fee',                2500.50, '2026-11-30'),
    (4, 2, 'Tuition Fee - Semester 1', 110000.00, '2027-01-15');

INSERT INTO fee_payments (bill_id, instalment_no, amount, paid_at, reference_no) VALUES
    (1, 1, 50000.00, '2026-11-10 10:30:00', 'PAY-SEED-0001'),
    (2, 1, 15000.00, '2026-11-12 14:05:00', 'PAY-SEED-0002'),
    (2, 2, 10000.00, '2026-11-25 09:45:00', 'PAY-SEED-0003');
