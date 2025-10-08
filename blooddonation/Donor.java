package blooddonation;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Donor extends User {
    private String bloodgroup;
    private String lastdonationdate;
    public int age;
    private boolean donationstatus;
    private ArrayList<String> donationhistory;

    public Donor(String name, String password, String bloodgroup, String lastdonationdate, int age) {
        super(name, password);
        this.age = age;
        this.bloodgroup = bloodgroup;
        this.lastdonationdate = lastdonationdate;
        this.donationstatus = false;
        this.donationhistory = new ArrayList<>();
        if (lastdonationdate != null && !lastdonationdate.isEmpty()) {
            donationhistory.add("Previous: " + lastdonationdate);
        }
    }

    public String getBloodgroup() {
        return bloodgroup;
    }

    public void setLastdonationdate(String lastdonationdate) {
        this.lastdonationdate = lastdonationdate;
    }

    public boolean eligible() {
        if (age < 19 || age > 65) {
            System.out.println("❌ Sorry! Donor not eligible due to age restrictions.");
            return false;
        }
        if (!canDonateNow()) {
            System.out.println("❌ You must wait 3 months between donations.");
            return false;
        }
        System.out.println("✅ Eligibility check passed.");
        return true;
    }

    public boolean canDonateNow() {
        if (lastdonationdate == null || lastdonationdate.isEmpty()) return true;
        try {
            LocalDate lastDate = LocalDate.parse(lastdonationdate);
            long daysSinceLast = ChronoUnit.DAYS.between(lastDate, LocalDate.now());
            return daysSinceLast >= 90;
        } catch (Exception e) {
            return true;
        }
    }

    public void toggledonationstatus() {
        if (eligible()) {
            donationstatus = !donationstatus;
            System.out.println("🔄 Donation Status changed to: " + (donationstatus ? "Available ✅" : "Not Available ❌"));
        } else {
            System.out.println("⚠️ Donor is not eligible to toggle status.");
        }
    }

    public void viewdonationhistory() {
        System.out.println("\n📜 DONATION HISTORY:");
        if (donationhistory.isEmpty()) {
            System.out.println("No donations recorded.");
        } else {
            for (int i = 0; i < donationhistory.size(); i++) {
                System.out.println((i + 1) + ". " + donationhistory.get(i));
            }
        }
    }

    public void addDonation(String date) {
        if (eligible()) {
            donationhistory.add(date + " - Donated at registered center");
            setLastdonationdate(date);
            donationstatus = false;
            System.out.println("✔️ Donation recorded successfully.");
        } else {
            System.out.println("❌ Cannot record donation. Donor not eligible.");
        }
    }

    public void editProfile(String newBloodGroup, int newAge, String newPassword) {
        this.bloodgroup = newBloodGroup;
        this.age = newAge;
        this.password = newPassword;
        System.out.println("✅ Profile updated successfully!");
    }

    public boolean isDonationAvailable() {
        return donationstatus;
    }

    public String getLastDonationDate() {
        return lastdonationdate;
    }

    public ArrayList<String> getDonationHistory() {
        return donationhistory;
    }
}
