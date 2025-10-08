package blooddonation;

import java.util.ArrayList;
import java.util.Scanner;

public class SignupPatient {
    private ArrayList<Patient> patients;
    Scanner sc = new Scanner(System.in);

    public SignupPatient(ArrayList<Patient> patients) {
        this.patients = patients;
    }

    public void signup() {
        System.out.println("----- PATIENT SIGNUP -----");
        System.out.print("Enter Username: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Username cannot be empty.");
            return;
        }

        for (Patient patient : patients) {
            if (patient.getName().equals(name)) {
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

        patients.add(new Patient(name, password));
        System.out.println("Patient registered successfully!");
    }
}
