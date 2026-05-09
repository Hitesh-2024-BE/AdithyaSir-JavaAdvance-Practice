package javaad;

import java.util.Iterator;
import java.util.Scanner;
import java.util.TreeSet;

public class TreeSet5 {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        TreeSet<String> cities = new TreeSet<>();

	        System.out.println("Enter 5 city names:");

	        for (int i = 0; i < 5; i++) {
	            String city = sc.nextLine();   
	            cities.add(city);             
	        }

	        System.out.println("TreeSet of cities: " + cities);
	        Iterator it=cities.iterator();
	        int count = 0;

	        while (it.hasNext() && count < 2) {
	            it.next();
	            it.remove();
	            count++;
	        }
	       
	        System.out.println("TreeSet of cities: " + cities);
	}

}
