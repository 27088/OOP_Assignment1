package _27088.Q5;

import java.time.LocalDate;

/**
 * Course information with credits validation
 * Student ID: 27088
 */
class Course extends Department {
    private String courseName;
    private String courseCode;
    private int credits;

    public Course(int id, LocalDate createdDate, LocalDate updatedDate,
                  String institutionName, String code, String address,
                  String departmentName, String departmentHead,
                  String courseName, String courseCode, int credits) {
        super(id, createdDate, updatedDate, institutionName, code, address,
                departmentName, departmentHead);
        setCourseName(courseName);
        setCourseCode(courseCode);
        setCredits(credits);
    }

    public String getCourseName() { return courseName; }

    public void setCourseName(String courseName) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Course name cannot be empty");
        }
        this.courseName = courseName;
    }

    public String getCourseCode() { return courseCode; }

    public void setCourseCode(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Course code cannot be empty");
        }
        this.courseCode = courseCode;
    }

    public int getCredits() { return credits; }

    public void setCredits(int credits) {
        if (credits <= 0) {
            throw new IllegalArgumentException("27088: Credits must be greater than 0");
        }
        this.credits = credits;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Course: " + courseName);
        System.out.println("27088 - Course Code: " + courseCode);
        System.out.println("27088 - Credits: " + credits);
        System.out.println("27088 ------------------------");
    }
}