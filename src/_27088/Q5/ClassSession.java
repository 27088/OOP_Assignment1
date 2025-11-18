package _27088.Q5;

import java.time.LocalDate;

/**
 * Class session information with validation
 * Student ID: 27088
 */
class ClassSession extends Student {
    private LocalDate sessionDate;
    private String topic;

    public ClassSession(int id, LocalDate createdDate, LocalDate updatedDate,
                        String institutionName, String code, String address,
                        String departmentName, String departmentHead,
                        String courseName, String courseCode, int credits,
                        String instructorName, String email, String phone,
                        String studentName, String studentID, int age,
                        LocalDate sessionDate, String topic) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone, studentName, studentID, age);
        setSessionDate(sessionDate);
        setTopic(topic);
    }

    public LocalDate getSessionDate() { return sessionDate; }

    public void setSessionDate(LocalDate sessionDate) {
        if (sessionDate == null) {
            throw new IllegalArgumentException("27088: Session date cannot be null");
        }
        this.sessionDate = sessionDate;
    }

    public String getTopic() { return topic; }

    public void setTopic(String topic) {
        if (topic == null || topic.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Topic cannot be empty");
        }
        this.topic = topic;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Session Date: " + sessionDate);
        System.out.println("27088 - Topic: " + topic);
        System.out.println("27088 ------------------------");
    }
}