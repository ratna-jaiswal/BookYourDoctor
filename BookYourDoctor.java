import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;


public class BookYourDoctor {
    static Scanner sc = new Scanner(System.in);
    static final String DB_URL = "jdbc:mysql://localhost:3306/BookYourDoctor";
    static final String DB_USER = "root";
    static final String DB_PASSWORD = "512556";
    static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");
    static Connection conn; 

    static {
        try {
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
            System.exit(1);
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Book Your Doctor System ===");
            System.out.println("1. Patient Login");
            System.out.println("2. Doctor Login");
            System.out.println("3. Create Patient Account");
            System.out.println("4. Create Doctor Account");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            try {
                int choice = sc.nextInt();
                sc.nextLine();
                switch(choice) {
                    case 1:
                        patientLogin();
                        break;
                    case 2:
                        doctorLogin();
                        break;
                    case 3:
                        createPatientAccount();
                        break;
                    case 4:
                        createDoctorAccount();
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        try {
                            if (conn != null && !conn.isClosed()) {
                                conn.close(); 
                            }
                        } catch (SQLException e) {
                            System.out.println("Error closing connection: " + e.getMessage());
                        }
                        return;
                    default:
                        System.out.println("Invalid option. Please enter a number between 1 and 5.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid number.");
                sc.nextLine();
            }
        }
    }

    private static String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }

