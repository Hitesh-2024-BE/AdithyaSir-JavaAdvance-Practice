package javaad;

import java.util.ArrayList;
import java.util.Scanner;

public class c1 {

	public static void main(String[] args) {
		ArrayList <Integer> a = new ArrayList <>(); 
		 Scanner sc= new Scanner(System.in);
		for(int i=0;i<=10;i++) {
			System.out.println("Enter");
			int b= sc.nextInt();
			
			a.add(b);
		}
		System.out.println(a.toString());
		
		int maxVal = a.get(0);
	    int minVal = a.get(0);

	    for (int val : a) {
	        if (val > maxVal) {
	            maxVal = val;
	        }
	        if (val < minVal) {
	            minVal = val;
	        }
	    }

	    System.out.println("Largest number: " + maxVal);
	    System.out.println("Smallest number: " + minVal);
	}

}
