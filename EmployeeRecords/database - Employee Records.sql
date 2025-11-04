CREATE DATABASE companydb;
USE companydb;

CREATE TABLE Employee (
  EmpID INT PRIMARY KEY,
  Name VARCHAR(100),
  Salary DECIMAL(10,2)
);

INSERT INTO Employee (EmpID, Name, Salary) VALUES
(101, 'Ritesh Kumar', 55000.00),
(102, 'Kabir Sharma', 60000.00),
(103, 'Aarav Mehta', 75000.00);
