package javaad;
import java.util.Scanner;

		class Rectangle {
		    double length, breadth;
		    Rectangle(double l, double b) {
		        length = l;
		        breadth = b;
		    }

		    void findPerimeter() {
		        double perimeter = 2 * (length + breadth);
		        System.out.println("Perimeter of rectangle = " + perimeter);
		    }
		}

		public class ja {
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter length: ");
		        double length = sc.nextDouble();

		        System.out.print("Enter breadth: ");
		        double breadth = sc.nextDouble();

		        Rectangle rect = new Rectangle(length, breadth);
		        rect.findPerimeter();  

		        sc.close();
		    }
		
	}


