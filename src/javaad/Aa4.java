package javaad;
import java.util.Scanner;

 class Employee2 {
    String name;
    int id;
    double salary;

    public Employee2() {
        this.name = "Unknown";
        this.id = 0;
        this.salary = 0.0;
    }

    public Employee2(String name, int id) {
        this.name = name;
        this.id = id;
        this.salary = 30000.00;
    }

    public Employee2(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Name: " + name + ", ID: " + id + ", Salary: " + salary);
    }
 }
    public class Aa4{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Employee Salary: ");
        double salary = sc.nextDouble();
       
        Employee2 emp1 = new Employee2();

       
        Employee2 emp2 = new Employee2(name, id);
        sc.nextLine();

        Employee2 emp3 = new Employee2(name, id, salary);

        System.out.println("\nEmployee Details:");
        emp1.displayDetails();
        System.out.println();
        emp2.displayDetails();
        System.out.println();
        emp3.displayDetails();
    }
}

