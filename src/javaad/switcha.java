package javaad;

import java.util.Scanner;

class Rectangle1 {
    double length, breadth;
    Rectangle1(double l, double b) {
        length = l;
        breadth = b;
    }

    void findPerimeter1() {
        double area = (length*breadth);
        System.out.println("Perimeter of rectangle = " + area);
    }
}
class Triangle {
    double base, height;
    Triangle(double l, double b) {
        base = l;
        height = b;
    }

    void findPerimeter() {
        double area =(0.5 *base * height);
        System.out.println("Area of Triangle = " + area);
    }
}
class Square {
    double length;
    Square(double l) {
        length = l;
    }

    void findPerimeter() {
        double area = (length) * (length);
        System.out.println("Perimeter of Square = " + area);
    }
}
public class switcha {

	public static void main(String[] args) {

	        Rectangle1 rect = new Rectangle1(7,7);
	        Triangle tr= new Triangle(54.5,23);
	        Square sq=new Square(4);
	        
	        Scanner sc=new Scanner(System.in);
			System.out.println("Enter a number:");
			int a=sc.nextInt();
			switch (a) {
			case 1 ->  rect.findPerimeter1(); 
			case 2 ->  tr.findPerimeter();
			case 3 ->  sq.findPerimeter();
			}
	}
	}

