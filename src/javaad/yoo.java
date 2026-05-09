package javaad;
import java.util.Scanner;
	class Circle1{
		double radius;
		Circle1(double r) {
			radius = r; 
		}
		void findArea() {
			double area = 3.14*radius*radius;
			System.out.println("Area of circle "+ area);
		}
	}

	public class yoo {

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the radius of circle");
			double r= sc.nextDouble();
			Circle1 c1 = new Circle1(r);
			c1.findArea();
			sc.close();
		}

	}

