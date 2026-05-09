package javaad;

import java.util.HashSet;
import java.util.Scanner;

public class HashSet4 {

	public static void main(String[] args) {
		 Scanner scanner = new Scanner(System.in);
		        HashSet<String> fruits = new HashSet<>();

		        fruits.add("Apple");
		        fruits.add("Banana");
		        fruits.add("Orange");
		        fruits.add("Grape");
		        fruits.add("Mango");

		        System.out.println("Original fruits HashSet: " + fruits);

		    
		        System.out.print("Enter the fruit to remove: ");
		        String nc = scanner.nextLine();

		        boolean a=true;
		        for(String v:fruits) {
		        	if(v.equals(nc)) {
		        		System.out.println(nc+" exists");
		        		a=false;
		        		break;	
		        	}
		        }
		     if(a) {
		    	 System.out.println(nc+" doesn't exists");
		     }
		        
		  
	}

}
