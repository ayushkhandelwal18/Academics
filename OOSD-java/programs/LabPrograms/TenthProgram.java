// Write a Java program to create a class called Library with 
// instance variables libraryName and books (an array of strings). 
// Implement a parameterized constructor that initializes these variables. 
// Print the values of the variables.

import java.util.Scanner;

class Library {
    String libraryName;
    String[] books;

    Library(String libraryName, String[] books) {
        this.libraryName = libraryName;
        this.books = books;
    }

    void display() {
        System.out.println("Library Name: " + libraryName);
        System.out.print("Books: ");
        for (String book : books) {
            System.out.print(book + " ");
        }
        System.out.println(); // new line after printing books
    }
}

public class TenthProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Library Name: ");
        String libraryName = sc.nextLine();

        System.out.print("Enter number of books: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        String[] bookList = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of book " + (i + 1) + ": ");
            bookList[i] = sc.nextLine();
        }

        Library lib = new Library(libraryName, bookList);
        System.out.println("\n--- Library Details ---");
        lib.display();

        sc.close();
    }
}
