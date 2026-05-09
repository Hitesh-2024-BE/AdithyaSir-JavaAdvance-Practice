package javaad;

import java.util.HashSet;
import java.util.Scanner;

public class HashSet14 {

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
        
        boolean v= set.containsAll(set2);
        System.out.println(v);
        
        int count=0;
        for (int x:set) {
        	for (int y:set2) {
        		
        		if(x==y) {
        			System.out.println(x);
        			count++;
        			break;
                }
        }
	}
        if(count==set2.size()) {
        	System.out.println("set2 is subset of set");
        }
        else {
        	System.out.println("set2 is not subset of set");
        }
        
       
	}

}
