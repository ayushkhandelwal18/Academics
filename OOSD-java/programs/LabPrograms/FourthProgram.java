import java.util.Scanner;

class Horse {
    String name;
    String breed;

    // Constructor
    Horse(String name, String breed) {
        this.name = name;
        this.breed = breed; 
    }

    // Setter method to update values
    void updateHorse(String name, String breed) {
        this.name = name;
        this.breed = breed; 
        System.out.println("Horse details updated.");
    }

    // Display method
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Breed: " + breed);
    }
}

public class FourthProgram {
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);

        System.out.println("Enter horse name:");
        String name = sc.nextLine();

        System.out.println("Enter horse breed:");
        String breed = sc.nextLine();

        Horse h1=new Horse(name,breed);
        System.out.println("--- Original Horse Details ---");
        h1.display();

        // Taking input for update
        System.out.println("\nEnter new details to update the horse:");
        System.out.print("New Name: ");
        String name2 = sc.nextLine();

        System.out.print("New Breed: ");
        String breed2 = sc.nextLine();

        h1.updateHorse(name2, breed2);
        System.out.println("--- Updated Horse Details ---");
        h1.display();

        sc.close();

       
    }
}
