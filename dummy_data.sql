USE BookYourDoctor;
INSERT INTO Hospital (name, address, contact, avg_rating, rating_count) VALUES
('City Hospital', '123 Main St, City A', '555-1001', 4.5, 15),
('Green Valley Medical', '45 Green Rd, City B', '555-1002', 4.2, 10),
('Sunrise Clinic', '78 Sunrise Ave, City C', '555-1003', 4.8, 20),
('Riverfront Hospital', '12 River St, City D', '555-1004', 4.0, 8),
('Hope Medical Center', '99 Hope Ln, City E', '555-1005', 4.6, 12),
('Unity Health', '34 Unity Dr, City F', '555-1006', 4.3, 14),
('Starlight Hospital', '56 Star Rd, City G', '555-1007', 4.7, 18),
('Peace Clinic', '89 Peace St, City H', '555-1008', 4.1, 9),
('Metro Health', '101 Metro Ave, City I', '555-1009', 4.4, 11),
('Bright Future Hospital', '23 Future Ln, City J', '555-1010', 4.9, 25);

-- 2. Doctor (10 entries)
INSERT INTO Doctor (first_name, middle_name, last_name, email, password_hash, phone, gender, specialization, hospital_id, experience, consultation_fee, avg_rating, rating_count) VALUES
('John', '', 'Smith', 'john.smith@hospital.com', 'hashed_pass123', '555-2001', 'Male', 'Cardiology', 1, 10, 100.00, 4.8, 5),
('Jane', 'Marie', 'Doe', 'jane.doe@hospital.com', 'hashed_pass456', '555-2002', 'Female', 'General Medicine', 2, 8, 80.00, 4.5, 3),
('Robert', '', 'Lee', 'robert.lee@hospital.com', 'hashed_pass789', '555-2003', 'Male', 'Pediatrics', 3, 12, 90.00, 4.7, 6),
('Emily', 'Ann', 'Clark', 'emily.clark@hospital.com', 'hashed_pass101', '555-2004', 'Female', 'Neurology', 4, 15, 120.00, 4.9, 8),
('Michael', '', 'Brown', 'michael.brown@hospital.com', 'hashed_pass102', '555-2005', 'Male', 'Orthopedics', 5, 9, 110.00, 4.6, 4),
('Sarah', 'Lynn', 'Davis', 'sarah.davis@hospital.com', 'hashed_pass103', '555-2006', 'Female', 'Endocrinology', 6, 11, 95.00, 4.4, 7),
('David', '', 'Wilson', 'david.wilson@hospital.com', 'hashed_pass104', '555-2007', 'Male', 'Dermatology', 7, 7, 85.00, 4.3, 3),
('Laura', 'Jane', 'Taylor', 'laura.taylor@hospital.com', 'hashed_pass105', '555-2008', 'Female', 'Oncology', 8, 13, 130.00, 4.8, 9),
('James', '', 'Moore', 'james.moore@hospital.com', 'hashed_pass106', '555-2009', 'Male', 'Gastroenterology', 9, 10, 105.00, 4.5, 5),
('Anna', 'Rose', 'White', 'anna.white@hospital.com', 'hashed_pass107', '555-2010', 'Female', 'Psychiatry', 10, 14, 115.00, 4.7, 6);

-- 3. Patient (10 entries)
INSERT INTO Patient (first_name, middle_name, last_name, gender, email, password_hash, phone, dob) VALUES
('Alice', '', 'Johnson', 'Female', 'alice.johnson@email.com', 'hashed_pass201', '555-3001', '1990-05-15'),
('Bob', 'Thomas', 'Miller', 'Male', 'bob.miller@email.com', 'hashed_pass202', '555-3002', '1985-08-22'),
('Clara', '', 'Garcia', 'Female', 'clara.garcia@email.com', 'hashed_pass203', '555-3003', '1995-03-10'),
('Daniel', 'Paul', 'Martinez', 'Male', 'daniel.martinez@email.com', 'hashed_pass204', '555-3004', '1988-11-30'),
('Eve', 'Marie', 'Rodriguez', 'Female', 'eve.rodriguez@email.com', 'hashed_pass205', '555-3005', '1992-07-19'),
('Frank', '', 'Hernandez', 'Male', 'frank.hernandez@email.com', 'hashed_pass206', '555-3006', '1980-01-25'),
('Grace', 'Lynn', 'Lopez', 'Female', 'grace.lopez@email.com', 'hashed_pass207', '555-3007', '1998-09-14'),
('Henry', '', 'Gonzalez', 'Male', 'henry.gonzalez@email.com', 'hashed_pass208', '555-3008', '1983-12-05'),
('Isabel', 'Rose', 'Perez', 'Female', 'isabel.perez@email.com', 'hashed_pass209', '555-3009', '1996-04-28'),
('Jack', 'Edward', 'Sanchez', 'Male', 'jack.sanchez@email.com', 'hashed_pass210', '555-3010', '1987-06-17');