    private static void patientLogin() throws SQLException {
        System.out.print("Enter email (or 'abort' to cancel): ");
        String email = sc.nextLine();
        if (email.equalsIgnoreCase("abort")) return;
        System.out.print("Enter password (or 'abort' to cancel): ");
        String password = sc.nextLine();
        if (password.equalsIgnoreCase("abort")) return;

        String hashedPassword = hashPassword(password);
        String query = "SELECT * FROM Patient WHERE email = ? AND password_hash = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, email);
            stmt.setString(2, hashedPassword);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int patientId = rs.getInt("id");
                System.out.println("Welcome, " + rs.getString("first_name") + " " + rs.getString("last_name"));
                patientMenu(patientId);
            } else {
                System.out.println("Invalid email or password.");
            }
        }
    }

    private static void doctorLogin() throws SQLException {
        System.out.print("Enter email (or 'abort' to cancel): ");
        String email = sc.nextLine();
        if (email.equalsIgnoreCase("abort")) return;
        System.out.print("Enter password (or 'abort' to cancel): ");
        String password = sc.nextLine();
        if (password.equalsIgnoreCase("abort")) return;

        String hashedPassword = hashPassword(password);
        String query = "SELECT * FROM Doctor WHERE email = ? AND password_hash = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, email);
            stmt.setString(2, hashedPassword);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int doctorId = rs.getInt("id");
                System.out.println("Welcome, Dr. " + rs.getString("first_name") + " " + rs.getString("last_name"));
                doctorMenu(doctorId);
            } else {
                System.out.println("Invalid email or password.");
            }
        }
    }

    private static void createPatientAccount() throws SQLException {
        System.out.println("\n=== Create Patient Account ===");
        System.out.print("Enter First Name (or 'abort' to cancel): ");
        String firstName = sc.nextLine();
        if (firstName.equalsIgnoreCase("abort")) return;
        System.out.print("Enter Middle Name (press enter if none, or 'abort' to cancel): ");
        String middleName = sc.nextLine();
        if (middleName.equalsIgnoreCase("abort")) return;
        System.out.print("Enter Last Name (or 'abort' to cancel): ");
        String lastName = sc.nextLine();
        if (lastName.equalsIgnoreCase("abort")) return;
        System.out.print("Enter Gender (or 'abort' to cancel): ");
        String gender = sc.nextLine();
        if (gender.equalsIgnoreCase("abort")) return;
        System.out.print("Enter Email (or 'abort' to cancel): ");
        String email = sc.nextLine();
        if (email.equalsIgnoreCase("abort")) return;
        System.out.print("Enter Password (or 'abort' to cancel): ");
        String password = sc.nextLine();
        if (password.equalsIgnoreCase("abort")) return;
        System.out.print("Enter Phone (or 'abort' to cancel): ");
        String phone = sc.nextLine();
        if (phone.equalsIgnoreCase("abort")) return;
        System.out.print("Enter Date of Birth (YYYY-MM-DD, or 'abort' to cancel): ");
        String dob = sc.nextLine();
        if (dob.equalsIgnoreCase("abort")) return;

        String hashedPassword = hashPassword(password);
        String query = "INSERT INTO Patient (first_name, middle_name, last_name, gender, email, password_hash, phone, dob) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, firstName);
            stmt.setString(2, middleName);
            stmt.setString(3, lastName);
            stmt.setString(4, gender);
            stmt.setString(5, email);
            stmt.setString(6, hashedPassword);
            stmt.setString(7, phone);
            stmt.setString(8, dob);
            stmt.executeUpdate();
            System.out.println("Patient account created successfully!");
        } catch (SQLException e) {
            System.out.println("Error creating account: " + e.getMessage());
        }
    }

    private static void createDoctorAccount() throws SQLException {
        System.out.println("\n=== Create Doctor Account ===");
        System.out.print("Enter First Name (or 'abort' to cancel): ");
        String firstName = sc.nextLine();
        if (firstName.equalsIgnoreCase("abort")) return;
        System.out.print("Enter Middle Name (press enter if none, or 'abort' to cancel): ");
        String middleName = sc.nextLine();
        if (middleName.equalsIgnoreCase("abort")) return;
        System.out.print("Enter Last Name (or 'abort' to cancel): ");
        String lastName = sc.nextLine();
        if (lastName.equalsIgnoreCase("abort")) return;
        System.out.print("Enter Email (or 'abort' to cancel): ");
        String email = sc.nextLine();
        if (email.equalsIgnoreCase("abort")) return;
        System.out.print("Enter Password (or 'abort' to cancel): ");
        String password = sc.nextLine();
        if (password.equalsIgnoreCase("abort")) return;
        System.out.print("Enter Phone (or 'abort' to cancel): ");
        String phone = sc.nextLine();
        if (phone.equalsIgnoreCase("abort")) return;
        System.out.print("Enter Gender (or 'abort' to cancel): ");
        String gender = sc.nextLine();
        if (gender.equalsIgnoreCase("abort")) return;
        System.out.print("Enter Specialization (or 'abort' to cancel): ");
        String specialization = sc.nextLine();
        if (specialization.equalsIgnoreCase("abort")) return;

        try {
            System.out.print("Enter Hospital ID (or 0 to cancel): ");
            int hospitalId = sc.nextInt();
            if (hospitalId == 0) return;
            System.out.print("Enter Years of Experience (or 0 to cancel): ");
            int experience = sc.nextInt();
            if (experience == 0) return;
            System.out.print("Enter Consultation Fee (or 0 to cancel): ");
            double fee = sc.nextDouble();
            if (fee == 0) return;
            sc.nextLine();

            String hashedPassword = hashPassword(password);
            String query = "INSERT INTO Doctor (first_name, middle_name, last_name, email, password_hash, phone, gender, specialization, hospital_id, experience, consultation_fee) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setString(1, firstName);
                stmt.setString(2, middleName);
                stmt.setString(3, lastName);
                stmt.setString(4, email);
                stmt.setString(5, hashedPassword);
                stmt.setString(6, phone);
                stmt.setString(7, gender);
                stmt.setString(8, specialization);
                stmt.setInt(9, hospitalId);
                stmt.setInt(10, experience);
                stmt.setDouble(11, fee);
                stmt.executeUpdate();
                System.out.println("Doctor account created successfully!");
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter valid numeric values.");
            sc.nextLine();
        }
    }

    private static void patientMenu(int patientId) throws SQLException {
        while (true) {
            System.out.println("\n=== Patient Menu ===");
            System.out.println("1. Search and Book Doctor");
            System.out.println("2. View Appointments");
            System.out.println("3. View Medical Records");
            System.out.println("4. View Doctor Reviews");
            System.out.println("5. View Hospital Reviews");
            System.out.println("6. Add Doctor Feedback");
            System.out.println("7. Add Hospital Feedback");
            System.out.println("8. View All Illnesses with Doctor Details");
            System.out.println("9. Logout");
            System.out.print("Choose an option: ");
            try {
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        searchAndBookDoctor(patientId);
                        break;
                    case 2:
                        viewAppointments(patientId, "Patient");
                        break;
                    case 3:
                        viewMedicalRecords(patientId);
                        break;
                    case 4:
                        viewDoctorReviews();
                        break;
                    case 5:
                        viewHospitalReviews();
                        break;
                    case 6:
                        addDoctorFeedback();
                        break;
                    case 7:
                        addHospitalFeedback();
                        break;
                    case 8:
                        viewAllIllnessesWithDetails();
                        break;
                    case 9:
                        System.out.println("Logging out...");
                        return;
                    default:
                        System.out.println("Invalid option. Please enter a number between 1 and 9.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid number.");
                sc.nextLine();
            }
        }
    }

    private static void doctorMenu(int doctorId) throws SQLException {
        while (true) {
            System.out.println("\n=== Doctor Menu ===");
            System.out.println("1. View Approved Appointments");
            System.out.println("2. Approve/Reject Appointments");
            System.out.println("3. View Patient Medical Records");
            System.out.println("4. Add Medical Record");
            System.out.println("5. View Hospital Details");
            System.out.println("6. View My Reviews");
            System.out.println("7. View Hospital Reviews");
            System.out.println("8. Logout");
            System.out.print("Choose an option: ");
            try {
                int choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        viewAppointments(doctorId, "Doctor");
                        break;
                    case 2:
                        manageAppointments(doctorId);
                        break;
                    case 3:
                        System.out.print("Enter Patient ID: ");
                        int pid = sc.nextInt();
                        sc.nextLine();
                        viewMedicalRecords(pid);
                        break;
                    case 4:
                        addMedicalRecord();
                        break;
                    case 5:
                        viewHospitalDetails(doctorId);
                        break;
                    case 6:
                        viewMyReviews(doctorId);
                        break;
                    case 7:
                        viewMyHospitalReviews(doctorId);
                        break;
                    case 8:
                        System.out.println("Logging out...");
                        return;
                    default:
                        System.out.println("Invalid option. Please enter a number between 1 and 8.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid number.");
                sc.nextLine();
            }
        }
    }

    private static void searchAndBookDoctor(int patientId) throws SQLException {
        System.out.println("\n=== Search Doctor ===");
        System.out.println("1. Search by Doctor Name");
        System.out.println("2. Search by Specialization");
        System.out.println("3. Search by Illness");
        System.out.println("4. Search by Hospital Name");
        System.out.print("Choose an option (or 0 to cancel): ");
        try {
            int choice = sc.nextInt();
            sc.nextLine();
            if (choice == 0) return;

            String query = "";
            String searchParam = "";
            if (choice == 1) {
                System.out.print("Enter Doctor Name (or 'abort' to cancel): ");
                searchParam = sc.nextLine();
                if (searchParam.equalsIgnoreCase("abort")) return;
                query = "SELECT d.id, d.first_name, d.middle_name, d.last_name, d.specialization, d.consultation_fee, d.avg_rating, d.rating_count, h.id AS hospital_id, h.name AS hospital_name, h.avg_rating AS hospital_avg_rating, h.rating_count AS hospital_rating_count " +
                        "FROM Doctor d JOIN Hospital h ON d.hospital_id = h.id WHERE CONCAT(d.first_name, ' ', d.last_name) LIKE ?";
            } else if (choice == 2) {
                System.out.print("Enter Specialization (or 'abort' to cancel): ");
                searchParam = sc.nextLine();
                if (searchParam.equalsIgnoreCase("abort")) return;
                query = "SELECT d.id, d.first_name, d.middle_name, d.last_name, d.specialization, d.consultation_fee, d.avg_rating, d.rating_count, h.id AS hospital_id, h.name AS hospital_name, h.avg_rating AS hospital_avg_rating, h.rating_count AS hospital_rating_count " +
                        "FROM Doctor d JOIN Hospital h ON d.hospital_id = h.id WHERE d.specialization LIKE ?";
            } else if (choice == 3) {
                System.out.print("Enter Illness (or 'abort' to cancel): ");
                searchParam = sc.nextLine();
                if (searchParam.equalsIgnoreCase("abort")) return;
                query = "SELECT d.id, d.first_name, d.middle_name, d.last_name, d.specialization, d.consultation_fee, d.avg_rating, d.rating_count, h.id AS hospital_id, h.name AS hospital_name, h.avg_rating AS hospital_avg_rating, h.rating_count AS hospital_rating_count " +
                        "FROM Doctor d " +
                        "JOIN Hospital h ON d.hospital_id = h.id " +
                        "JOIN Illness i ON d.specialization = i.specialization " +
                        "WHERE i.name LIKE ?";
            } else if (choice == 4) {
                System.out.print("Enter Hospital Name (or 'abort' to cancel): ");
                searchParam = sc.nextLine();
                if (searchParam.equalsIgnoreCase("abort")) return;
                query = "SELECT d.id, d.first_name, d.middle_name, d.last_name, d.specialization, d.consultation_fee, d.avg_rating, d.rating_count, h.id AS hospital_id, h.name AS hospital_name, h.avg_rating AS hospital_avg_rating, h.rating_count AS hospital_rating_count " +
                        "FROM Doctor d JOIN Hospital h ON d.hospital_id = h.id WHERE h.name LIKE ?";
            } else {
                System.out.println("Invalid option.");
                return;
            }

            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setString(1, "%" + searchParam + "%");
                ResultSet rs = stmt.executeQuery();
                if (!rs.isBeforeFirst()) {
                    System.out.println("\n=== Search Results ===");
                    System.out.println("No doctor found");
                    return;
                }
                System.out.println("\n=== Search Results ===");
                while (rs.next()) {
                    System.out.println("Doctor ID: " + rs.getInt("id"));
                    System.out.println("Name: " + rs.getString("first_name") + " " + 
                                      (rs.getString("middle_name").isEmpty() ? "" : rs.getString("middle_name") + " ") + 
                                      rs.getString("last_name"));
                    System.out.println("Specialization: " + rs.getString("specialization"));
                    System.out.println("Consultation Fee: $" + rs.getDouble("consultation_fee"));
                    System.out.println("Average Rating: " + rs.getFloat("avg_rating") + " (" + rs.getInt("rating_count") + " reviews)");
                    System.out.println("Hospital ID: " + rs.getInt("hospital_id"));
                    System.out.println("Hospital: " + rs.getString("hospital_name"));
                    System.out.println("Hospital Average Rating: " + rs.getFloat("hospital_avg_rating") + " (" + rs.getInt("hospital_rating_count") + " reviews)");
                    System.out.println("-------------------");
                }

                System.out.print("Enter Doctor ID to book an appointment (or 0 to cancel): ");
                int doctorId = sc.nextInt();
                sc.nextLine();
                if (doctorId == 0) return;

                String confirmQuery = "SELECT h.id AS hospital_id, h.name AS hospital_name, h.avg_rating AS hospital_avg_rating, h.rating_count AS hospital_rating_count " +
                                     "FROM Doctor d JOIN Hospital h ON d.hospital_id = h.id WHERE d.id = ?";
                try (PreparedStatement confirmStmt = conn.prepareStatement(confirmQuery)) {
                    confirmStmt.setInt(1, doctorId);
                    ResultSet confirmRs = confirmStmt.executeQuery();
                    if (confirmRs.next()) {
                        System.out.println("\nBooking Confirmation:");
                        System.out.println("Hospital ID: " + confirmRs.getInt("hospital_id"));
                        System.out.println("Hospital Name: " + confirmRs.getString("hospital_name"));
                        System.out.println("Hospital Average Rating: " + confirmRs.getFloat("hospital_avg_rating") + " (" + confirmRs.getInt("hospital_rating_count") + " reviews)");
                    } else {
                        System.out.println("Invalid Doctor ID.");
                        return;
                    }
                }

                System.out.print("Enter Appointment Date (YYYY-MM-DD, or 'abort' to cancel): ");
                String date = sc.nextLine();
                if (date.equalsIgnoreCase("abort")) return;
                System.out.print("Enter Appointment Start Time (HH:MM:SS, or 'abort' to cancel): ");
                String startTimeStr = sc.nextLine();
                if (startTimeStr.equalsIgnoreCase("abort")) return;

                LocalTime startTime = LocalTime.parse(startTimeStr, TIME_FORMATTER);
                LocalTime endTime = startTime.plusHours(1);

                String overlapQuery = "SELECT COUNT(*) FROM Appointment " +
                "WHERE doctor_id = ? AND date = ? AND status = 'Approved' " +
                "AND NOT (end_time <= ? OR start_time >= ?)";

                try (PreparedStatement overlapStmt = conn.prepareStatement(overlapQuery)) {
                    overlapStmt.setInt(1, doctorId);
                    overlapStmt.setString(2, date);
                    overlapStmt.setTime(3, Time.valueOf(startTime));
                    overlapStmt.setTime(4, Time.valueOf(endTime));
                    rs = overlapStmt.executeQuery();
                    rs.next();
                    if (rs.getInt(1) > 0) {
                        System.out.println("Error: Doctor is already booked for this time slot.");
                        return;
                    }
                }

                String insertQuery = "INSERT INTO Appointment (doctor_id, patient_id, date, start_time, end_time, status) VALUES (?, ?, ?, ?, ?, 'Pending')";
                try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery)) {
                    insertStmt.setInt(1, doctorId);
                    insertStmt.setInt(2, patientId);
                    insertStmt.setString(3, date);
                    insertStmt.setTime(4, Time.valueOf(startTime));
                    insertStmt.setTime(5, Time.valueOf(endTime));
                    insertStmt.executeUpdate();
                    System.out.println("Appointment booked successfully. Waiting for doctor approval.");
                }
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter valid values (e.g., HH:MM:SS for time).");
            sc.nextLine();
        }
    }

    private static void viewAllIllnessesWithDetails() throws SQLException {
        String query = "SELECT d.id AS doctor_id, d.first_name, d.middle_name, d.last_name, d.consultation_fee, " +
                "h.id AS hospital_id, h.name AS hospital_name, i.name AS illness " +
                "FROM Doctor d " +
                "JOIN Hospital h ON d.hospital_id = h.id " +
                "JOIN Illness i ON d.specialization = i.specialization";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            ResultSet rs = stmt.executeQuery();
            System.out.println("\n=== All Doctors with Illness Details ===");
            boolean hasResults = false;
            while (rs.next()) {
                hasResults = true;
                System.out.println("Doctor ID: " + rs.getInt("doctor_id"));
                System.out.println("Doctor Name: " + rs.getString("first_name") + " " + 
                                  (rs.getString("middle_name").isEmpty() ? "" : rs.getString("middle_name") + " ") + 
                                  rs.getString("last_name"));
                System.out.println("Consultation Fee: $" + rs.getDouble("consultation_fee"));
                System.out.println("Hospital ID: " + rs.getInt("hospital_id"));
                System.out.println("Hospital Name: " + rs.getString("hospital_name"));
                System.out.println("Illness Treated: " + rs.getString("illness"));
                System.out.println("-------------------");
            }
            if (!hasResults) {
                System.out.println("No doctor records found.");
            }
        }
    }

    private static void viewAppointments(int id, String role) throws SQLException {
        String query = role.equals("Patient")
                ? "SELECT a.id, a.date, a.start_time, a.end_time, a.status, d.first_name, d.last_name, d.id as d_id FROM Appointment a JOIN Doctor d ON a.doctor_id = d.id WHERE a.patient_id = ?"
                
                : "SELECT a.id, a.date, a.start_time, a.end_time, a.status, p.first_name, p.last_name, p.id as p_id FROM Appointment a JOIN Patient p ON a.patient_id = p.id WHERE a.doctor_id = ? AND a.status = 'Approved'";

        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            System.out.println("\n=== Appointments ===");
            boolean hasResults = false;
            while (rs.next()) {
                hasResults = true;
                System.out.println("Appointment ID: " + rs.getInt("id"));
                System.out.println("Date: " + rs.getDate("date"));
                System.out.println("Start Time: " + rs.getTime("start_time"));
                System.out.println("End Time: " + rs.getTime("end_time"));
                System.out.println("Status: " + rs.getString("status"));
                if (role.equals("Patient")) {
                    System.out.println("Doctor: " + rs.getString("first_name") + " " + rs.getString("last_name"));
                    System.out.println("Doctor ID: " + rs.getInt("d_id"));
                } else {
                    System.out.println("Patient: " + rs.getString("first_name") + " " + rs.getString("last_name"));
                    System.out.println("Patient ID: " + rs.getInt("p_id"));
                }
                System.out.println("-------------------");
            }
            if (!hasResults) {
                System.out.println("No approved appointments found.");
            }
        }
    }

    private static void manageAppointments(int doctorId) throws SQLException {
        String query = "SELECT a.id, a.date, a.start_time, a.end_time, a.status, p.first_name, p.last_name " +
                       "FROM Appointment a JOIN Patient p ON a.patient_id = p.id WHERE a.doctor_id = ? order by a.date, a.start_time ";
    
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, doctorId);
            ResultSet rs = stmt.executeQuery();
            System.out.println("\n=== Appointments ===");
            boolean hasResults = false;
    
            while (rs.next()) {
                hasResults = true;
                System.out.println("Appointment ID: " + rs.getInt("id"));
                System.out.println("Date: " + rs.getDate("date"));
                System.out.println("Start Time: " + rs.getTime("start_time"));
                System.out.println("End Time: " + rs.getTime("end_time"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("Patient: " + rs.getString("first_name") + " " + rs.getString("last_name"));
                System.out.println("-------------------");
            }
    
            if (!hasResults) {
                System.out.println("No appointments found.");
                return;
            }
        }
    
        System.out.print("Enter Appointment ID to manage (or 0 to cancel): ");
        try {
            int appointmentId = sc.nextInt();
            sc.nextLine();
            if (appointmentId == 0) return;
    
            System.out.println("1. Approve Appointment");
            System.out.println("2. Reject Appointment");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();
    
            String status = (choice == 1) ? "Approved" : (choice == 2) ? "Rejected" : null;
            if (status == null) {
                System.out.println("Invalid option.");
                return;
            }
    
            if (status.equals("Approved")) {
                String timeQuery = "SELECT date, start_time, end_time FROM Appointment WHERE id = ?";
                try (PreparedStatement timeStmt = conn.prepareStatement(timeQuery)) {
                    timeStmt.setInt(1, appointmentId);
                    ResultSet rs = timeStmt.executeQuery();
    
                    if (rs.next()) {
                        String date = rs.getString("date");
                        Time startTime = rs.getTime("start_time");
                        Time endTime = rs.getTime("end_time");
    
                        String overlapQuery = "SELECT COUNT(*) FROM Appointment " +
                                "WHERE doctor_id = ? AND date = ? AND status = 'Approved' AND id != ? " +
                                "AND ((start_time < ? AND end_time > ?) OR (start_time < ? AND end_time > ?))";
    
                        try (PreparedStatement overlapStmt = conn.prepareStatement(overlapQuery)) {
                            overlapStmt.setInt(1, doctorId);
                            overlapStmt.setString(2, date);
                            overlapStmt.setInt(3, appointmentId);
                            overlapStmt.setTime(4, endTime);
                            overlapStmt.setTime(5, startTime);
                            overlapStmt.setTime(6, endTime);
                            overlapStmt.setTime(7, startTime);
                            ResultSet overlapRs = overlapStmt.executeQuery();
    
                            if (overlapRs.next() && overlapRs.getInt(1) > 0) {
                                System.out.println("Error: Cannot approve. Time slot overlaps with another approved appointment.");
                                return;
                            }
                        }
                    } else {
                        System.out.println("Appointment not found or unauthorized.");
                        return;
                    }
                }
            }
    
            String updateQuery = "UPDATE Appointment SET status = ? WHERE id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(updateQuery)) {
                stmt.setString(1, status);
                stmt.setInt(2, appointmentId);
                int rowsAffected = stmt.executeUpdate();
    
                if (rowsAffected > 0) {
                    System.out.println("Appointment " + status.toLowerCase() + " successfully.");
                } else {
                    System.out.println("Invalid Appointment ID or not authorized to manage this appointment.");
                }
            }
    
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter valid values.");
            sc.nextLine();
        }
    }
    
    private static void viewMedicalRecords(int patientId) throws SQLException {
        String query = "SELECT * FROM Medical_records WHERE patient_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, patientId);
            ResultSet rs = stmt.executeQuery();
            System.out.println("\n=== Medical Records ===");
            while (rs.next()) {
                System.out.println("Appointment ID: " + rs.getString("appointment_id"));
                System.out.println("Illness: " + rs.getString("illness"));
                System.out.println("Status: " + rs.getString("status"));
                System.out.println("Diagnosis: " + rs.getString("diagnosis"));
                System.out.println("Prescription: " + rs.getString("prescription"));
                System.out.println("Notes: " + rs.getString("notes"));
                System.out.println("-------------------");
            }
        }
    }

    private static void addMedicalRecord() throws SQLException {
        while (true) {
            try {
                System.out.print("Enter Patient ID (or 0 to cancel): ");
                int patientId = sc.nextInt();
                if (patientId == 0) return;
                sc.nextLine();
    
                // Check if patient exists
                String checkPatientQuery = "SELECT COUNT(*) FROM Patient WHERE id = ?";
                try (PreparedStatement checkStmt = conn.prepareStatement(checkPatientQuery)) {
                    checkStmt.setInt(1, patientId);
                    ResultSet rs = checkStmt.executeQuery();
                    rs.next();
                    if (rs.getInt(1) == 0) {
                        System.out.println("Error: Patient ID " + patientId + " does not exist.");
                        continue;
                    }
                }
    
                int appointmentId;
                while (true) {
                    System.out.print("Enter Appointment ID (or 0 to cancel): ");
                    appointmentId = sc.nextInt();
                    if (appointmentId == 0) return;
                    sc.nextLine();
    
                    // Check if appointment exists and belongs to this patient
                    String checkAppointmentQuery = "SELECT COUNT(*) FROM Appointment WHERE id = ? AND patient_id = ?";
                    try (PreparedStatement checkStmt = conn.prepareStatement(checkAppointmentQuery)) {
                        checkStmt.setInt(1, appointmentId);
                        checkStmt.setInt(2, patientId);
                        ResultSet rs = checkStmt.executeQuery();
                        rs.next();
                        if (rs.getInt(1) == 0) {
                            System.out.println("Error: Appointment ID " + appointmentId + " does not exist for this patient.");
                        } else {
                            break; // valid appointment
                        }
                    }
                }
    
                System.out.print("Enter Illness (or 'abort' to cancel): ");
                String illness = sc.nextLine();
                if (illness.equalsIgnoreCase("abort")) return;
                System.out.print("Enter Status (or 'abort' to cancel): ");
                String status = sc.nextLine();
                if (status.equalsIgnoreCase("abort")) return;
                System.out.print("Enter Diagnosis (or 'abort' to cancel): ");
                String diagnosis = sc.nextLine();
                if (diagnosis.equalsIgnoreCase("abort")) return;
                System.out.print("Enter Prescription (or 'abort' to cancel): ");
                String prescription = sc.nextLine();
                if (prescription.equalsIgnoreCase("abort")) return;
                System.out.print("Enter Notes (or 'abort' to cancel): ");
                String notes = sc.nextLine();
                if (notes.equalsIgnoreCase("abort")) return;
    
                String query = "INSERT INTO Medical_records (patient_id, appointment_id, illness, status, diagnosis, prescription, notes) " +
                               "VALUES (?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement stmt = conn.prepareStatement(query)) {
                    stmt.setInt(1, patientId);
                    stmt.setInt(2, appointmentId);
                    stmt.setString(3, illness);
                    stmt.setString(4, status);
                    stmt.setString(5, diagnosis);
                    stmt.setString(6, prescription);
                    stmt.setString(7, notes);
                    stmt.executeUpdate();
                    System.out.println("Medical record added successfully.");
                    break;
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter valid values.");
                sc.nextLine(); // clear buffer
            }
        }
    }
    

    private static void viewHospitalDetails(int doctorId) throws SQLException {
        String query = "SELECT h.* FROM Hospital h JOIN Doctor d ON h.id = d.hospital_id WHERE d.id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, doctorId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                System.out.println("\n=== Hospital Details ===");
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Address: " + rs.getString("address"));
                System.out.println("Contact: " + rs.getString("contact"));
                System.out.println("Average Rating: " + rs.getFloat("avg_rating") + " (" + rs.getInt("rating_count") + " reviews)");
            }
        }
    }

    private static void viewDoctorReviews() throws SQLException {
        try {
            System.out.print("Enter Doctor ID to view reviews (or 0 to cancel): ");
            int doctorId = sc.nextInt();
            if (doctorId == 0) return;
            sc.nextLine();
            String query = "SELECT rating, review FROM Doctor_feedback WHERE doctor_id = ? LIMIT 5";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, doctorId);
                ResultSet rs = stmt.executeQuery();
                System.out.println("\n=== Doctor Reviews ===");
                int count = 0;
                while (rs.next() && count < 5) {
                    System.out.println("Rating: " + rs.getFloat("rating"));
                    System.out.println("Review: " + rs.getString("review"));
                    System.out.println("-------------------");
                    count++;
                }
                if (count == 0) System.out.println("No reviews found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a valid Doctor ID.");
            sc.nextLine();
        }
    }

    private static void viewHospitalReviews() throws SQLException {
        try {
            System.out.print("Enter Hospital ID to view reviews (or 0 to cancel): ");
            int hospitalId = sc.nextInt();
            if (hospitalId == 0) return;
            sc.nextLine();
            String query = "SELECT rating, review, suggestion FROM Hospital_feedback WHERE hospital_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(query)) {
                stmt.setInt(1, hospitalId);
                ResultSet rs = stmt.executeQuery();
                System.out.println("\n=== Hospital Reviews ===");
                int count = 0;
                while (rs.next()) {
                    System.out.println("Rating: " + rs.getFloat("rating"));
                    System.out.println("Review: " + rs.getString("review"));
                    System.out.println("Suggestion: " + rs.getString("suggestion"));
                    System.out.println("-------------------");
                    count++;
                }
                if (count == 0) System.out.println("No reviews found.");
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a valid Hospital ID.");
            sc.nextLine();
        }
    }

    private static void addDoctorFeedback() throws SQLException {
        try {
            System.out.print("Enter Doctor ID (or 0 to cancel): ");
            int doctorId = sc.nextInt();
            if (doctorId == 0) return;

            String validateQuery = "SELECT COUNT(*) FROM Doctor WHERE id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(validateQuery)) {
                stmt.setInt(1, doctorId);
                ResultSet rs = stmt.executeQuery();
                rs.next();
                if (rs.getInt(1) == 0) {
                    System.out.println("Error: Doctor ID " + doctorId + " does not exist.");
                    sc.nextLine();
                    return;
                }
            }

            System.out.print("Enter Rating (1-5, or 0 to cancel): ");
            float rating = sc.nextFloat();
            if (rating == 0) return;
            if (rating < 1 || rating > 5) {
                System.out.println("Rating must be between 1 and 5.");
                sc.nextLine();
                return;
            }
            sc.nextLine();

            System.out.print("Enter Review (or 'abort' to cancel): ");
            String review = sc.nextLine();
            if (review.equalsIgnoreCase("abort")) return;

            String insertQuery = "INSERT INTO Doctor_feedback (doctor_id, rating, review) VALUES (?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(insertQuery)) {
                stmt.setInt(1, doctorId);
                stmt.setFloat(2, rating);
                stmt.setString(3, review);
                stmt.executeUpdate();

                String updateQuery = "UPDATE Doctor SET avg_rating = ((avg_rating * rating_count) + ?) / (rating_count + 1), rating_count = rating_count + 1 WHERE id = ?";
                try (PreparedStatement updateStmt = conn.prepareStatement(updateQuery)) {
                    updateStmt.setFloat(1, rating);
                    updateStmt.setInt(2, doctorId);
                    updateStmt.executeUpdate();
                }
                System.out.println("Doctor feedback added successfully!");
            }
        } catch (SQLException e) {
            if (e.getMessage().contains("foreign key constraint")) {
                System.out.println("Error: Invalid Doctor ID.");
            } else {
                System.out.println("Database error: " + e.getMessage());
            }
            sc.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter numeric values for Doctor ID and Rating.");
            sc.nextLine();
        }
    }

    private static void addHospitalFeedback() throws SQLException {
        try {
            System.out.print("Enter Hospital ID (or 0 to cancel): ");
            int hospitalId = sc.nextInt();
            if (hospitalId == 0) return;
            System.out.print("Enter Rating (1-5, or 0 to cancel): ");
            float rating = sc.nextFloat();
            if (rating == 0) return;
            if (rating < 1 || rating > 5) {
                System.out.println("Rating must be between 1 and 5.");
                sc.nextLine();
                return;
            }
            sc.nextLine();
            System.out.print("Enter Review (or 'abort' to cancel): ");
            String review = sc.nextLine();
            if (review.equalsIgnoreCase("abort")) return;
            System.out.print("Enter Suggestion (or 'abort' to cancel): ");
            String suggestion = sc.nextLine();
            if (suggestion.equalsIgnoreCase("abort")) return;

            String insertQuery = "INSERT INTO Hospital_feedback (hospital_id, rating, review, suggestion) VALUES (?, ?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(insertQuery)) {
                stmt.setInt(1, hospitalId);
                stmt.setFloat(2, rating);
                stmt.setString(3, review);
                stmt.setString(4, suggestion);
                stmt.executeUpdate();

                String updateQuery = "UPDATE Hospital SET avg_rating = ((avg_rating * rating_count) + ?) / (rating_count + 1), rating_count = rating_count + 1 WHERE id = ?";
                try (PreparedStatement updateStmt = conn.prepareStatement(updateQuery)) {
                    updateStmt.setFloat(1, rating);
                    updateStmt.setInt(2, hospitalId);
                    updateStmt.executeUpdate();
                }
                System.out.println("Hospital feedback added successfully!");
            }
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter valid values.");
            sc.nextLine();
        }
    }

    private static void viewMyReviews(int doctorId) throws SQLException {
        String query = "SELECT rating, review FROM Doctor_feedback WHERE doctor_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, doctorId);
            ResultSet rs = stmt.executeQuery();
            System.out.println("\n=== My Reviews ===");
            boolean hasReviews = false;
            while (rs.next()) {
                hasReviews = true;
                System.out.println("Rating: " + rs.getFloat("rating"));
                System.out.println("Review: " + rs.getString("review"));
                System.out.println("-------------------");
            }
            if (!hasReviews) {
                System.out.println("No reviews found.");
            }
        }
    }

    private static void viewMyHospitalReviews(int doctorId) throws SQLException {
        String query = "SELECT hf.rating, hf.review, hf.suggestion " +
                      "FROM Hospital_feedback hf " +
                      "JOIN Doctor d ON hf.hospital_id = d.hospital_id " +
                      "WHERE d.id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, doctorId);
            ResultSet rs = stmt.executeQuery();
            System.out.println("\n=== Hospital Reviews ===");
            boolean hasReviews = false;
            while (rs.next()) {
                hasReviews = true;
                System.out.println("Rating: " + rs.getFloat("rating"));
                System.out.println("Review: " + rs.getString("review"));
                System.out.println("Suggestion: " + rs.getString("suggestion"));
                System.out.println("-------------------");
            }
            if (!hasReviews) {
                System.out.println("No hospital reviews found.");
            }
        }
    }
}