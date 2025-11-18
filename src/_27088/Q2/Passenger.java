package _27088.Q2;

import java.time.LocalDate;

/**
 * Passenger information with validation
 * Student ID: 27088
 */
class Passenger extends CabinCrew {
    private String passengerName;
    private int age;
    private String gender;
    private String contact;

    public Passenger(int id, LocalDate createdDate, LocalDate updatedDate,
                     String airportName, String code, String location,
                     String airlineName, String airlineCode, String contactEmail,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift,
                     String passengerName, int age, String gender, String contact) {
        super(id, createdDate, updatedDate, airportName, code, location,
                airlineName, airlineCode, contactEmail, flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears, crewName, role, shift);
        setPassengerName(passengerName);
        setAge(age);
        setGender(gender);
        setContact(contact);
    }

    public String getPassengerName() { return passengerName; }

    public void setPassengerName(String passengerName) {
        if (passengerName == null || passengerName.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Passenger name cannot be empty");
        }
        this.passengerName = passengerName;
    }

    public int getAge() { return age; }

    public void setAge(int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("27088: Age must be greater than 0");
        }
        this.age = age;
    }

    public String getGender() { return gender; }

    public void setGender(String gender) {
        if (!gender.equals("Male") && !gender.equals("Female") && !gender.equals("Other")) {
            throw new IllegalArgumentException("27088: Gender must be Male, Female, or Other");
        }
        this.gender = gender;
    }

    public String getContact() { return contact; }

    public void setContact(String contact) {
        if (contact == null || contact.trim().isEmpty()) {
            throw new IllegalArgumentException("27088: Contact cannot be empty");
        }
        this.contact = contact;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("27088 - Passenger: " + passengerName);
        System.out.println("27088 - Age: " + age);
        System.out.println("27088 - Gender: " + gender);
        System.out.println("27088 - Contact: " + contact);
        System.out.println("27088 ------------------------");
    }
}