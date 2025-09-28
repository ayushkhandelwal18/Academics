// Write a Java program to create a class called "ClubMembership" with attributes for
// member name, membership type, and duration. Create a subclass "PremiumMembership" that adds 
// attribute for banquet hall availability.
// Implement methods to calculate membership fees and check for special offers based on membership type. 

class ClubMembership {
    String name;
    String membershipType;
    int duration; // in months

    ClubMembership(String name, String membershipType, int duration) {
        this.name = name;
        this.membershipType = membershipType;
        this.duration = duration;
    }

    void show() {
        System.out.println("Member Name: " + name);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Duration: " + duration + " months");
    }

    int calculateFees() {
        int feePerMonth;
        if (membershipType.equalsIgnoreCase("Basic")) {
            feePerMonth = 1000;
        } else if (membershipType.equalsIgnoreCase("Gold")) {
            feePerMonth = 2000;
        } else {
            feePerMonth = 1500; // Default
        }
        return feePerMonth * duration;
    }

    void checkSpecialOffer() {
        if (duration >= 12) {
            System.out.println("Special Offer: 1 Month Free Extension!");
        } else {
            System.out.println("No special offers available.");
        }
    }
}

class PremiumMembership extends ClubMembership {
    boolean hasBanquetHall;

    PremiumMembership(String name, String membershipType, int duration, boolean hasBanquetHall) {
        super(name, membershipType, duration);
        this.hasBanquetHall = hasBanquetHall;
    }

    void show() {
        super.show();
        System.out.println("Banquet Hall Availability: " + (hasBanquetHall ? "Yes" : "No"));
    }

    // Optional: override fees for premium
    @Override
    int calculateFees() {
        int baseFee = super.calculateFees();
        if (hasBanquetHall) {
            baseFee += 5000; // additional cost
        }
        return baseFee;
    }
}

public class EighthProgram {
    public static void main(String[] args) {
        PremiumMembership p1 = new PremiumMembership("Ayush", "Gold", 14, true);
        System.out.println("--- Premium Membership Details ---");
        p1.show();

        System.out.println("Total Fees: ₹" + p1.calculateFees());
        p1.checkSpecialOffer();
    }
}
