package _27088.Q5;

import java.util.*;
import java.time.LocalDate;

/**
 * Main class for Attendance Management System
 * Student ID: 27088
 * Project: MushimireVictor
 */
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("27088 - 🎓 WELCOME TO ATTENDANCE MANAGEMENT SYSTEM 🎓");
            System.out.println("27088 - Student: Mushimire Victor");
            System.out.println("27088 - Please enter attendance details:\n");

            AttendanceSummary summary = collectAttendanceData(scanner);

            // Add some sample attendance records for demonstration
            summary.addAttendanceRecord("SESS002", "Present");
            summary.addAttendanceRecord("SESS003", "Absent");
            summary.addAttendanceRecord("SESS004", "Present");
            summary.addAttendanceRecord("SESS005", "Present");

            System.out.println("\n" + "=".repeat(60));
            System.out.println("27088 - ATTENDANCE REPORT SUMMARY");
            System.out.println("=".repeat(60));

            summary.generateFullReport();

        } catch (Exception e) {
            System.out.println("27088 - ❌ Error: " + e.getMessage());
            System.out.println("27088 - Please restart and enter valid data.");
        }
    }

    private static AttendanceSummary collectAttendanceData(Scanner scanner) {
        System.out.print("27088 - Enter Attendance Record ID: ");
        int id = getValidInt(scanner);

        LocalDate currentDate = LocalDate.now();

        // Institution details
        System.out.print("27088 - Enter Institution Name: ");
        String institutionName = scanner.nextLine();

        System.out.print("27088 - Enter Institution Code (min 3 chars): ");
        String institutionCode = getValidInstitutionCode(scanner);

        System.out.print("27088 - Enter Institution Address: ");
        String address = scanner.nextLine();

        // Department details
        System.out.print("27088 - Enter Department Name: ");
        String deptName = scanner.nextLine();

        System.out.print("27088 - Enter Department Head: ");
        String deptHead = scanner.nextLine();

        // Course details
        System.out.print("27088 - Enter Course Name: ");
        String courseName = scanner.nextLine();

        System.out.print("27088 - Enter Course Code: ");
        String courseCode = scanner.nextLine();

        System.out.print("27088 - Enter Course Credits: ");
        int credits = getValidInt(scanner);

        // Instructor details
        System.out.print("27088 - Enter Instructor Name: ");
        String instructorName = scanner.nextLine();

        System.out.print("27088 - Enter Instructor Email: ");
        String instructorEmail = getValidEmail(scanner);

        System.out.print("27088 - Enter Instructor Phone (10 digits): ");
        String instructorPhone = getValidPhone(scanner);

        // Student details
        System.out.print("27088 - Enter Student Name: ");
        String studentName = scanner.nextLine();

        System.out.print("27088 - Enter Student ID: ");
        String studentID = scanner.nextLine();

        System.out.print("27088 - Enter Student Age: ");
        int age = getValidAge(scanner);

        // Class Session details
        System.out.print("27088 - Enter Session Topic: ");
        String topic = scanner.nextLine();

        // Attendance Record details
        System.out.print("27088 - Enter Attendance Student ID: ");
        String attendanceStudentID = scanner.nextLine();

        System.out.print("27088 - Enter Session ID: ");
        String sessionID = scanner.nextLine();

        System.out.print("27088 - Enter Attendance Status (Present/Absent): ");
        String status = getValidAttendanceStatus(scanner);

        // Leave Request details
        System.out.print("27088 - Enter Leave Reason: ");
        String leaveReason = scanner.nextLine();

        System.out.print("27088 - Is Leave Approved? (true/false): ");
        boolean approved = getValidBoolean(scanner);

        // Summary details
        System.out.print("27088 - Enter Initial Total Present: ");
        int totalPresent = getValidNonNegativeInt(scanner);

        System.out.print("27088 - Enter Initial Total Absent: ");
        int totalAbsent = getValidNonNegativeInt(scanner);

        return new AttendanceSummary(
                id, currentDate, currentDate, institutionName, institutionCode, address,
                deptName, deptHead, courseName, courseCode, credits,
                instructorName, instructorEmail, instructorPhone,
                studentName, studentID, age, currentDate, topic,
                attendanceStudentID, sessionID, status,
                currentDate, leaveReason, approved,
                currentDate, totalPresent, totalAbsent
        );
    }

    // Validation methods
    private static int getValidInt(Scanner scanner) {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value <= 0) throw new NumberFormatException();
                return value;
            } catch (NumberFormatException e) {
                System.out.print("27088 - Please enter a valid positive integer: ");
            }
        }
    }

    private static int getValidNonNegativeInt(Scanner scanner) {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value < 0) throw new NumberFormatException();
                return value;
            } catch (NumberFormatException e) {
                System.out.print("27088 - Please enter a valid non-negative integer: ");
            }
        }
    }

    private static int getValidAge(Scanner scanner) {
        while (true) {
            int age = getValidInt(scanner);
            if (age > 5 && age < 100) { // Reasonable age range for students
                return age;
            }
            System.out.print("27088 - Please enter a valid age (6-99): ");
        }
    }

    private static String getValidInstitutionCode(Scanner scanner) {
        while (true) {
            String code = scanner.nextLine();
            if (code.length() >= 3) {
                return code;
            }
            System.out.print("27088 - Please enter at least 3 characters: ");
        }
    }

    private static String getValidEmail(Scanner scanner) {
        while (true) {
            String email = scanner.nextLine();
            if (email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                return email;
            }
            System.out.print("27088 - Please enter a valid email address: ");
        }
    }

    private static String getValidPhone(Scanner scanner) {
        while (true) {
            String phone = scanner.nextLine();
            if (phone.matches("\\d{10}")) {
                return phone;
            }
            System.out.print("27088 - Please enter exactly 10 digits: ");
        }
    }

    private static String getValidAttendanceStatus(Scanner scanner) {
        while (true) {
            String status = scanner.nextLine();
            if (status.equals("Present") || status.equals("Absent")) {
                return status;
            }
            System.out.print("27088 - Please enter 'Present' or 'Absent': ");
        }
    }

    private static boolean getValidBoolean(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().toLowerCase();
            if (input.equals("true") || input.equals("false")) {
                return Boolean.parseBoolean(input);
            }
            System.out.print("27088 - Please enter 'true' or 'false': ");
        }
    }
}