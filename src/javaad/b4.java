package javaad;

import java.util.Scanner;

class Employee1 {

 public double Salary() {
     return 0.0; 
 }
 public void displayInfo() {
	 
 }
}
class Manager1 extends Employee1 {
 double baseSalary;
String name;
 public Manager1(String name, double baseSalary) {
     this.name=name;
     this.baseSalary=baseSalary;
   }
 @Override
 public double Salary() {
     return baseSalary;
 }
 public void displayInfo() {
     System.out.println("Name:"+name);
     System.out.println("Role: Manager");
     System.out.println("Base Salary: $" + baseSalary);
 }
}
class Programmer extends Employee1 {
	 double baseSalary;
	String name;
	 public Programmer(String name, double baseSalary) {
	     this.name=name;
	     this.baseSalary=baseSalary;
	   }
	 @Override
	 public double Salary() {
	     return baseSalary;
	 }
	 public void displayInfo() {
	     System.out.println("Name:"+name);
	     System.out.println("Role: Programmer");
	     System.out.println("Base Salary: $" + baseSalary);
	 }
	}

public class b4 {
 public static void main(String[] args) {
   
	 Scanner sc = new Scanner(System.in);
	 
	 System.out.print("Enter Manager Name: ");
     String mName = sc.nextLine();
     System.out.print("Enter Manager Base Salary: ");
     double mSalary = sc.nextDouble();
     sc.nextLine(); 
     Employee1 emp1 = new Manager1(mName, mSalary);

     System.out.print("Enter Programmer Name: ");
     String pName = sc.nextLine();
     System.out.print("Enter Programmer Base Salary: ");
     double pSalary = sc.nextDouble();

     Employee1 emp2 = new Programmer(pName, pSalary);

     System.out.println("--- Employee Details ---");

     emp1.Salary();
     emp1.displayInfo();
  
     System.out.println();
     emp2.Salary();
     emp2.displayInfo();
 }
}