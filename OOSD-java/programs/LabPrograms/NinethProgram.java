// Write a Java program to demonstrate the execution order of static 
// and non-static blocks in inheritance.

class Parent {
    static {
        System.out.println("Static Block of Parent");
    }

    {
        System.out.println("Non-Static Block of Parent");
    }

    Parent() {
        System.out.println("Constructor of Parent");
    }
}

class Child extends Parent {
    static {
        System.out.println("Static Block of Child");
    }

    {
        System.out.println("Non-Static Block of Child");
    }

    Child() {
        System.out.println("Constructor of Child");
    }
}

public class NinethProgram {
    public static void main(String[] args) {
        System.out.println("Main Method Starts");
        Child c = new Child();
        System.out.println("Main Method Ends");
    }
}
