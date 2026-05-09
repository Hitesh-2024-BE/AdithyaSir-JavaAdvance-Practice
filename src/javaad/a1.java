package javaad;

import java.util.Scanner;

class Employee{
	String name;
	int salary;
	public void displayInfo(String name,int salary) {
		this.name=name;
		this.salary=salary;
		System.out.println("Name: "+name+"\n"+"Salary: "+salary);
	}
}
class Manager extends Employee{
	public void showDepartment(String d) {
		System.out.println("Department: "+d);
	}
}
public class a1 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter salary: ");
        int salary = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Enter department: ");
        String d = sc.nextLine();
		Manager obj=new Manager ();
		obj.displayInfo(name,salary);
		obj.showDepartment(d);
	}

}
