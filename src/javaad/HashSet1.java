package javaad;

	import java.util.HashSet;
	import java.util.Scanner;

	public class HashSet1 {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        HashSet<String> cities = new HashSet<>();

	        System.out.println("Enter 5 city names:");

	        for (int i = 0; i < 5; i++) {
	            String city = sc.nextLine();   
	            cities.add(city);             
	        }

	        System.out.println("HashSet of cities: " + cities);
	    }
	}

