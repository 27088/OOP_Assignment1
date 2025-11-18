package _27088.Q5;

import java.time.LocalDate;

/**
 * Student information with age validation
 * Student ID: 27088
 */
class Student extends Instructor {
    private String studentName;
    private String studentID;
    private int age;

    public Student(int id, LocalDate createdDate, LocalDate updatedDate,
                   String institutionName, String code, String address,
                   String departmentName, String departmentHead,
                   String courseName, String courseCode, int credits,
                   String instructorName, String email, String phone,
                   String studentName, String studentID, int age) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead, courseName, courseCode, credits,
                instructorName, email, phone);
        setStudentName(studentName);
        setStudentID(studentID);
        setAge(age);
    }

    public String getStudentName() { return studentName; }

    public void setStudentName(String studentName) {
        if (studentName == null || studentName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Student name cannot be empty");
        }
        this.studentName = studentName;
    }

    public String getStudentID() { return studentID; }

    public void setStudentID(String studentID) {
        if (studentID == null || studentID.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Student ID cannot be empty");
        }
        this.studentID = studentID;
    }

    public int getAge() { return age; }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("27088: Age must be greater than 0");
        }
        this.age = age;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Student: " + studentName);
        System.out.println("27088 - Student ID: " + studentID);
        System.out.println("27088 - Age: " + age);
        System.out.println("27088 ------------------------");
    }
}