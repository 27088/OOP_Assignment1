package _27088.Q5;

import java.time.LocalDate;

/**
 * Instructor information with contact validation
 * Student ID: 27088
 */
class Instructor extends Course {
    private String instructorName;
    private String email;
    private String phone;

    public Instructor(int id, LocalDate createdDate, LocalDate updatedDate,
                      String institutionName, String code, String address,
                      String departmentName, String departmentHead,
                      String courseName, String courseCode, int credits,
                      String instructorName, String email, String phone) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits);
        setInstructorName(instructorName);
        setEmail(email);
        setPhone(phone);
    }

    public String getInstructorName() { return instructorName; }

    public void setInstructorName(String instructorName) {
        if (instructorName == null || instructorName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Instructor name cannot be empty");
        }
        this.instructorName = instructorName;
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("27088: Invalid email format");
        }
        this.email = email;
    }

    public String getPhone() { return phone; }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("27088: Phone must be exactly 10 digits");
        }
        this.phone = phone;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Instructor: " + instructorName);
        System.out.println("27088 - Email: " + email);
        System.out.println("27088 - Phone: " + phone);
        System.out.println("27088 ------------------------");
    }
}