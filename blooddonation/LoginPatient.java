package blooddonation;

import java.util.ArrayList;
import java.util.Scanner;

public class LoginPatient {
    private ArrayList<Patient> patients;
    private ArrayList<Donor> donors;
    Scanner sc = new Scanner(System.in);

    public LoginPatient(ArrayList<Patient> patients, ArrayList<Donor> donors) {
        this.patients = patients;
        this.donors = donors;
    }

    public void login() {
        System.out.println("----- PATIENT LOGIN -----");
        System.out.print("Enter Username: ");
        String name = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        for (Patient patient : patients) {
            if (patient.getName().equals(name) && patient.verifypass(password)) {
                System.out.println("✅ Login successful. Welcome, " + name + "!");
                patientMenu();
                return;
            }
        }
        System.out.println("❌ Invalid credentials.");
    }

    private void patientMenu() {
        while (true) {
            System.out.println("\n--- PATIENT MENU ---");
            System.out.println("1. Search for Available Donors");
            System.out.println("2. Logout");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> searchDonors();
                case 2 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void searchDonors() {
        System.out.print("Enter required blood group: ");
        String group = sc.nextLine().trim().toUpperCase();

        boolean found = false;
        System.out.println("\n🔍 Searching for available donors...");
        for (Donor donor : donors) {
            if (donor.getBloodgroup().equalsIgnoreCase(group) && donor.isDonationAvailable()) {
                found = true;
                System.out.println("- Donor: " + donor.getName() + " | Blood Group: " + donor.getBloodgroup());
            }
        }
        if (!found) {
            System.out.println("❌ No available donors found for blood group: " + group);
        }
    }
}
