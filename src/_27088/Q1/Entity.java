package _27088.Q1;

import java.time.LocalDate;

/**
 * Base entity class with common attributes
 * Foundation for all other classes in the system
 * Student ID: 27088
 */
class Entity {
    private int id;
    private LocalDate createdDate;
    private LocalDate updatedDate;

    /**
     * Constructor with validation
     */
    public Entity(int id, LocalDate createdDate, LocalDate updatedDate) {
        setId(id);
        setCreatedDate(createdDate);
        setUpdatedDate(updatedDate);
    }

    // Getters and setters with validation
    public int getId() { return id; }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("27088: ID must be greater than 0");
        }
        this.id = id;
    }

    public LocalDate getCreatedDate() { return createdDate; }

    public void setCreatedDate(LocalDate createdDate) {
        if (createdDate == null) {
            throw new IllegalArgumentException("27088: Created date cannot be null");
        }
        this.createdDate = createdDate;
    }

    public LocalDate getUpdatedDate() { return updatedDate; }

    public void setUpdatedDate(LocalDate updatedDate) {
        if (updatedDate == null) {
            throw new IllegalArgumentException("27088: Updated date cannot be null");
        }
        this.updatedDate = updatedDate;
    }

    /**
     * Display basic entity information with student ID
     */
    public void displayInfo() {
        System.out.println("27088 - ID: " + id);
        System.out.println("27088 - Created: " + createdDate);
        System.out.println("27088 - Updated: " + updatedDate);
    }
}