package _27088.Q2;

import java.time.LocalDate;

/**
 * Final Ticket class with fare calculation
 * Student ID: 27088
 */
final class Ticket extends Payment {
    private String ticketNumber;
    private LocalDate issueDate;

    public Ticket(int id, LocalDate createdDate, LocalDate updatedDate,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  LocalDate bookingDate, String seatNumber, String travelClass,
                  LocalDate paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears, crewName, role, shift,
                passengerName, age, gender, contact, bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid);
        setTicketNumber(ticketNumber);
        setIssueDate(issueDate);
    }

    public String getTicketNumber() { return ticketNumber; }

    public void setTicketNumber(String ticketNumber) {
        if (ticketNumber == null || ticketNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Ticket number cannot be empty");
        }
        this.ticketNumber = ticketNumber;
    }

    public LocalDate getIssueDate() { return issueDate; }

    public void setIssueDate(LocalDate issueDate) {
        if (issueDate == null) {
            throw new IllegalArgumentException("27088: Issue date cannot be null");
        }
        this.issueDate = issueDate;
    }

    /**
     * Calculates final fare including taxes and discounts
     * @return final calculated fare
     */
    public double calculateFare() {
        double baseFare = getBaseFare();
        double taxRate = 0.15; // 15% tax
        double discount = 0.0;

        // Apply discounts based on travel class
        switch (getTravelClass()) {
            case "Business":
                discount = baseFare * 0.10; // 10% discount for business
                break;
            case "First":
                discount = baseFare * 0.15; // 15% discount for first class
                break;
            default:
                discount = baseFare * 0.05; // 5% discount for economy
        }

        // Apply age-based discount
        if (getAge() < 12 || getAge() > 60) {
            discount += baseFare * 0.10; // Additional 10% for children and seniors
        }

        double taxes = baseFare * taxRate;
        double finalFare = baseFare + taxes - discount;

        System.out.println("27088 - FARE CALCULATION:");
        System.out.println("27088 - Base Fare: $" + baseFare);
        System.out.println("27088 - Taxes (15%): $" + taxes);
        System.out.println("27088 - Discounts: $" + discount);
        System.out.println("27088 - Final Fare: $" + finalFare);

        return finalFare;
    }

    public void generateTicket() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("27088 - FLIGHT TICKET - STUDENT ID: 27088");
        System.out.println("=".repeat(70));

        super.displayInfo();

        System.out.println("27088 - Ticket Number: " + ticketNumber);
        System.out.println("27088 - Issue Date: " + issueDate);

        double finalFare = calculateFare();

        System.out.println("27088 - Thank you for choosing " + getAirlineName() + "!");
        System.out.println("=".repeat(70));
    }
}