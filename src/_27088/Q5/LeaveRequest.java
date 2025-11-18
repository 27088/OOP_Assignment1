package _27088.Q5;

import java.time.LocalDate;

/**
 * Leave request information with validation
 * Student ID: 27088
 */
class LeaveRequest extends AttendanceRecord {
    private LocalDate requestDate;
    private String reason;
    private boolean approved;

    public LeaveRequest(int id, LocalDate createdDate, LocalDate updatedDate,
                        String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, String studentID, int age,
                        LocalDate sessionDate, String topic,
                        String attendanceStudentID, String sessionID, String status,
                        LocalDate requestDate, String reason, boolean approved) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentID, age,
                sessionDate, topic, attendanceStudentID, sessionID, status);
        setRequestDate(requestDate);
        setReason(reason);
        setApproved(approved);
    }

    public LocalDate getRequestDate() { return requestDate; }

    public void setRequestDate(LocalDate requestDate) {
        if (requestDate == null) {
            throw new IllegalArgumentException("27088: Request date cannot be null");
        }
        this.requestDate = requestDate;
    }

    public String getReason() { return reason; }

    public void setReason(String reason) {
        if (reason == null || reason.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Reason cannot be empty");
        }
        this.reason = reason;
    }

    public boolean isApproved() { return approved; }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Request Date: " + requestDate);
        System.out.println("27088 - Reason: " + reason);
        System.out.println("27088 - Approved: " + approved);
        System.out.println("27088 ------------------------");
    }
}