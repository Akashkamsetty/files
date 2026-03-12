-- ============================================================
-- Database Setup Script for fsadexam
-- Run this in MySQL before executing the Hibernate project
-- ============================================================

-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS fsadexam;

-- Step 2: Use the database
USE fsadexam;

-- Step 3: (Optional) Create the table manually
-- Hibernate will auto-create this via hbm2ddl.auto=update,
-- but you can also create it manually:

CREATE TABLE IF NOT EXISTS project (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    date        DATE,
    status      VARCHAR(50),
    team_size   INT,
    budget      DOUBLE
);

-- Step 4: Verify
SHOW TABLES;
SELECT * FROM project;
