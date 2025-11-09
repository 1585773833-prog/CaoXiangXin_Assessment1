import java.util.ArrayList;
import java.util.List;

/**
 * Health Service Appointment System Main Program
 * Implements object creation, collection management, and user interaction logic
 */
public class HealthServiceSystem {
    // Appointment collection (managed using ArrayList)
    private static List<Appointment> appointmentList = new ArrayList<>();

    public static void main(String[] args) {
        // Part 3 – Using classes and objects
        System.out.println("=== Part 3: Doctor Objects ===");

        // Create 3 general practitioner objects
        GeneralPractitioner gp1 = new GeneralPractitioner("1001", "Dr. Smith", "MBBS", 20);
        GeneralPractitioner gp2 = new GeneralPractitioner("1002", "Dr. Lee", "MBBS, FRACGP", 15);
        GeneralPractitioner gp3 = new GeneralPractitioner("1003", "Dr. Patel", "MBBS", 18);

        // Create 2 cardiologist objects
        String[] cond1 = {"Coronary Artery Disease", "Heart Failure"};
        Cardiologist cardio1 = new Cardiologist("2001", "Dr. Wong", "MD, FACC", cond1);

        String[] cond2 = {"Arrhythmia", "Valvular Heart Disease"};
        Cardiologist cardio2 = new Cardiologist("2002", "Dr. Kim", "MD, FACC", cond2);

        // Print all doctor information (polymorphism: unified call to parent method, executing subclass implementation)
        gp1.printDetails();
        System.out.println();
        gp2.printDetails();
        System.out.println();
        gp3.printDetails();
        System.out.println();
        cardio1.printDetails();
        System.out.println();
        cardio2.printDetails();

        System.out.println("\n------------------------------");

        // Part 5 – Collection of appointments
        System.out.println("\n=== Part 5: Appointment Management ===");

        // Create and add appointments (validation logic in createAppointment)
        createAppointment("John Doe", "0412345678", "09:30", gp1);
        createAppointment("Jane Smith", "0487654321", "10:15", gp2);
        createAppointment("Bob Wilson", "0423456789", "14:00", cardio1);
        createAppointment("Alice Brown", "0498765432", "15:30", cardio2);

        // Print all appointments
        System.out.println("\nAll Appointments:");
        printExistingAppointments();

        // Cancel an appointment (by phone number)
        System.out.println("\nCanceling appointment for phone: 0487654321");
        cancelBooking("0487654321");

        // Print appointments after cancellation
        System.out.println("\nAppointments after cancellation:");
        printExistingAppointments();
    }

    /**
     * Create appointment (with information validation)
     * Demonstrates data validity checking
     */
    private static void createAppointment(String patientName, String phone, String timeSlot, HealthProfessional doctor) {
        // Validation logic: non-empty check + format validation
        if (patientName == null || patientName.trim().isEmpty()) {
            System.out.println("Error: Patient name cannot be empty");
            return;
        }
        if (phone == null || !phone.matches("04\\d{8}")) {  // Australian mobile phone format
            System.out.println("Error: Invalid phone number (must be 10 digits starting with 04)");
            return;
        }
        if (timeSlot == null || !timeSlot.matches("([01]\\d|2[0-3]):[0-5]\\d")) {  // HH:MM format
            System.out.println("Error: Invalid time slot (use HH:MM)");
            return;
        }
        if (doctor == null) {
            System.out.println("Error: Doctor cannot be null");
            return;
        }

        // Validation passed, add to collection
        Appointment appt = new Appointment(patientName, phone, timeSlot, doctor);
        appointmentList.add(appt);
        System.out.println("Appointment created successfully for " + patientName);
    }

    /**
     * Print all existing appointments
     */
    private static void printExistingAppointments() {
        if (appointmentList.isEmpty()) {
            System.out.println("No existing appointments");
            return;
        }
        for (Appointment appt : appointmentList) {
            appt.printAppointmentDetails();
            System.out.println();  // Separate each appointment
        }
    }

    /**
     * Cancel appointment (by phone number)
     */
    private static void cancelBooking(String phone) {
        boolean removed = appointmentList.removeIf(appt -> appt.getPatientPhone().equals(phone));
        if (removed) {
            System.out.println("Appointment(s) with phone " + phone + " canceled");
        } else {
            System.out.println("No appointment found with phone: " + phone);
        }
    }
}
