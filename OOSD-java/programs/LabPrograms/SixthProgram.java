// Write a Java program to create an interface called Animal with a method called sound(). 
// Create another interface called Mammal that inherits the members of Animal and has a method called eat(). 
// Create a subclass Dog that implements Mammal interface and override the methods.
// Demonstrate the concept of interface inheritance.

interface Animal{
    void sound();
}

interface Mammal extends Animal{
    void eat();
}

class Dog implements Mammal{
    public void sound(){
        System.out.println("Dog barks.");
    }

    public void eat(){
        System.out.println("Dog eats meat.");
    }
}

public class SixthProgram{
    public static void main(String[] args){
        Dog d1 = new Dog();
        d1.sound();
        d1.eat();
    }
}