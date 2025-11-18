package _27088.Q5;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Final Attendance Summary class with report generation
 * Student ID: 27088
 */
final class AttendanceSummary extends LeaveRequest {
    private LocalDate reportDate;
    private int totalPresent;
    private int totalAbsent;
    private List<String> attendanceRecords;

    public AttendanceSummary(int id, LocalDate createdDate, LocalDate updatedDate,
                             String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, String studentID, int age,
                             LocalDate sessionDate, String topic,
                             String attendanceStudentID, String sessionID, String status,
                             LocalDate requestDate, String reason, boolean approved,
                             LocalDate reportDate, int totalPresent, int totalAbsent) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentID, age,
                sessionDate, topic, attendanceStudentID, sessionID, status,
                requestDate, reason, approved);
        setReportDate(reportDate);
        setTotalPresent(totalPresent);
        setTotalAbsent(totalAbsent);
        this.attendanceRecords = new ArrayList<>();
        this.attendanceRecords.add("Session: " + sessionID + " - " + status);
    }

    public LocalDate getReportDate() { return reportDate; }

    public void setReportDate(LocalDate reportDate) {
        if (reportDate == null) {
            throw new IllegalArgumentException("27088: Report date cannot be null");
        }
        this.reportDate = reportDate;
    }

    public int getTotalPresent() { return totalPresent; }

    public void setTotalPresent(int totalPresent) {
        if (totalPresent < 0) {
            throw new IllegalArgumentException("27088: Total present cannot be negative");
        }
        this.totalPresent = totalPresent;
    }

    public int getTotalAbsent() { return totalAbsent; }

    public void setTotalAbsent(int totalAbsent) {
        if (totalAbsent < 0) {
            throw new IllegalArgumentException("27088: Total absent cannot be negative");
        }
        this.totalAbsent = totalAbsent;
    }

    public void addAttendanceRecord(String sessionID, String status) {
        if (!status.equals("Present") && !status.equals("Absent")) {
            throw new IllegalArgumentException("27088: Status must be 'Present' or 'Absent'");
        }
        this.attendanceRecords.add("Session: " + sessionID + " - " + status);

        // Update counters
        if (status.equals("Present")) {
            this.totalPresent++;
        } else {
            this.totalAbsent++;
        }
    }

    /**
     * Generates attendance summary report with percentage calculation
     * @return attendance percentage
     */
    public double generateSummary() {
        int totalSessions = totalPresent + totalAbsent;

        if (totalSessions == 0) {
            System.out.println("27088 - No attendance records available.");
            return 0.0;
        }

        double attendancePercentage = (double) totalPresent / totalSessions * 100;

        System.out.println("27088 - ATTENDANCE SUMMARY REPORT:");
        System.out.println("27088 - Total Sessions: " + totalSessions);
        System.out.println("27088 - Present: " + totalPresent);
        System.out.println("27088 - Absent: " + totalAbsent);
        System.out.println("27088 - Attendance Percentage: " + String.format("%.2f", attendancePercentage) + "%");

        // Attendance analysis
        if (attendancePercentage >= 80) {
            System.out.println("27088 - ✅ EXCELLENT ATTENDANCE");
        } else if (attendancePercentage >= 60) {
            System.out.println("27088 - ⚠️  SATISFACTORY ATTENDANCE");
        } else {
            System.out.println("27088 - ❌ POOR ATTENDANCE - NEEDS IMPROVEMENT");
        }

        return attendancePercentage;
    }

    public void generateFullReport() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("27088 - ATTENDANCE MANAGEMENT SYSTEM - STUDENT ID: 27088");
        System.out.println("=".repeat(70));

        super.displayInfo();

        System.out.println("27088 - Report Date: " + reportDate);

        // Display all attendance records
        System.out.println("27088 - ATTENDANCE RECORDS:");
        for (String record : attendanceRecords) {
            System.out.println("27088 - " + record);
        }

        double attendancePercentage = generateSummary();

        // Additional analysis
        System.out.println("27088 - ADDITIONAL ANALYSIS:");
        System.out.println("27088 - Leave Request Status: " + (isApproved() ? "APPROVED" : "PENDING"));
        System.out.println("27088 - Leave Reason: " + getReason());

        if (isApproved() && getStatus().equals("Absent")) {
            System.out.println("27088 - 📝 Absence is authorized with approved leave");
        }

        System.out.println("27088 - Final Attendance Rate: " + String.format("%.2f", attendancePercentage) + "%");
        System.out.println("=".repeat(70));
    }
}