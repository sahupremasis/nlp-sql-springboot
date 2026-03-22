CREATE DATABASE SchoolDB;
GO

USE SchoolDB;
GO

CREATE TABLE Departments (
    id INT PRIMARY KEY,
    department_name VARCHAR(100) NOT NULL
);
GO

CREATE TABLE Student (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    department_id INT NOT NULL,
    CONSTRAINT FK_Student_Departments FOREIGN KEY (department_id) REFERENCES Departments(id)
);
GO

CREATE TABLE Teacher (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    subject VARCHAR(100) NULL,
    age INT NULL,
    department_id INT NOT NULL,
    CONSTRAINT FK_Teacher_Departments FOREIGN KEY (department_id) REFERENCES Departments(id)
);
GO

INSERT INTO Departments (id, department_name) VALUES
(1, 'Mathematics'),
(2, 'Computer Science'),
(3, 'Physics');
GO

INSERT INTO Student (id, name, age, department_id) VALUES
(1, 'Alice', 20, 2),
(2, 'Bob', 19, 1),
(3, 'Charlie', 22, 3),
(4, 'Diana', 21, 2);
GO

INSERT INTO Teacher (id, name, subject, age, department_id) VALUES
(1, 'Mr Smith', 'Algorithms', 40, 2),
(2, 'Ms Lee', 'Calculus', 38, 1),
(3, 'Dr Tan', 'Quantum Mechanics', 45, 3),
(4, 'Mrs Wong', 'Data Structures', 35, 2);
GO
