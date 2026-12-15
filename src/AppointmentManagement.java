
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class AppointmentManagement {

    public static void start(Scanner sc) {

        int choice = 0;

        while (choice != 5) {

            System.out.println("\n===== APPOINTMENT MANAGEMENT =====");
            System.out.println("1. Book Appointment");
            System.out.println("2. View All Appointments");
            System.out.println("3. Search Appointment");
            System.out.println("4. Delete Appointment");
            System.out.println("5. Back to Main Menu");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {

                case 1:
                    bookAppointment(sc);
                    break;

                case 2:
                    viewAppointments();
                    break;

                case 3:
                    searchAppointment(sc);
                    break;

                case 4:
                    deleteAppointment(sc);
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Book Appointment
    public static void bookAppointment(Scanner sc) {

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Appointment ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Patient ID: ");
            int patientId = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Doctor ID: ");
            int doctorId = Integer.parseInt(sc.nextLine());

            // Check whether patient exists
            String patientCheck =
                "SELECT * FROM patients WHERE patient_id = ?";

            PreparedStatement ps1 =
                con.prepareStatement(patientCheck);

            ps1.setInt(1, patientId);

            ResultSet rs1 = ps1.executeQuery();

            if (!rs1.next()) {
                System.out.println("Patient ID does not exist!");
                return;
            }

            // Check whether doctor exists
            String doctorCheck =
                "SELECT * FROM doctors WHERE doctor_id = ?";

            PreparedStatement ps2 =
                con.prepareStatement(doctorCheck);

            ps2.setInt(1, doctorId);

            ResultSet rs2 = ps2.executeQuery();

            if (!rs2.next()) {
                System.out.println("Doctor ID does not exist!");
                return;
            }

            System.out.print("Enter Date (DD-MM-YYYY): ");
            String date = sc.nextLine();

            System.out.print("Enter Reason: ");
            String reason = sc.nextLine();

            String sql =
                "INSERT INTO appointments VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setInt(2, patientId);
            ps.setInt(3, doctorId);
            ps.setString(4, date);
            ps.setString(5, reason);

            ps.executeUpdate();

            System.out.println("Appointment Booked Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // View All Appointments
    public static void viewAppointments() {

        String sql = "SELECT * FROM appointments";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (!rs.isBeforeFirst()) {
                System.out.println("No Appointments Found!");
                return;
            }

            while (rs.next()) {

                System.out.println("\n--------------------------");

                System.out.println(
                    "Appointment ID: " +
                    rs.getInt("appointment_id")
                );

                System.out.println(
                    "Patient ID: " +
                    rs.getInt("patient_id")
                );

                System.out.println(
                    "Doctor ID: " +
                    rs.getInt("doctor_id")
                );

                System.out.println(
                    "Date: " +
                    rs.getString("appointment_date")
                );

                System.out.println(
                    "Reason: " +
                    rs.getString("reason")
                );

                System.out.println("--------------------------");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Search Appointment
    public static void searchAppointment(Scanner sc) {

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Appointment ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql =
                "SELECT * FROM appointments WHERE appointment_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nAppointment Found!");

                System.out.println(
                    "Appointment ID: " +
                    rs.getInt("appointment_id")
                );

                System.out.println(
                    "Patient ID: " +
                    rs.getInt("patient_id")
                );

                System.out.println(
                    "Doctor ID: " +
                    rs.getInt("doctor_id")
                );

                System.out.println(
                    "Date: " +
                    rs.getString("appointment_date")
                );

                System.out.println(
                    "Reason: " +
                    rs.getString("reason")
                );

            } else {
                System.out.println("Appointment Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Delete Appointment
    public static void deleteAppointment(Scanner sc) {

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Appointment ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql =
                "DELETE FROM appointments WHERE appointment_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Appointment Deleted Successfully!");
            } else {
                System.out.println("Appointment Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
