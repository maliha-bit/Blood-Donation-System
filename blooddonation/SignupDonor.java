package blooddonation;

import java.util.ArrayList;
import java.util.Scanner;

public class SignupDonor {
    private ArrayList<Donor> donors;
    Scanner sc = new Scanner(System.in);

    public SignupDonor(ArrayList<Donor> donors) {
        this.donors = donors;
    }

    public void signup() {
        System.out.println("----- DONOR SIGNUP -----");
        System.out.print("Enter Username: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Username cannot be empty.");
            return;
        }

        for (Donor donor : donors) {
            if (donor.getName().equals(name)) {
                System.out.println("Username already exists.");
                return;
            }
        }

        System.out.print("Enter Password: ");
        String password = sc.nextLine().trim();
        if (password.isEmpty()) {
            System.out.println("Password cannot be empty.");
            return;
        }

        System.out.print("Enter Blood Group: ");
        String bloodgroup = sc.nextLine().trim();

        System.out.print("Enter Last Donation Date (YYYY-MM-DD, leave blank if none): ");
        String lastDonationDate = sc.nextLine().trim();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        donors.add(new Donor(name, password, bloodgroup, lastDonationDate.isEmpty() ? null : lastDonationDate, age));
        System.out.println("Donor registered successfully!");
    }
}
