
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class DoctorManagement {

    public static void start(Scanner sc) {

        int choice = 0;

        while (choice != 6) {

            System.out.println("\n===== DOCTOR MANAGEMENT =====");
            System.out.println("1. Register Doctor");
            System.out.println("2. View All Doctors");
            System.out.println("3. Search Doctor");
            System.out.println("4. Update Doctor");
            System.out.println("5. Delete Doctor");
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
                    registerDoctor(sc);
                    break;

                case 2:
                    viewDoctors();
                    break;

                case 3:
                    searchDoctor(sc);
                    break;

                case 4:
                    updateDoctor(sc);
                    break;

                case 5:
                    deleteDoctor(sc);
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Register Doctor
    public static void registerDoctor(Scanner sc) {

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Doctor ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String check = "SELECT * FROM doctors WHERE doctor_id = ?";

            PreparedStatement checkStmt = con.prepareStatement(check);
            checkStmt.setInt(1, id);

            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                System.out.println("Doctor ID already exists!");
                return;
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Specialization: ");
            String specialization = sc.nextLine();

            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();

            String sql = "INSERT INTO doctors VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, specialization);
            ps.setString(4, phone);

            ps.executeUpdate();

            System.out.println("Doctor registered successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // View All Doctors
    public static void viewDoctors() {

        String sql = "SELECT * FROM doctors";

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (!rs.isBeforeFirst()) {
                System.out.println("No doctors found!");
                return;
            }

            while (rs.next()) {

                System.out.println("\n--------------------------");
                System.out.println("Doctor ID: " + rs.getInt("doctor_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Specialization: " + rs.getString("specialization"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("--------------------------");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Search Doctor
    public static void searchDoctor(Scanner sc) {

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Doctor ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql = "SELECT * FROM doctors WHERE doctor_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Doctor Found!");
                System.out.println("Doctor ID: " + rs.getInt("doctor_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Specialization: " + rs.getString("specialization"));
                System.out.println("Phone: " + rs.getString("phone"));

            } else {
                System.out.println("Doctor not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Update Doctor
    public static void updateDoctor(Scanner sc) {

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Doctor ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql = "UPDATE doctors SET name=?, specialization=?, phone=? WHERE doctor_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter New Name: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Enter New Specialization: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Enter New Phone: ");
            ps.setString(3, sc.nextLine());

            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Doctor updated successfully!");
            } else {
                System.out.println("Doctor not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Delete Doctor
    public static void deleteDoctor(Scanner sc) {

        try (Connection con = DatabaseConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Doctor ID: ");
            int id = Integer.parseInt(sc.nextLine());

            String sql = "DELETE FROM doctors WHERE doctor_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Doctor deleted successfully!");
            } else {
                System.out.println("Doctor not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
