# BookYourDoctor – Doctor Appointment & Hospital Management System  

A **terminal-based DBMS project** built using **Java (JDBC) and MySQL** to manage hospitals, doctors, patients, and appointments.  
It provides a simple command-line interface for users (patients, doctors, and admins) with features like authentication, appointment booking, feedback collection, and medical record tracking.  

---

## 📌 Features  
- **User Management**  
  - Secure **SHA-256 password authentication** for patients and doctors.  
- **Appointments**  
  - Book, approve/reject, and track appointments.  
- **Hospital & Doctor Management**  
  - Store hospital details, doctor specializations, and experience.  
- **Medical Records**  
  - Maintain diagnosis, prescriptions, and illness tracking for patients.  
- **Feedback System**  
  - Patients can give ratings and reviews to doctors and hospitals.  

---

## 🗄️ Database Design  
The project uses a relational database with **8 main entities**:  
1. Hospital  
2. Doctor  
3. Patient  
4. Appointment  
5. Medical Records  
6. Doctor Feedback  
7. Hospital Feedback  
8. Illness  

📂 Files included:  
- `sql.sql` → Database schema (tables, relationships).  
- `dummy_data.sql` → Sample dataset for testing.  
- `BookYourDoctor.java` → Main Java program with JDBC connection.  

---

## ⚙️ Tech Stack  
- **Language:** Java (JDBC)  
- **Database:** MySQL  
- **Tools:** JDBC, SQL, MessageDigest (SHA-256 for hashing)  

---

## 🚀 Getting Started  

### 1️⃣ Clone the repository  
```bash
git clone https://github.com/<your-username>/BookYourDoctor.git
cd BookYourDoctor
```

### 2️⃣ Setup Database  
- Open MySQL and run the schema file:  
```sql
SOURCE sql.sql;
SOURCE dummy_data.sql;
```

### 3️⃣ Configure Database in Java  
In `BookYourDoctor.java`, update your DB credentials:  
```java
String DB_URL = "jdbc:mysql://localhost:3306/BookYourDoctor";
String DB_USER = "root";
String DB_PASSWORD = "your_password";
```

### 4️⃣ Run the Project  
Compile and run:  
```bash
javac BookYourDoctor.java
java BookYourDoctor
```

---

## 📷 ER Diagram  
*(Attach your `dbms_project.drawio` exported as an image here)*  

---

## ✨ Future Improvements  
- Add an **admin panel** for managing doctors and hospitals.  
- Develop a **GUI (Swing/JavaFX)** for better usability.  
- Enable **email/SMS notifications** for appointments.  

---

## 👨‍💻 Author  
**Ratna Jaiswal**  
- [LinkedIn](https://www.linkedin.com/in/ratna-jaiswal/)  
- [GitHub](https://github.com/ratna-jaiswal)  
