package _27088.Q2;

import java.time.LocalDate;

/**
 * Payment information with amount validation
 * Student ID: 27088
 */
class Payment extends Booking {
    private LocalDate paymentDate;
    private String paymentMethod;
    private double amountPaid;

    public Payment(int id, LocalDate createdDate, LocalDate updatedDate,
                   String airportName, String code, String location,
                   String airlineName, String airlineCode, String contactEmail,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age, String gender, String contact,
                   LocalDate bookingDate, String seatNumber, String travelClass,
                   LocalDate paymentDate, String paymentMethod, double amountPaid) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears, crewName, role, shift,
                passengerName, age, gender, contact, bookingDate, seatNumber, travelClass);
        setPaymentDate(paymentDate);
        setPaymentMethod(paymentMethod);
        setAmountPaid(amountPaid);
    }

    public LocalDate getPaymentDate() { return paymentDate; }

    public void setPaymentDate(LocalDate paymentDate) {
        if (paymentDate == null) {
            throw new IllegalArgumentException("27088: Payment date cannot be null");
        }
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() { return paymentMethod; }

    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Payment method cannot be empty");
        }
        this.paymentMethod = paymentMethod;
    }

    public double getAmountPaid() { return amountPaid; }

    public void setAmountPaid(double amountPaid) {
        if (amountPaid <= 0) {
            throw new IllegalArgumentException("27088: Amount paid must be greater than 0");
        }
        this.amountPaid = amountPaid;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Payment Date: " + paymentDate);
        System.out.println("27088 - Payment Method: " + paymentMethod);
        System.out.println("27088 - Amount Paid: $" + amountPaid);
        System.out.println("27088 ------------------------");
    }
}