package _27088.Q5;

import java.time.LocalDate;

/**
 * Department information with validation
 * Student ID: 27088
 */
class Department extends Institution {
    private String departmentName;
    private String departmentHead;

    public Department(int id, LocalDate createdDate, LocalDate updatedDate,
                      String institutionName, String code, String address,
                      String departmentName, String departmentHead) {
        super(id, createdDate, updatedDate, institutionName, code, address);
        setDepartmentName(departmentName);
        setDepartmentHead(departmentHead);
    }

    public String getDepartmentName() { return departmentName; }

    public void setDepartmentName(String departmentName) {
        if (departmentName == null || departmentName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Department name cannot be empty");
        }
        this.departmentName = departmentName;
    }

    public String getDepartmentHead() { return departmentHead; }

    public void setDepartmentHead(String departmentHead) {
        if (departmentHead == null || departmentHead.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Department head cannot be empty");
        }
        this.departmentHead = departmentHead;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Department: " + departmentName);
        System.out.println("27088 - Department Head: " + departmentHead);
        System.out.println("27088 ------------------------");
    }
}