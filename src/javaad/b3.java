package javaad;

import java.util.Scanner;

class SumCalculator {

    int sum(int a, int b) {
        return a + b;
    }

    int sum(int a, int b, int c) {
        return a + b + c;
    }

    double sum(int a, double b) {
        return a + b;
    }
}

public class b3 {
    public static void main(String[] args) {
        SumCalculator calc = new SumCalculator();

        Scanner sc= new Scanner(System.in); 
        System.out.print("Enter two integers: ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int s1 = calc.sum(n1, n2);

        System.out.print("Enter three integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int s2 = calc.sum(a, b, c);

        System.out.print("Enter one integer and one double: ");
        int x = sc.nextInt();
        double y = sc.nextDouble();
        double s3 = calc.sum(x, y);
           
        System.out.println("Sum of two integers = " + s1);
        System.out.println("Sum of three integers = " + s2);
        System.out.println("Sum of int and double = " + s3);
    }
}
