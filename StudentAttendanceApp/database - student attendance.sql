CREATE DATABASE studentdb;

USE studentdb;

CREATE TABLE Attendance (
    id INT AUTO_INCREMENT PRIMARY KEY,
    studentId VARCHAR(20),
    date DATE,
    status VARCHAR(10)
);