-- 4. Appointment (10 entries)
INSERT INTO Appointment (doctor_id, patient_id, date, start_time, end_time, status) VALUES
(1, 1, '2025-04-01', '10:00:00', '11:00:00', 'Approved'),
(2, 2, '2025-04-02', '09:00:00', '10:00:00', 'Pending'),
(3, 3, '2025-04-03', '14:00:00', '15:00:00', 'Approved'),
(4, 4, '2025-04-04', '11:00:00', '12:00:00', 'Rejected'),
(5, 5, '2025-04-05', '15:00:00', '16:00:00', 'Approved'),
(6, 6, '2025-04-06', '13:00:00', '14:00:00', 'Pending'),
(7, 7, '2025-04-07', '10:00:00', '11:00:00', 'Approved'),
(8, 8, '2025-04-08', '16:00:00', '17:00:00', 'Approved'),
(9, 9, '2025-04-09', '12:00:00', '13:00:00', 'Pending'),
(10, 10, '2025-04-10', '14:00:00', '15:00:00', 'Approved');

-- 5. Medical_records (10 entries)
INSERT INTO Medical_records (patient_id, illness, status, diagnosis, prescription, notes) VALUES
(1, 'Heart Disease', 'Recovering', 'Cardiac issue', 'Medication A', 'Follow up in 5 days'),
(2, 'Fever', 'Stable', 'Viral infection', 'Rest, fluids', 'Monitor temperature'),
(3, 'Asthma', 'Improving', 'Bronchial inflammation', 'Inhaler', 'Avoid allergens'),
(4, 'Migraine', 'Chronic', 'Tension headache', 'Painkillers', 'Reduce stress'),
(5, 'Fractured Arm', 'Healing', 'Bone fracture', 'Cast, rest', 'Check in 2 weeks'),
(6, 'Diabetes', 'Managed', 'High blood sugar', 'Insulin', 'Diet control'),
(7, 'Eczema', 'Stable', 'Skin irritation', 'Topical cream', 'Avoid scratching'),
(8, 'Cancer', 'Under Treatment', 'Lung cancer', 'Chemotherapy', 'Next session in 1 week'),
(9, 'Ulcer', 'Improving', 'Stomach ulcer', 'Antacids', 'Avoid spicy food'),
(10, 'Anxiety', 'Managed', 'Generalized anxiety', 'Therapy, meds', 'Weekly sessions');

-- 6. Doctor_feedback (10 entries)
INSERT INTO Doctor_feedback (doctor_id, rating, review) VALUES
(1, 4.8, 'Great cardiologist, very attentive.'),
(2, 4.5, 'Helped with my fever quickly.'),
(3, 4.7, 'Wonderful with kids!'),
(4, 4.9, 'Expert in neurology, highly recommend.'),
(5, 4.6, 'Fixed my arm perfectly.'),
(6, 4.4, 'Good diabetes management.'),
(7, 4.3, 'Skin condition improved.'),
(8, 4.8, 'Supportive during cancer treatment.'),
(9, 4.5, 'Ulcer treatment worked well.'),
(10, 4.7, 'Very calming psychiatrist.');

-- 7. Hospital_feedback (10 entries)
INSERT INTO Hospital_feedback (hospital_id, rating, review, suggestion) VALUES
(1, 4.5, 'Clean and efficient.', 'More parking spaces.'),
(2, 4.2, 'Friendly staff.', 'Shorter wait times.'),
(3, 4.8, 'Excellent pediatric care.', 'Add a play area.'),
(4, 4.0, 'Good facilities.', 'Improve food quality.'),
(5, 4.6, 'Quick service.', 'Better signage.'),
(6, 4.3, 'Nice environment.', 'More specialists.'),
(7, 4.7, 'Top-notch equipment.', 'Lower costs.'),
(8, 4.1, 'Caring nurses.', 'Faster billing.'),
(9, 4.4, 'Well-organized.', 'More seating.'),
(10, 4.9, 'Best hospital I have been to!', 'Keep it up.');

-- 8. Illness (10 entries)
INSERT INTO Illness (name, specialization) VALUES
('Heart Disease', 'Cardiology'),
('Fever', 'General Medicine'),
('Asthma', 'Pediatrics'),
('Migraine', 'Neurology'),
('Fractured Arm', 'Orthopedics'),
('Diabetes', 'Endocrinology'),
('Eczema', 'Dermatology'),
('Cancer', 'Oncology'),
('Ulcer', 'Gastroenterology'),
('Anxiety', 'Psychiatry');