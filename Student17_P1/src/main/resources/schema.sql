CREATE DATABASE IF NOT EXISTS fsd2;
USE fsd2;

CREATE TABLE IF NOT EXISTS student (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    roll_no VARCHAR(20) NOT NULL UNIQUE,
    student_name VARCHAR(100) NOT NULL,
    course VARCHAR(50) NOT NULL,
    semester INT NOT NULL,
    city VARCHAR(50) NOT NULL
);

INSERT IGNORE INTO student (roll_no, student_name, course, semester, city) VALUES
('101', 'Aarav Sharma', 'BCA', 3, 'Pune'),
('102', 'Diya Patel', 'BSc CS', 5, 'Mumbai'),
('103', 'Rohan Kulkarni', 'BCA', 1, 'Nashik');
