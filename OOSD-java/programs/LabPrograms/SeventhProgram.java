// Write a program to create an inner class “Inner” inside a class “Outer”.
// The Inner class should have a method print(). Create another class SubClass that extends the Inner class.
// Write a program to demonstrate the usage of the inner class inheritance

//✅ 1. Non-static Inner Class Inheritance (outer.super()) Required
class Outer {
    class Inner {
        void print() {
            System.out.println("This is an inner class method.");
        }
    }
}

class SubClass extends Outer.Inner {
    SubClass(Outer outer) {
        outer.super();  // Important for non-static inner class
    }

    void show() {
        System.out.println("Subclass extending Inner class.");
    }
}

public class SeventhProgram {
    public static void main(String[] args) {
        Outer outerObj = new Outer();
        SubClass obj = new SubClass(outerObj);
        obj.print();
        obj.show();
    }
}

//✅ 2. Static Inner Class Inheritance (No outer.super() Needed)
// class Outer {
//     static class Inner {
//         void print() {
//             System.out.println("This is a static inner class method.");
//         }
//     }
// }

// class SubClass extends Outer.Inner {
//     void show() {
//         System.out.println("Subclass extending static Inner class.");
//     }
// }

// public class SeventhStaticVersion {
//     public static void main(String[] args) {
//         SubClass obj = new SubClass();
//         obj.print();
//         obj.show();
//     }
// }
