package javaad;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class HashSet5 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
        HashSet<Integer> set = new HashSet<>(5);
        
        for (int i = 0; i < 5; i++) {
        	System.out.println("Enter number:");
     	  set.add(sc.nextInt());
        }
       
        System.out.println("Using for each loop");
       for(int n:set) {
    	  System.out.print(n+"  ");
       }
       
       System.out.println();
       System.out.println("Using iterator");
       Iterator it=set.iterator();
       while(it.hasNext()) {
    	   System.out.print(it.next()+"  ");
       }
       
	}

}
