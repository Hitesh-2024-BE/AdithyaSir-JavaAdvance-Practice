package javaad;

import java.util.Scanner;
import java.util.TreeSet;

public class TreeSet2 {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        TreeSet<String> cities = new TreeSet<>();

	        System.out.println("Enter 5 city names:");

	        for (int i = 0; i < 5; i++) {
	            String city = sc.nextLine();   
	            cities.add(city);             
	        }

	        System.out.println("TreeSet of cities: " + cities);
	}

}
