-- ============================================
-- Library Management System - Database Setup
-- Run this SQL file in MySQL first!
-- ============================================

CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

-- Books Table
CREATE TABLE IF NOT EXISTS books (
    book_id          INT AUTO_INCREMENT PRIMARY KEY,
    title            VARCHAR(200) NOT NULL,
    author           VARCHAR(100) NOT NULL,
    category         VARCHAR(50),
    total_copies     INT DEFAULT 1,
    available_copies INT DEFAULT 1,
    created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Members Table
CREATE TABLE IF NOT EXISTS members (
    member_id       INT AUTO_INCREMENT PRIMARY KEY,
    name            VARCHAR(100) NOT NULL,
    email           VARCHAR(100) UNIQUE NOT NULL,
    phone           VARCHAR(15),
    membership_date DATE DEFAULT (CURDATE()),
    created_at      TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Issued Books Table
CREATE TABLE IF NOT EXISTS issued_books (
    issue_id    INT AUTO_INCREMENT PRIMARY KEY,
    member_id   INT NOT NULL,
    book_id     INT NOT NULL,
    issue_date  DATE DEFAULT (CURDATE()),
    due_date    DATE,
    return_date DATE,
    status      ENUM('issued', 'returned') DEFAULT 'issued',
    FOREIGN KEY (member_id) REFERENCES members(member_id),
    FOREIGN KEY (book_id)   REFERENCES books(book_id)
);

-- Sample Data
INSERT INTO books (title, author, category, total_copies, available_copies) VALUES
('Java Programming', 'James Gosling', 'Programming', 5, 5),
('Data Structures', 'Robert Sedgewick', 'CS Fundamentals', 3, 3),
('DBMS Concepts', 'Silberschatz', 'Database', 4, 4),
('Operating Systems', 'Galvin', 'CS Fundamentals', 2, 2);

INSERT INTO members (name, email, phone) VALUES
('Prateek Yadav', 'prateek246729@gmail.com', '6398480854'),
('Rahul Sharma',  'rahul@example.com',       '9876543210');

SELECT 'Database setup completed successfully!' AS Status;
