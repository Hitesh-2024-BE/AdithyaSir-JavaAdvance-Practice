package javaad;

import java.util.HashSet;
import java.util.Scanner;

public class HashSet13 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        HashSet<Integer> set = new HashSet<>();
        
        System.out.println("Set");
        for (int i = 0; i < 5; i++) {
        	System.out.println("Enter number:");
     	  set.add(sc.nextInt());
        }
       
        HashSet<Integer> set2 = new HashSet<>();
        
        System.out.println("Set2");
        for (int i = 0; i < 3; i++) {
        	System.out.println("Enter number:");
     	  set2.add(sc.nextInt());
        }
       
        HashSet<Integer> set3 = new HashSet<>();
        
        System.out.println(set);
        System.out.println(set2);
        System.out.println("unique elements in set are: ");
        
        for (int x:set) {
        	for (int y:set2) {
        		boolean f=(y==x);
        
        		if(f) {
        			System.out.println(x);
        			set3.add(x);
        		}
        }
	}
        set.removeAll(set3);
        System.out.println("unique elements in set are: "+set);
        
	}
}
