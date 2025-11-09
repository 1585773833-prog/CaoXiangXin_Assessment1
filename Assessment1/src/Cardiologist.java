/**
 * Cardiologist subclass, inheriting from HealthProfessional
 * Demonstrates OOP inheritance and differentiated design: extending domain-specific attributes
 */
public class Cardiologist extends HealthProfessional {
    // Subclass-specific attribute: heart conditions specialized in
    private String[] specializedConditions;

    // Default constructor
    public Cardiologist() {}

    // Full parameter constructor
    public Cardiologist(String id, String name, String qualification, String[] specializedConditions) {
        super(id, name, qualification);
        this.specializedConditions = specializedConditions;
    }

    // Override print method (polymorphism implementation)
    @Override
    public void printDetails() {
        System.out.println("=== Cardiologist Details ===");
        super.printDetails();
        System.out.print("Specialized in: ");
        for (String condition : specializedConditions) {
            System.out.print(condition + " | ");
        }
        System.out.println();
    }
}
