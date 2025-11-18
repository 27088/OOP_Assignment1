package _27088.Q5;

import java.time.LocalDate;

/**
 * Attendance record with status validation
 * Student ID: 27088
 */
class AttendanceRecord extends ClassSession {
    private String attendanceStudentID;
    private String sessionID;
    private String status;

    public AttendanceRecord(int id, LocalDate createdDate, LocalDate updatedDate,
                            String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, String studentID, int age,
                            LocalDate sessionDate, String topic,
                            String attendanceStudentID, String sessionID, String status) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentID, age,
                sessionDate, topic);
        setAttendanceStudentID(attendanceStudentID);
        setSessionID(sessionID);
        setStatus(status);
    }

    public String getAttendanceStudentID() { return attendanceStudentID; }

    public void setAttendanceStudentID(String attendanceStudentID) {
        if (attendanceStudentID == null || attendanceStudentID.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Attendance student ID cannot be empty");
        }
        this.attendanceStudentID = attendanceStudentID;
    }

    public String getSessionID() { return sessionID; }

    public void setSessionID(String sessionID) {
        if (sessionID == null || sessionID.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Session ID cannot be empty");
        }
        this.sessionID = sessionID;
    }

    public String getStatus() { return status; }

    public void setStatus(String status) {
        if (!status.equals("Present") && !status.equals("Absent")) {
            throw new IllegalArgumentException("27088: Status must be 'Present' or 'Absent'");
        }
        this.status = status;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Attendance Student ID: " + attendanceStudentID);
        System.out.println("27088 - Session ID: " + sessionID);
        System.out.println("27088 - Status: " + status);
        System.out.println("27088 ------------------------");
    }
}