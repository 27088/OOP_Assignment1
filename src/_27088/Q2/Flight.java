package _27088.Q2;

import java.time.LocalDate;

/**
 * Flight information with base fare
 * Student ID: 27088
 */
class Flight extends Airline {
    private String flightNumber;
    private String departure;
    private String destination;
    private double baseFare;

    public Flight(int id, LocalDate createdDate, LocalDate updatedDate,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail);
        setFlightNumber(flightNumber);
        setDeparture(departure);
        setDestination(destination);
        setBaseFare(baseFare);
    }

    public String getFlightNumber() { return flightNumber; }

    public void setFlightNumber(String flightNumber) {
        if (flightNumber == null || flightNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Flight number cannot be empty");
        }
        this.flightNumber = flightNumber;
    }

    public String getDeparture() { return departure; }

    public void setDeparture(String departure) {
        if (departure == null || departure.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Departure cannot be empty");
        }
        this.departure = departure;
    }

    public String getDestination() { return destination; }

    public void setDestination(String destination) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Destination cannot be empty");
        }
        this.destination = destination;
    }

    public double getBaseFare() { return baseFare; }

    public void setBaseFare(double baseFare) {
        if (baseFare <= 0) {
            throw new IllegalArgumentException("27088: Base fare must be greater than 0");
        }
        this.baseFare = baseFare;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Flight Number: " + flightNumber);
        System.out.println("27088 - Departure: " + departure);
        System.out.println("27088 - Destination: " + destination);
        System.out.println("27088 - Base Fare: $" + baseFare);
        System.out.println("27088 ------------------------");
    }
}