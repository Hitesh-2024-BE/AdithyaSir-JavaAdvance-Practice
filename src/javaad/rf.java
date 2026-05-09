package javaad;

import java.util.Scanner;

class Shape2 {
    void area() {
        System.out.println("Area of shape");
    }
}

class Circle2 extends Shape2 {
    double radius;
    Circle2(double radius) {
        this.radius = radius;
    }
    @Override
    void area() {
        double a = Math.PI * radius * radius;
        System.out.println("Area of Circle = " + a);
    }
}

class Rectangle2 extends Shape2 {
    double length, width;
    Rectangle2(double length, double width) {
        this.length = length;
        this.width = width;
    }
    @Override
    void area() {
        double a = length * width;
        System.out.println("Area of Rectangle = " + a);
    }
}

class Triangle2 extends Shape2{
    double base, height;
    Triangle2(double base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    void area() {
        double a = 0.5 * base * height;
        System.out.println("Area of Triangle = " + a);
    }
}

public class rf{

	
    public static void main() {
        Scanner sc = new Scanner(System.in);
        Shape2 s;

        while (true) {

            System.out.println("\n---- Area Menu ----");
            System.out.println("1. Circle");
            System.out.println("2. Rectangle");
            System.out.println("3. Triangle");
            System.out.print("Enter choice (Ctrl + H to Exit): ");

            // Read single key stroke
            int key = sc.next().charAt(0);

            
            System.out.println(key);
            if (key == 24) { 
                System.out.println("\nProgram Exited Successfully!");
                break;
            }

            switch (key) {

                case '1':
                    System.out.print("Enter radius: ");
                    double r = sc.nextDouble();
                    s = new Circle2(r);
                    s.area();
                    break;

                case '2':
                    System.out.print("Enter length: ");
                    double l = sc.nextDouble();
                    System.out.print("Enter breadth: ");
                    double b = sc.nextDouble();
                    s = new Rectangle2(l, b);
                    s.area();
                    break;

                case '3':
                    System.out.print("Enter base: ");
                    double base = sc.nextDouble();
                    System.out.print("Enter height: ");
                    double h = sc.nextDouble();
                    s = new Triangle2(base, h);
                    s.area();
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
