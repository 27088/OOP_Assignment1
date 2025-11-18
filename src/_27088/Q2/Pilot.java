package _27088.Q2;

import java.time.LocalDate;

/**
 * Pilot information with experience validation
 * Student ID: 27088
 */
class Pilot extends Flight {
    private String pilotName;
    private String licenseNumber;
    private int experienceYears;

    public Pilot(int id, LocalDate createdDate, LocalDate updatedDate,
                 String airportName, String code, String location,
                 String airlineName, String airlineCode, String contactEmail,
                 String flightNumber, String departure, String destination, double baseFare,
                 String pilotName, String licenseNumber, int experienceYears) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare);
        setPilotName(pilotName);
        setLicenseNumber(licenseNumber);
        setExperienceYears(experienceYears);
    }

    public String getPilotName() { return pilotName; }

    public void setPilotName(String pilotName) {
        if (pilotName == null || pilotName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Pilot name cannot be empty");
        }
        this.pilotName = pilotName;
    }

    public String getLicenseNumber() { return licenseNumber; }

    public void setLicenseNumber(String licenseNumber) {
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: License number cannot be empty");
        }
        this.licenseNumber = licenseNumber;
    }

    public int getExperienceYears() { return experienceYears; }

    public void setExperienceYears(int experienceYears) {
        if (experienceYears < 2) {
            throw new IllegalArgumentException("27088: Pilot must have at least 2 years experience");
        }
        this.experienceYears = experienceYears;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Pilot: " + pilotName);
        System.out.println("27088 - License: " + licenseNumber);
        System.out.println("27088 - Experience: " + experienceYears + " years");
        System.out.println("27088 ------------------------");
    }
}