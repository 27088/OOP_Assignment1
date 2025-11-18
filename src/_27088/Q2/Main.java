package _27088.Q2;

import java.util.*;
import java.time.LocalDate;

/**
 * Main class for Flight Booking System
 * Student ID: 27088
 * Project: MushimireVictor
 */
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("27088 - ✈️ WELCOME TO FLIGHT BOOKING SYSTEM ✈️");
            System.out.println("27088 - Student: Mushimire Victor");
            System.out.println("27088 - Please enter booking details:\n");

            Ticket ticket = collectBookingData(scanner);

            System.out.println("\n" + "=".repeat(60));
            System.out.println("27088 - BOOKING CONFIRMATION SUMMARY");
            System.out.println("=".repeat(60));

            ticket.generateTicket();

        } catch (Exception e) {
            System.out.println("27088 - ❌ Error: " + e.getMessage());
            System.out.println("27088 - Please restart and enter valid data.");
        }
    }

    private static Ticket collectBookingData(Scanner scanner) {
        System.out.print("27088 - Enter Booking ID: ");
        int id = getValidInt(scanner);

        LocalDate currentDate = LocalDate.now();

        // Airport details
        System.out.print("27088 - Enter Airport Name: ");
        String airportName = scanner.nextLine();

        System.out.print("27088 - Enter Airport Code (3 uppercase letters): ");
        String airportCode = getValidAirportCode(scanner);

        System.out.print("27088 - Enter Airport Location: ");
        String location = scanner.nextLine();

        // Airline details
        System.out.print("27088 - Enter Airline Name: ");
        String airlineName = scanner.nextLine();

        System.out.print("27088 - Enter Airline Code (2-4 letters): ");
        String airlineCode = getValidAirlineCode(scanner);

        System.out.print("27088 - Enter Airline Email: ");
        String airlineEmail = getValidEmail(scanner);

        // Flight details
        System.out.print("27088 - Enter Flight Number: ");
        String flightNumber = scanner.nextLine();

        System.out.print("27088 - Enter Departure City: ");
        String departure = scanner.nextLine();

        System.out.print("27088 - Enter Destination City: ");
        String destination = scanner.nextLine();

        System.out.print("27088 - Enter Base Fare: $");
        double baseFare = getValidDouble(scanner);

        // Pilot details
        System.out.print("27088 - Enter Pilot Name: ");
        String pilotName = scanner.nextLine();

        System.out.print("27088 - Enter License Number: ");
        String license = scanner.nextLine();

        System.out.print("27088 - Enter Experience Years: ");
        int experience = getValidExperience(scanner);

        // Crew details
        System.out.print("27088 - Enter Crew Name: ");
        String crewName = scanner.nextLine();

        System.out.print("27088 - Enter Crew Role: ");
        String role = scanner.nextLine();

        System.out.print("27088 - Enter Shift (Day/Night): ");
        String shift = getValidShift(scanner);

        // Passenger details
        System.out.print("27088 - Enter Passenger Name: ");
        String passengerName = scanner.nextLine();

        System.out.print("27088 - Enter Age: ");
        int age = getValidAge(scanner);

        System.out.print("27088 - Enter Gender (Male/Female/Other): ");
        String gender = getValidGender(scanner);

        System.out.print("27088 - Enter Contact: ");
        String contact = scanner.nextLine();

        // Booking details
        System.out.print("27088 - Enter Seat Number: ");
        String seat = scanner.nextLine();

        System.out.print("27088 - Enter Travel Class (Economy/Business/First): ");
        String travelClass = getValidTravelClass(scanner);

        // Payment details
        System.out.print("27088 - Enter Payment Method: ");
        String paymentMethod = scanner.nextLine();

        System.out.print("27088 - Enter Amount Paid: $");
        double amountPaid = getValidDouble(scanner);

        // Ticket details
        System.out.print("27088 - Enter Ticket Number: ");
        String ticketNumber = scanner.nextLine();

        return new Ticket(
                id, currentDate, currentDate, airportName, airportCode, location,
                airlineName, airlineCode, airlineEmail, flightNumber, departure, destination, baseFare,
                pilotName, license, experience, crewName, role, shift,
                passengerName, age, gender, contact, currentDate, seat, travelClass,
                currentDate, paymentMethod, amountPaid, ticketNumber, currentDate
        );
    }

    // Validation methods
    private static int getValidInt(Scanner scanner) {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value <= 0) throw new NumberFormatException();
                return value;
            } catch (NumberFormatException e) {
                System.out.print("27088 - Please enter a valid positive integer: ");
            }
        }
    }

    private static double getValidDouble(Scanner scanner) {
        while (true) {
            try {
                double value = Double.parseDouble(scanner.nextLine());
                if (value <= 0) throw new NumberFormatException();
                return value;
            } catch (NumberFormatException e) {
                System.out.print("27088 - Please enter a valid positive number: ");
            }
        }
    }

    private static String getValidAirportCode(Scanner scanner) {
        while (true) {
            String code = scanner.nextLine();
            if (code.matches("[A-Z]{3}")) {
                return code;
            }
            System.out.print("27088 - Please enter exactly 3 uppercase letters: ");
        }
    }

    private static String getValidAirlineCode(Scanner scanner) {
        while (true) {
            String code = scanner.nextLine();
            if (code.matches("[A-Za-z]{2,4}")) {
                return code;
            }
            System.out.print("27088 - Please enter 2-4 letters: ");
        }
    }

    private static String getValidEmail(Scanner scanner) {
        while (true) {
            String email = scanner.nextLine();
            if (email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                return email;
            }
            System.out.print("27088 - Please enter a valid email: ");
        }
    }

    private static int getValidExperience(Scanner scanner) {
        while (true) {
            int exp = getValidInt(scanner);
            if (exp >= 2) {
                return exp;
            }
            System.out.print("27088 - Pilot must have at least 2 years experience: ");
        }
    }

    private static String getValidShift(Scanner scanner) {
        while (true) {
            String shift = scanner.nextLine();
            if (shift.equals("Day") || shift.equals("Night")) {
                return shift;
            }
            System.out.print("27088 - Please enter 'Day' or 'Night': ");
        }
    }

    private static int getValidAge(Scanner scanner) {
        while (true) {
            int age = getValidInt(scanner);
            if (age > 0) {
                return age;
            }
            System.out.print("27088 - Please enter a valid age: ");
        }
    }

    private static String getValidGender(Scanner scanner) {
        while (true) {
            String gender = scanner.nextLine();
            if (gender.equals("Male") || gender.equals("Female") || gender.equals("Other")) {
                return gender;
            }
            System.out.print("27088 - Please enter Male, Female, or Other: ");
        }
    }

    private static String getValidTravelClass(Scanner scanner) {
        while (true) {
            String travelClass = scanner.nextLine();
            if (travelClass.equals("Economy") || travelClass.equals("Business") || travelClass.equals("First")) {
                return travelClass;
            }
            System.out.print("27088 - Please enter Economy, Business, or First: ");
        }
    }
}