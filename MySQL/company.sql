CREATE DATABASE company_db;

USE company_db;

CREATE TABLE departments(
  id INT PRIMARY KEY auto_increment,
  dept_name VARCHAR(50) UNIQUE
);

CREATE TABLE salaries(
  salary_id INT auto_increment primary key,
  base_salary DECIMAL(10,2) NOT NULL,
  bonus DECIMAL(10,2)
);

INSERT INTO departments(dept_name) VALUES ("IT"),("Finance"),("HR"),("Marketing");

INSERT INTO salaries(base_salary,bonus) VALUES (50000,50), (10000,30), (40000,20), (20000,10);

SELECT * FROM departments;

SELECT * FROM salaries;

CREATE TABLE employees(
  employee_id int auto_increment primary key,
  first_name varchar(50) not null,
  last_name varchar(50) not null,
  email varchar(100) unique not null,
  phone_number varchar(15),
  hire_date date not null,
  job_title varchar(50) not null,
  department_id int,
  salary_id int,
  foreign key (department_id) references departments(id),
  foreign key (salary_id) references salaries(salary_id)
);

INSERT INTO employees (first_name, last_name, email, phone_number, hire_date, job_title, department_id, salary_id)
VALUES
("Rahul", "Sharma", "rahul@gmail.com", "1234567890", "2025-12-30", "Software Developer", 1, 2),
("Priya", "Patel", "priya.patel@gmail.com", "9876543210", "2024-03-15", "Senior Software Engineer", 1, 1),
("Amit", "Verma", "amit.verma@gmail.com", "9123456780", "2024-06-01", "Financial Analyst", 2, 3),
("Sneha", "Kulkarni", "sneha.k@gmail.com", "9988776655", "2025-01-10", "HR Manager", 3, 1),
("Vikram", "Deshmukh", "vikram.d@gmail.com", "9871234560", "2025-02-20", "Marketing Executive", 4, 4),
("Ananya", "Nair", "ananya.nair@gmail.com", "9765432109", "2023-11-05", "System Administrator", 1, 3),
("Rohan", "Joshi", "rohan.joshi@gmail.com", "9654321098", "2025-05-12", "Accountant", 2, 4),
("Meera", "Iyer", "meera.iyer@gmail.com", "9543210987", "2024-08-19", "Talent Acquisition Specialist", 3, 2),
("Karan", "Malhotra", "karan.m@gmail.com", "9432109876", "2025-07-01", "SEO Specialist", 4, 2),
("Neha", "Gupta", "neha.gupta@gmail.com", "9321098765", "2023-09-25", "DevOps Engineer", 1, 1),
("Siddharth", "Rao", "siddharth.rao@gmail.com", "9210987654", "2025-10-14", "Digital Marketing Lead", 4, 3);

SELECT * FROM employees;

SELECT * FROM employees
WHERE department_id=1;

SELECT * FROM employees
WHERE job_title="Software Developer";

SELECT * FROM employees
WHERE hire_date>'2025-01-01';

SELECT * FROM employees
WHERE first_name LIKE 'A%';

SELECT * FROM employees
WHERE first_name LIKE '%a';

SELECT * FROM employees
WHERE first_name LIKE '%a%';

SELECT * FROM employees
WHERE job_title LIKE '%Developer%';

SELECT COUNT(employee_id) FROM employees;

SELECT COUNT(*) FROM employees
GROUP BY department_id;

SELECT * FROM employees
WHERE first_name LIKE '%a%';

SELECT * FROM employees
WHERE job_title LIKE '%Software Developer%';

SELECT * FROM employees
WHERE department_id = 2 AND job_title = 'Software Engineer';

SELECT * FROM employees
WHERE department_id=2 OR department_id=3;

SELECT * FROM employees
WHERE NOT department_id=2;

SELECT * FROM employees
WHERE department_id IN (1,2,3);

SELECT * FROM employees
WHERE hire_date BETWEEN '2001-01-01' AND '2023-12-31';

SELECT * FROM employees
ORDER BY first_name ASC;

SELECT * FROM employees
ORDER BY hire_date DESC;

SELECT * FROM employees
LIMIT 5;

SELECT * FROM employees
ORDER BY hire_date DESC
LIMIT 3;

SELECT COUNT(*) AS total_employees
FROM employees;

SELECT MAX(base_salary) AS maximum_salary
FROM salaries;

SELECT MIN(base_salary) AS minimum_salary
FROM salaries;

SELECT AVG(base_salary) AS average_salary
FROM salaries;

SELECT SUM(base_salary) AS total_salary
FROM salaries;


-- Inner Join - Example 1
SELECT
    e.employee_id,
    e.first_name,
    e.last_name,
    d.dept_name
FROM employees e
INNER JOIN departments d
ON e.department_id = d.id;

-- Inner Join - Example 2
SELECT
    e.employee_id,e.first_name, e.last_name,s.base_salary, s.bonus
FROM employees e
INNER JOIN salaries s
ON e.salary_id = s.salary_id;

-- Inner Join - Example 3
SELECT
    e.employee_id,
    e.first_name,
    e.last_name,
    e.job_title,
    d.dept_name,
    s.base_salary,
    s.bonus
FROM employees e
INNER JOIN departments d
ON e.department_id = d.id
INNER JOIN salaries s
ON e.salary_id = s.salary_id;


-- Left Join - Example 1
SELECT
    d.dept_name,
    e.first_name,
    e.last_name
FROM departments d
LEFT JOIN employees e
ON d.id = e.department_id;


SELECT
    e.first_name,
    e.last_name,
    s.base_salary
FROM employees e
JOIN salaries s
ON e.salary_id = s.salary_id
WHERE s.base_salary > 60000;


SELECT
    e.first_name,
    e.last_name,
    s.base_salary,
    s.bonus,
    (s.base_salary + s.bonus) AS total_salary
FROM employees e
JOIN salaries s
ON e.salary_id = s.salary_id;

-- Update Queries
UPDATE employees
SET email = 'john.new@example.com'
WHERE employee_id = 1;

UPDATE employees
SET phone_number = '9876543210'
WHERE employee_id = 1;

UPDATE employees
SET job_title = 'Senior Software Engineer'
WHERE employee_id = 1;

UPDATE employees
SET department_id = 6
WHERE employee_id = 1;

UPDATE employees
SET salary_id = 3
WHERE employee_id = 1;

UPDATE salaries
SET base_salary = base_salary * 1.10
WHERE salary_id = 2;


-- Delete Queries
DELETE FROM employees
WHERE employee_id = 4;

DELETE FROM employees
WHERE department_id = 7;

DELETE FROM employees
WHERE email = 'john.new@example.com';


-- Alter Table Queries
ALTER TABLE employees
ADD COLUMN address VARCHAR(255);

ALTER TABLE employees
MODIFY COLUMN phone_number VARCHAR(20);

ALTER TABLE employees
RENAME COLUMN phone_number TO contact_number;

ALTER TABLE employees
DROP COLUMN address;