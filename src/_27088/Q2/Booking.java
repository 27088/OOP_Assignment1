package _27088.Q2;

import java.time.LocalDate;

/**
 * Booking information with travel class validation
 * Student ID: 27088
 */
class Booking extends Passenger {
    private LocalDate bookingDate;
    private String seatNumber;
    private String travelClass;

    public Booking(int id, LocalDate createdDate, LocalDate updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   LocalDate bookingDate, String seatNumber, String travelClass) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears, crewName, role, shift,
                passengerName, age, gender, contact);
        setBookingDate(bookingDate);
        setSeatNumber(seatNumber);
        setTravelClass(travelClass);
    }

    public LocalDate getBookingDate() { return bookingDate; }

    public void setBookingDate(LocalDate bookingDate) {
        if (bookingDate == null) {
            throw new IllegalArgumentException("27088: Booking date cannot be null");
        }
        this.bookingDate = bookingDate;
    }

    public String getSeatNumber() { return seatNumber; }

    public void setSeatNumber(String seatNumber) {
        if (seatNumber == null || seatNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Seat number cannot be empty");
        }
        this.seatNumber = seatNumber;
    }

    public String getTravelClass() { return travelClass; }

    public void setTravelClass(String travelClass) {
        if (!travelClass.equals("Economy") && !travelClass.equals("Business") && !travelClass.equals("First")) {
            throw new IllegalArgumentException("27088: Travel class must be Economy, Business, or First");
        }
        this.travelClass = travelClass;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Booking Date: " + bookingDate);
        System.out.println("27088 - Seat Number: " + seatNumber);
        System.out.println("27088 - Travel Class: " + travelClass);
        System.out.println("27088 ------------------------");
    }
}