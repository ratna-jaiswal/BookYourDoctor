CREATE DATABASE BookYourDoctor;
USE BookYourDoctor;

-- Hospital table
CREATE TABLE Hospital (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    address VARCHAR(255),
    contact VARCHAR(20),
    avg_rating FLOAT DEFAULT 0,
    rating_count INT DEFAULT 0
);

-- Doctor table
CREATE TABLE Doctor (
    id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50),
    middle_name VARCHAR(50),
    last_name VARCHAR(50),
    email VARCHAR(100) UNIQUE,
    password_hash VARCHAR(255),
    phone VARCHAR(20),
    gender VARCHAR(10),
    specialization VARCHAR(100),
    hospital_id INT,
    experience INT,
    consultation_fee DECIMAL(10, 2),
    avg_rating FLOAT DEFAULT 0,
    rating_count INT DEFAULT 0,
    FOREIGN KEY (hospital_id) REFERENCES Hospital(id)
);

-- Patient table
CREATE TABLE Patient (
    id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(50),
    middle_name VARCHAR(50),
    last_name VARCHAR(50),
    gender VARCHAR(10),
    email VARCHAR(100) UNIQUE,
    password_hash VARCHAR(255),
    phone VARCHAR(20),
    dob DATE
);

-- Appointment table
CREATE TABLE Appointment (
    id INT PRIMARY KEY AUTO_INCREMENT,
    doctor_id INT,
    patient_id INT,
    date DATE,
    start_time TIME,
    end_time TIME,
    status VARCHAR(20) DEFAULT 'Pending',
    FOREIGN KEY (doctor_id) REFERENCES Doctor(id),
    FOREIGN KEY (patient_id) REFERENCES Patient(id)
);

-- Medical_records table
CREATE TABLE Medical_records (
    patient_id INT,
    appointment_id INT,
    illness VARCHAR(255),
    status VARCHAR(500),
    diagnosis VARCHAR(1000),
    prescription VARCHAR(1000),
    notes VARCHAR(1000),
    FOREIGN KEY (appointment_id) REFERENCES Appointment(id),
    FOREIGN KEY (patient_id) REFERENCES Patient(id)
);

-- Doctor_feedback table
CREATE TABLE Doctor_feedback (
    doctor_id INT,
    rating FLOAT,
    review VARCHAR(1000),
    FOREIGN KEY (doctor_id) REFERENCES Doctor(id)
);

-- Hospital_feedback table
CREATE TABLE Hospital_feedback (
    hospital_id INT,
    rating FLOAT,
    review VARCHAR(1000),
    suggestion VARCHAR(1000),
    FOREIGN KEY (hospital_id) REFERENCES Hospital(id)
);

-- Illness table
CREATE TABLE Illness (
    name VARCHAR(255) UNIQUE,
    specialization VARCHAR(100)
);