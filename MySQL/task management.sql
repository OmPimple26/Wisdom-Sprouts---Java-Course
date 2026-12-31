CREATE DATABASE task_management_db_java;

USE task_management_db_java;

CREATE TABLE tasks (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    description TEXT,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    status ENUM(
        'PENDING',
        'IN_PROGRESS',
        'COMPLETED',
        'ON_HOLD'
    ) DEFAULT 'PENDING'
);

INSERT INTO tasks
(title, description, start_date, end_date, status)
VALUES
(
    'Learn Java',
    'Understand Java fundamentals',
    '2026-12-30',
    '2027-01-05',
    'COMPLETED'
),
(
    'Learn JDBC',
    'Understand JDBC and CRUD operations',
    '2026-12-30',
    '2027-01-10',
    'IN_PROGRESS'
),
(
    'Build Task Management',
    'Develop a Java JDBC project',
    '2027-01-02',
    '2027-01-15',
    'PENDING'
);

SELECT * FROM tasks;

SELECT *
FROM tasks
WHERE status = 'PENDING';

SELECT status, COUNT(*) AS total_tasks
FROM tasks
GROUP BY status;

SELECT *
FROM tasks
WHERE end_date < CURDATE()
AND status != 'COMPLETED';
