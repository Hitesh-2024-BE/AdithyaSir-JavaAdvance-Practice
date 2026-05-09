package javaad;

import java.util.HashSet;
import java.util.Scanner;

public class HashSet7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        HashSet<Integer> set = new HashSet<>(5);
        
        for (int i = 0; i < 5; i++) {
        	System.out.println("Enter number:");
     	  set.add(sc.nextInt());
        }
       
        System.out.println(set);
	}

}
