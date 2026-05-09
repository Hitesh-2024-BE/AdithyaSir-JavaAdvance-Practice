package javaad;

import java.util.HashSet;
import java.util.Scanner;

public class HashSet12 {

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
       
        System.out.println("a: "+set);
        System.out.println("b: "+set2);
        System.out.println("a intersection b: ");
        for (int x:set) {
        	for (int y:set2) {
        		if(x==y) {
        			System.out.println(x);
        		}
        }
	}

	}
}
