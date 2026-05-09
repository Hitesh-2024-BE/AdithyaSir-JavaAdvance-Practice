package javaad;

import java.util.Scanner;
import java.util.TreeSet;

public class TreeSet3 {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        TreeSet<String> cities = new TreeSet<>();

	        System.out.println("Enter 5 city names:");

	        for (int i = 0; i < 5; i++) {
	            String city = sc.nextLine();   
	            cities.add(city);             
	        }

	        System.out.println(cities.higher("1"));
	        System.out.println(cities.lower("4"));
	        System.out.println(cities.first());
	        System.out.println(cities.last()
	        		);
	        System.out.println("TreeSet of cities: " + cities);
	}

}
