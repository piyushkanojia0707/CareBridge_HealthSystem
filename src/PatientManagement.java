
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class PatientManagement {

    public static void start(Scanner sc) {

        int choice = 0;

        while (choice != 6) {

            System.out.println("\n===== PATIENT MANAGEMENT =====");
            System.out.println("1. Register Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Patient");
            System.out.println("5. Delete Patient");
            System.out.println("6. Back to Main Menu");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {

                case 1:
                    registerPatient(sc);
                    break;

                case 2:
                    viewPatients();
                    break;

                case 3:
                    searchPatient(sc);
                    break;

                case 4:
                    updatePatient(sc);
                    break;

                case 5:
                    deletePatient(sc);
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Register Patient
    public static void registerPatient(Scanner sc) {

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Patient ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String check = "SELECT * FROM patients WHERE patient_id = ?";

            PreparedStatement checkStmt = con.prepareStatement(check);
            checkStmt.setInt(1, id);

            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                System.out.println("Patient ID already exists!");
                return;
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Gender: ");
            String gender = sc.nextLine();

            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            String sql = "INSERT INTO patients VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, gender);
            ps.setString(5, phone);

            ps.executeUpdate();

            System.out.println("Patient registered successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // View All Patients
    public static void viewPatients() {

        String sql = "SELECT * FROM patients";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (!rs.isBeforeFirst()) {
                System.out.println("No patients found!");
                return;
            }

            while (rs.next()) {

                System.out.println("\n--------------------------");
                System.out.println("Patient ID: " + rs.getInt("patient_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("--------------------------");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Search Patient
    public static void searchPatient(Scanner sc) {

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Patient ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql = "SELECT * FROM patients WHERE patient_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Patient Found!");
                System.out.println("Patient ID: " + rs.getInt("patient_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Phone: " + rs.getString("phone"));

            } else {
                System.out.println("Patient not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Update Patient
    public static void updatePatient(Scanner sc) {

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Patient ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql = "UPDATE patients SET name=?, age=?, gender=?, phone=? WHERE patient_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter New Name: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Enter New Age: ");
            ps.setInt(2, Integer.parseInt(sc.nextLine()));

            System.out.print("Enter New Gender: ");
            ps.setString(3, sc.nextLine());

            System.out.print("Enter New Phone: ");
            ps.setString(4, sc.nextLine());

            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient updated successfully!");
            } else {
                System.out.println("Patient not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Delete Patient
    public static void deletePatient(Scanner sc) {

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Patient ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql = "DELETE FROM patients WHERE patient_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient deleted successfully!");
            } else {
                System.out.println("Patient not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
