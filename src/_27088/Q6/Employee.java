package _27088.Q6;

import java.time.LocalDate;

/**
 * Employee information with salary and RSSB validation
 * Student ID: 27088
 */
class Employee extends Department {
    private String employeeID;
    private String fullName;
    private String position;
    private double baseSalary;
    private boolean rssbRegistered;

    public Employee(int id, LocalDate createdDate, LocalDate updatedDate,
                    String orgName, String orgCode, String rssbNumber, String contactEmail,
                    String deptName, String deptCode, String managerName,
                    String employeeID, String fullName, String position,
                    double baseSalary, boolean rssbRegistered) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName);
        setEmployeeID(employeeID);
        setFullName(fullName);
        setPosition(position);
        setBaseSalary(baseSalary);
        setRssbRegistered(rssbRegistered);
    }

    public String getEmployeeID() { return employeeID; }

    public void setEmployeeID(String employeeID) {
        if (employeeID == null || employeeID.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Employee ID cannot be empty");
        }
        try {
            int idNum = Integer.parseInt(employeeID);
            if (idNum < 1000) {
                throw new IllegalArgumentException("27088: Employee ID must be at least 1000");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("27088: Employee ID must be numeric and at least 1000");
        }
        this.employeeID = employeeID;
    }

    public String getFullName() { return fullName; }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Full name cannot be empty");
        }
        this.fullName = fullName;
    }

    public String getPosition() { return position; }

    public void setPosition(String position) {
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Position cannot be empty");
        }
        this.position = position;
    }

    public double getBaseSalary() { return baseSalary; }

    public void setBaseSalary(double baseSalary) {
        if (baseSalary <= 0) {
            throw new IllegalArgumentException("27088: Base salary must be greater than 0");
        }
        this.baseSalary = baseSalary;
    }

    public boolean isRssbRegistered() { return rssbRegistered; }

    public void setRssbRegistered(boolean rssbRegistered) {
        this.rssbRegistered = rssbRegistered;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Employee ID: " + employeeID);
        System.out.println("27088 - Full Name: " + fullName);
        System.out.println("27088 - Position: " + position);
        System.out.println("27088 - Base Salary: $" + baseSalary);
        System.out.println("27088 - RSSB Registered: " + rssbRegistered);
        System.out.println("27088 ------------------------");
    }
}