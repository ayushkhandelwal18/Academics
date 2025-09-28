class Person {
    String name;
    int age;
    String gender;

    void set(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    void show() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
    }

    void vote() {
        if (age >= 18) {
            System.out.println(name + " is eligible to vote.");
        } else {
            System.out.println(name + " is NOT eligible to vote.");
        }
    }
}

class Student extends Person {
    String studentId;
    String stream;

    void set(String name, int age, String gender, String studentId, String stream) {
        // Call parent class method
        super.set(name, age, gender);
        this.studentId = studentId;
        this.stream = stream;
    }

    void show() {
        super.show(); // reuse parent show
        System.out.println("Student ID: " + studentId);
        System.out.println("Stream: " + stream);
    }
}

public class FirstProgram {
    public static void main(String[] args) {
        Person p1 = new Person();
        p1.set("Ayush", 20, "Male");
        p1.show();
        p1.vote();

        System.out.println();

        Student s1 = new Student();
        s1.set("Ayush", 20, "Male", "12345", "CSE");
        s1.show();
        s1.vote(); // inherited method
    }
}
