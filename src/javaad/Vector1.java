package javaad;

import java.util.Scanner;
import java.util.Vector;

public class Vector1 {

	public static void main(String[] args) {
		
		        Scanner sc = new Scanner(System.in);

		        Vector<Integer> numbers = new Vector<>();
		        
		        for (int i = 1; i <= 10; i++) {
		        	 System.out.println("Enter integers "+i+":");
		            int value = sc.nextInt();
		            numbers.add(value);
		        }

		        System.out.println("Even numbers are:");
		        for (int num : numbers) {
		            if (num % 2 == 0) {
		                System.out.println(num);
		            }
		        }

		        sc.close();
	}

}
