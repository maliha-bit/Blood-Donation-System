package blooddonation;

import java.util.ArrayList;
import java.util.Scanner;

public class LoginDonor {
    private ArrayList<Donor> donors;
    Scanner sc = new Scanner(System.in);

    public LoginDonor(ArrayList<Donor> donors) {
        this.donors = donors;
    }

    public void login() {
        System.out.println("----- DONOR LOGIN -----");
        System.out.print("Enter Username: ");
        String name = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        for (Donor donor : donors) {
            if (donor.getName().equals(name) && donor.verifypass(password)) {
                System.out.println("✅ Login successful. Welcome, " + name + "!");
                donorMenu(donor);
                return;
            }
        }
        System.out.println("❌ Invalid credentials.");
    }

    private void donorMenu(Donor donor) {
        while (true) {
            System.out.println("\n--- DONOR MENU ---");
            System.out.println("1. Toggle Donation Status");
            System.out.println("2. View Donation History");
            System.out.println("3. Add New Donation");
            System.out.println("4. Edit Profile");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> donor.toggledonationstatus();
                case 2 -> donor.viewdonationhistory();
                case 3 -> {
                    System.out.print("Enter donation date (YYYY-MM-DD): ");
                    String date = sc.nextLine().trim();
                    donor.addDonation(date);
                }
                case 4 -> {
                    System.out.print("Enter new blood group: ");
                    String bg = sc.nextLine().trim();
                    System.out.print("Enter new age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new password: ");
                    String pass = sc.nextLine().trim();
                    donor.editProfile(bg, age, pass);
                }
                case 5 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
