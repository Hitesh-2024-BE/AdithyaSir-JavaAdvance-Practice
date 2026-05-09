package javaad;

import java.util.Scanner;
import java.util.Stack;

public class Vector4 {
public static void main(String[] args) {
		
		Stack <Integer> s= new Stack <>();
		Scanner sc =new Scanner(System.in);
		
		  for (int i = 1; i <= 10; i++) {
	        	 System.out.println("Enter integers "+i+":");
	            int value = sc.nextInt();
	            s.add(value);
	        }

		System.out.println(s.toString());
		
		for(int j=3;j>0;j--) {
			s.pop();
			
		}
		System.out.println(s.toString());
	
	}
}
