package _27088.Q2;

import java.time.LocalDate;

/**
 * Airport information with validation
 * Student ID: 27088
 */
class Airport extends Entity {
    private String airportName;
    private String code;
    private String location;

    public Airport(int id, LocalDate createdDate, LocalDate updatedDate,
                   String airportName, String code, String location) {
        super(id, createdDate, updatedDate);
        setAirportName(airportName);
        setCode(code);
        setLocation(location);
    }

    public String getAirportName() { return airportName; }

    public void setAirportName(String airportName) {
        if (airportName == null || airportName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Airport name cannot be empty");
        }
        this.airportName = airportName;
    }

    public String getCode() { return code; }

    public void setCode(String code) {
        if (code == null || !code.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("27088: Airport code must be 3 uppercase letters");
        }
        this.code = code;
    }

    public String getLocation() { return location; }

    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Location cannot be empty");
        }
        this.location = location;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Airport: " + airportName);
        System.out.println("27088 - Code: " + code);
        System.out.println("27088 - Location: " + location);
        System.out.println("27088 ------------------------");
    }
}