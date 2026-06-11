-- Database: student_management
-- Run this SQL script in pgAdmin or psql to set up the database and table.

-- Step 1: Create the database (run separately in pgAdmin or psql)
-- CREATE DATABASE student_management;

-- Step 2: Connect to the student_management database, then run:

CREATE TABLE IF NOT EXISTS students (
    id SERIAL PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    address VARCHAR(255),
    phone_number VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
