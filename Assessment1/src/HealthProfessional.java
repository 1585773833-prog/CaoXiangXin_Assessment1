/**
 * Health service provider base class, encapsulating common attributes and behaviors of all doctors
 * Demonstrates OOP encapsulation: private variables + public methods for access
 */
public class HealthProfessional {
    // Private instance variables (encapsulation)
    private String id;       // Digits only
    private String name;     // Name
    private String qualification;  // Common qualifications (basic information shared by all doctors)

    // Default constructor
    public HealthProfessional() {}

    // Full parameter constructor (with ID format validation)
    public HealthProfessional(String id, String name, String qualification) {
        // Validate ID contains only digits
        if (id.matches("\\d+")) {
            this.id = id;
        } else {
            throw new IllegalArgumentException("ID must contain only digits");
        }
        this.name = name;
        this.qualification = qualification;
    }

    // Print basic doctor information (for subclass override, demonstrating polymorphism foundation)
    public void printDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Qualification: " + qualification);
    }

    // Getter methods (for Appointment class to access doctor information)
    public String getId() { return id; }
    public String getName() { return name; }
}

