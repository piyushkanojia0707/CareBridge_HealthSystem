
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice = 0;

        while (choice != 4) {

            System.out.println("\n");
            System.out.println("========================================");
            System.out.println("       CAREBRIDGE HOSPITAL");
            System.out.println("     HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("========================================");

            System.out.println("1. Patient Management");
            System.out.println("2. Doctor Management");
            System.out.println("3. Appointment Management");
            System.out.println("4. Exit");

            System.out.println("========================================");
            System.out.print("Enter your choice: ");

            // Read user input
            String input = sc.nextLine();

            try {
                choice = Integer.parseInt(input);

            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            // Perform operation based on choice
            switch (choice) {

               case 1:
    PatientManagement.start(sc);
    break;
case 2:
    DoctorManagement.start(sc);
    break;

case 3:
    AppointmentManagement.start(sc);
    break;

case 4:
    System.out.println("Thank you for using CareBridge!");
    break;

                default:
                    System.out.println("\nInvalid choice! Please select 1-4.");
            }
        }

        sc.close();
    }
}
