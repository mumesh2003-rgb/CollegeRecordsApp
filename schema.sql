CREATE DATABASE college_records_db;
USE college_records_db;

CREATE TABLE learner_info (
    learner_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    course VARCHAR(60) NOT NULL,
    contact_email VARCHAR(120) UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
