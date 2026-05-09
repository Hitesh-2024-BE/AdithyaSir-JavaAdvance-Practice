package javaad;

import java.util.Scanner;
import java.util.Vector;

public class Vector2 {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        Vector<String> n = new Vector<>();
	        for (int i = 1; i <= 5; i++) {
	        	 System.out.println("Enter name "+i+":");
	            String value = sc.nextLine();
	           n.add(value);
	        }
	        
	        System.out.println("Before: "+ n.toString());
	        for (int j = 1; j <=n.size(); j++) {
	        	if(j==2) {
	        		n.remove(j);
	        		break;
	        	}
	        	else {
	        		continue;
	        	}
	        }
	        System.out.println("After: "+n.toString());
	}

}
