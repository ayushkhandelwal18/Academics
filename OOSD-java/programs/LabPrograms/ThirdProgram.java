class Hotel {
    String address;
    int noOfFloors;
    int totalArea;

    void set(String address, int noOfFloors, int totalArea) {
        this.address = address;
        this.noOfFloors = noOfFloors;
        this.totalArea = totalArea;
    }

    void display() {
        System.out.println("Address: " + address);
        System.out.println("Number of Floors: " + noOfFloors);
        System.out.println("Total Area: " + totalArea + " sq.ft");
    }

    void totalAmount() {
        System.out.println("Base Hotel class - No specific calculation.");
    }
}

class Residential extends Hotel {
    int noOfRooms;

    void setResidential(String address, int noOfFloors, int totalArea, int noOfRooms) {
        super.set(address, noOfFloors, totalArea);
        this.noOfRooms = noOfRooms;
    }

    void totalAmount() {
        int amount = noOfRooms * 1000; // ₹1000 per room
        display();
        System.out.println("Number of Rooms: " + noOfRooms);
        System.out.println("Total Amount: ₹" + amount);
    }
}

class Commercial extends Hotel {
    int officeSpace; // in sq.ft

    void setCommercial(String address, int noOfFloors, int totalArea, int officeSpace) {
        super.set(address, noOfFloors, totalArea);
        this.officeSpace = officeSpace;
    }

    void totalAmount() {
        int amount = officeSpace * 500; // ₹500 per sq.ft
        display();
        System.out.println("Office Space: " + officeSpace + " sq.ft");
        System.out.println("Total Amount: ₹" + amount);
    }
}

public class ThirdProgram {
    public static void main(String[] args) {
        Residential res = new Residential();
        res.setResidential("Jaipur", 5, 3000, 20);
        System.out.println("\n--- Residential Hotel ---");
        res.totalAmount();

        Commercial com = new Commercial();
        com.setCommercial("Delhi", 10, 6000, 2500);
        System.out.println("\n--- Commercial Hotel ---");
        com.totalAmount();
    }
}
