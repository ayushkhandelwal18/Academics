class Parent {
    void display() { System.out.println("Parent Display"); }
}
class Child extends Parent {
    void display() {
        super.display(); // Parent ka display() call karega
        System.out.println("Child Display");
    }
}