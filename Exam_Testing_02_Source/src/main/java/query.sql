CREATE DATABASE IF NOT EXISTS exam_testing_02;
USE exam_testing_02;

DROP TABLE IF  EXISTS users;
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(50),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(20),
    role ENUM('Admin','Leader','Member'),
    number_of_project INT,     -- nếu là Leader
    project_id INT,            -- nếu là Member
    skill VARCHAR(50)          -- nếu là Member
);


DROP TABLE IF  EXISTS projects;
CREATE TABLE IF NOT EXISTS projects (
    project_id INT AUTO_INCREMENT PRIMARY KEY,
    project_name VARCHAR(100),
    size INT,
    leader_id INT
);

-- 1. Thêm Admin
INSERT INTO users (full_name, email, password, role)
VALUES 
('System Admin', 'admin@vti.com.vn', 'Admin123', 'Admin');

-- 2. Thêm Leader
INSERT INTO users (full_name, email, password, role, number_of_project)
VALUES 
('Leader One', 'leader1@vti.com.vn', 'Leader123', 'Leader', 2),
('Leader Two', 'leader2@vti.com.vn', 'Leader123', 'Leader', 1);

-- 3. Thêm Project
INSERT INTO projects (project_name, size, leader_id)
VALUES 
('Project Alpha', 5, 2),    -- leader1
('Project Beta', 3, 2),     -- leader1
('Project Gamma', 4, 3);    -- leader2

-- 4. Thêm Member
INSERT INTO users (full_name, email, password, role, project_id, skill)
VALUES 
('Member A', 'memberA@vti.com.vn', 'Member123', 'Member', 1, 'Java'),
('Member B', 'memberB@vti.com.vn', 'Member123', 'Member', 1, 'React'),
('Member C', 'memberC@vti.com.vn', 'Member123', 'Member', 3, 'SQL');
