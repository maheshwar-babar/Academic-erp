-- Academic ERP, Use Case 6.1 (Student Fee Payment) - MySQL 8
-- Run order: 1) create  2) alter  3) insert
-- WARNING: this drops and recreates the demo database.
DROP DATABASE IF EXISTS academic_erp;
CREATE DATABASE academic_erp CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE academic_erp;

CREATE TABLE app_users (
    id     BIGINT       NOT NULL AUTO_INCREMENT,
    email  VARCHAR(150) NOT NULL,
    role   VARCHAR(10)  NOT NULL,
    PRIMARY KEY (id)
) ENGINE = InnoDB;

CREATE TABLE students (
    id          BIGINT       NOT NULL AUTO_INCREMENT,
    user_id     BIGINT       NOT NULL,
    roll_number VARCHAR(20)  NOT NULL,
    full_name   VARCHAR(100) NOT NULL,
    PRIMARY KEY (id)
) ENGINE = InnoDB;

CREATE TABLE fee_bills (
    id           BIGINT        NOT NULL AUTO_INCREMENT,
    student_id   BIGINT        NOT NULL,
    title        VARCHAR(150)  NOT NULL,
    total_amount DECIMAL(12,2) NOT NULL,   -- Indian Rupees
    due_date     DATE          NOT NULL,
    PRIMARY KEY (id)
) ENGINE = InnoDB;

CREATE TABLE fee_payments (
    id            BIGINT        NOT NULL AUTO_INCREMENT,
    bill_id       BIGINT        NOT NULL,
    instalment_no INT           NOT NULL,
    amount        DECIMAL(12,2) NOT NULL,  -- Indian Rupees
    paid_at       DATETIME(6)   NOT NULL,
    reference_no  VARCHAR(40)   NOT NULL,
    PRIMARY KEY (id)
) ENGINE = InnoDB;
