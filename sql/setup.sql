CREATE DATABASE IF NOT EXISTS java_practicals;
USE java_practicals;

CREATE TABLE IF NOT EXISTS Student (
    id INT PRIMARY KEY,
    name VARCHAR(60) NOT NULL,
    course VARCHAR(40) NOT NULL,
    marks DOUBLE NOT NULL
);

INSERT INTO Student (id, name, course, marks) VALUES
(1001, 'Aarav', 'CSE', 87.5),
(1002, 'Riya', 'AIML', 92.0),
(1003, 'Kabir', 'CSE', 78.0)
ON DUPLICATE KEY UPDATE
name = VALUES(name), course = VALUES(course), marks = VALUES(marks);

CREATE TABLE IF NOT EXISTS BankAccount (
    account_id INT PRIMARY KEY,
    holder VARCHAR(60) NOT NULL,
    balance DECIMAL(12,2) NOT NULL
);
