package _27088.Q2;

import java.time.LocalDate;

/**
 * Cabin crew member information
 * Student ID: 27088
 */
class CabinCrew extends Pilot {
    private String crewName;
    private String role;
    private String shift;

    public CabinCrew(int id, LocalDate createdDate, LocalDate updatedDate,
                     String airportName, String code, String location,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears);
        setCrewName(crewName);
        setRole(role);
        setShift(shift);
    }

    public String getCrewName() { return crewName; }

    public void setCrewName(String crewName) {
        if (crewName == null || crewName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Crew name cannot be empty");
        }
        this.crewName = crewName;
    }

    public String getRole() { return role; }

    public void setRole(String role) {
        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Role cannot be empty");
        }
        this.role = role;
    }

    public String getShift() { return shift; }

    public void setShift(String shift) {
        if (!shift.equals("Day") && !shift.equals("Night")) {
            throw new IllegalArgumentException("27088: Shift must be 'Day' or 'Night'");
        }
        this.shift = shift;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Crew Name: " + crewName);
        System.out.println("27088 - Role: " + role);
        System.out.println("27088 - Shift: " + shift);
        System.out.println("27088 ------------------------");
    }
}