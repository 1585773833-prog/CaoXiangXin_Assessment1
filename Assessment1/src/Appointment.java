/**
 * Appointment class, associating patient and doctor information
 * Demonstrates OOP association relationship: contains HealthProfessional subclass objects
 */
public class Appointment {
    // Private instance variables (encapsulating patient and appointment information)
    private String patientName;
    private String patientPhone;  // Mobile phone number
    private String timeSlot;      // Appointment time (HH:MM format)
    private HealthProfessional doctor;  // Polymorphic reference: can point to any subclass object

    // Default constructor
    public Appointment() {}

    // Full parameter constructor
    public Appointment(String patientName, String patientPhone, String timeSlot, HealthProfessional doctor) {
        this.patientName = patientName;
        this.patientPhone = patientPhone;
        this.timeSlot = timeSlot;
        this.doctor = doctor;
    }

    // Print appointment details
    public void printAppointmentDetails() {
        System.out.println("--- Appointment Details ---");
        System.out.println("Patient: " + patientName);
        System.out.println("Phone: " + patientPhone);
        System.out.println("Time: " + timeSlot);
        System.out.println("Doctor: " + doctor.getName() + " (ID: " + doctor.getId() + ")");
    }

    // Getter (for querying phone number when canceling appointment)
    public String getPatientPhone() {
        return patientPhone;
    }
}
