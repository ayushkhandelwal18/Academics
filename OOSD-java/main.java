class Parent {
    void show() { System.out.println("Parent method"); }
}
class Child extends Parent {
    void show() { System.out.println("Child method"); }
}
class Main {
    public static void main(String[] args) {
        Child obj = new Child(); // Run-time decision
        obj.show(); // "Child method" chalega
    }
}