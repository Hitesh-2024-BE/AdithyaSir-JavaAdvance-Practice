package javaad;

import java.util.*;
import java.util.Scanner;


public class HashSet10 {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        HashSet<String> cities = new HashSet<>();

	        System.out.println("Enter 5 city names:");

	        for (int i = 0; i < 5; i++) {
	            String city = sc.nextLine();   
	            cities.add(city);             
	        }
	          
	        System.out.println("HashSet of cities: " + cities);
	        
	        String[] arr = new String[cities.size()];
	        
	        int i=0;
	        for(String c:cities) {
	        	arr[i]=c;
	        	i++;
	        }
	        
	        System.out.println("Array elements");
	        for (int j = 0; j < arr.length; j++) {
	        	System.out.println(arr[j]);
	        }
	       
	}
}
