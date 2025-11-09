/**
 * General Practitioner subclass, inheriting from HealthProfessional
 * Demonstrates OOP inheritance: reusing parent class properties, extending subclass-specific attributes
 */
public class GeneralPractitioner extends HealthProfessional {
    // Subclass-specific attribute: daily maximum patient capacity
    private int dailyMaxPatients;

    // Default constructor
    public GeneralPractitioner() {}

    // Full parameter constructor (calls parent constructor to initialize common properties)
    public GeneralPractitioner(String id, String name, String qualification, int dailyMaxPatients) {
        super(id, name, qualification);  // Call parent class constructor
        this.dailyMaxPatients = dailyMaxPatients;
    }

    // Override print method (demonstrates polymorphism: parent reference can call subclass implementation)
    @Override
    public void printDetails() {
        System.out.println("=== General Practitioner Details ===");
        super.printDetails();  // Reuse parent class print logic
        System.out.println("Daily Maximum Patients: " + dailyMaxPatients);
    }
}
