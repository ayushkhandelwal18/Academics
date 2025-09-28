class Worker{
    String name;
    String JobTitle;
    String Department;
    int Salary;

    Worker(String name, String JobTitle, String Department, int Salary){
        this.name = name;
        this.JobTitle = JobTitle;
        this.Department = Department;
        this.Salary = Salary;
    }

    void display(){
        System.out.println("Name: " + name);
        System.out.println("Job Title: " + JobTitle);
        System.out.println("Department: " + Department);
        System.out.println("Salary: " + Salary);
    }

    void updatesalary(int newSalary){
        this.Salary = newSalary;
        System.out.println("Salary updated to: " + Salary);
    }
}

public class FifthProgra{
    public static void main(String[] args){
        Worker w1=new Worker("Ayush", "Software Engineer", "IT", 50000);
        System.out.println("--- Original Worker Details ---");
        w1.display();

        System.out.println("\nEnter new salary to update the worker:");
        int newSalary = 60000; // Example new salary
        w1.updatesalary(newSalary);

    }
    
}