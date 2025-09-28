class student{
    String name;
    int age;

    student(){
        System.out.println("default Constructor called");
    }

    student (String name){
        this.name = name;
    }

    student (int age){
        this.age = age;
    }

    student (String name, int age){
        this.name = name;
        this.age = age;
    }
    
    void display(){
        System.out.println("Name: "+name+" Age: "+age);
    }

    public static void main(String[] args){
        student s1 = new student("ayush");
        student s2 = new student("ankit");
        student s3 = new student("sakshi",20);
        student s4 = new student(40);
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}

