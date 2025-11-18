package _27088.Q2;

import java.time.LocalDate;

/**
 * Airline company information
 * Student ID: 27088
 */
class Airline extends Airport {
    private String airlineName;
    private String airlineCode;
    private String contactEmail;

    public Airline(int id, LocalDate createdDate, LocalDate updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail) {
        super(id, createdDate, updatedDate, airportName, code, location);
        setAirlineName(airlineName);
        setAirlineCode(airlineCode);
        setContactEmail(contactEmail);
    }

    public String getAirlineName() { return airlineName; }

    public void setAirlineName(String airlineName) {
        if (airlineName == null || airlineName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Airline name cannot be empty");
        }
        this.airlineName = airlineName;
    }

    public String getAirlineCode() { return airlineCode; }

    public void setAirlineCode(String airlineCode) {
        if (airlineCode == null || !airlineCode.matches("[A-Za-z]{2,4}")) {
            throw new IllegalArgumentException("27088: Airline code must be 2-4 letters");
        }
        this.airlineCode = airlineCode;
    }

    public String getContactEmail() { return contactEmail; }

    public void setContactEmail(String contactEmail) {
        if (contactEmail == null || !contactEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("27088: Invalid email format");
        }
        this.contactEmail = contactEmail;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Airline: " + airlineName);
        System.out.println("27088 - Airline Code: " + airlineCode);
        System.out.println("27088 - Contact Email: " + contactEmail);
        System.out.println("27088 ------------------------");
    }
}