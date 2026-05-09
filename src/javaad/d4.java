package javaad;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class d4 {

	public static void main(String[] args) {
		List <String> c = new LinkedList <>(); 
		 
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<=6;i++) {
			System.out.println("enter name:");
			String d= sc.next();
			c.add(d);
		}
		
		 System.out.print("Enter name to check: ");
	        String target = sc.next();

	        int count = 0;

	        for (String value : c) {
	        	System.out.println(value);
	            if (value.equals(target)) {
	                count++;
	            }
	        }

	        System.out.println("Element " + target + " appears " + count + " times.");
	
		System.out.println(c.toString());
	}

}
