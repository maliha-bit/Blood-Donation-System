package blooddonation;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Donor> donors = new ArrayList<>();
        ArrayList<Patient> patients = new ArrayList<>();
        SignupDonor signupDonor = new SignupDonor(donors);
        SignupPatient signupPatient = new SignupPatient(patients);
        LoginDonor loginDonor = new LoginDonor(donors);
        LoginPatient loginPatient = new LoginPatient(patients, donors);

        while (true) {
            System.out.println("\n===== BLOOD DONATION SYSTEM =====");
            System.out.println("1. Register as Donor");
            System.out.println("2. Register as Patient");
            System.out.println("3. Login as Donor");
            System.out.println("4. Login as Patient");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> signupDonor.signup();
                case 2 -> signupPatient.signup();
                case 3 -> loginDonor.login();
                case 4 -> loginPatient.login();
                case 5 -> {
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
