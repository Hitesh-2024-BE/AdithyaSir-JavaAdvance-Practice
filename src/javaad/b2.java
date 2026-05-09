package javaad;

import java.util.Scanner;

class Shape {
 void area() {
     System.out.println("Area of shape");
 }
}


class Circle extends Shape {
 double radius;

 Circle(double radius) {
     this.radius = radius;
 }

 @Override
 void area() {
     double a = Math.PI * radius * radius;
     System.out.println("Area of Circle = " + a);
 }
}


class Rectangle extends Shape {
 double length, width;

 Rectangle(double length, double width) {
     this.length = length;
     this.width = width;
 }

 @Override
 void area() {
     double a = length * width;
     System.out.println("Area of Rectangle = " + a);
 }
}

class Triangle extends Shape {
 double base, height;

 Triangle(double base, double height) {
     this.base = base;
     this.height = height;
 }

 @Override
 void area() {
     double a = 0.5 * base * height;
     System.out.println("Area of Triangle = " + a);
 }
}

public class b2 {
 public static void main(String[] args) {
     Shape s;                   
     Scanner sc=new Scanner(System.in);
	
     while(true) {
     System.out.println("\n---- Area Calculation ----");
     System.out.println("1. Circle");
     System.out.println("2. Rectangle");
     System.out.println("3. Triangle");
     System.out.println("4. Exit");
     System.out.print("Enter your choice: ");
     int choice = sc.nextInt();

     switch (choice) {
         case 1:
	System.out.print("Enter radius of circle: ");
     int radius = sc.nextInt();
     s = new Circle(radius);         
     s.area();
     break;

         case 2:
     System.out.println();
     System.out.print("Enter length of rectangle: ");
     int length = sc.nextInt();
     System.out.print("Enter bradth of rectangle: ");
     int breadth = sc.nextInt();
     s = new Rectangle(length, breadth);   
     s.area(); 
     break;
     
         case 3:
     System.out.println();
     System.out.print("Enter base of triangle: ");
     int base = sc.nextInt();
     System.out.print("Enter height of triangle: ");
     int height = sc.nextInt();
     s = new Triangle(base, height);   
     s.area();  
     break;
     
         case 4:
        	 System.out.println("Prg exited successfully");
        	 System.exit(0);
        	 
         default:
             System.out.println("Invalid choice! Try again.");
     }
 } 
}
}