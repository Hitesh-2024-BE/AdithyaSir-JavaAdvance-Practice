package javaad;

import java.util.HashSet;

public class HashSet3 {

	public static void main(String[] args) {
		
		        HashSet<Integer> set = new HashSet<>();

		        set.add(10);
		        set.add(20);
		        set.add(30);
		        set.add(20);   
		       
		        System.out.println("HashSet elements: " + set);

		        System.out.println("Size of HashSet: " + set.size());
		    
	}

}
