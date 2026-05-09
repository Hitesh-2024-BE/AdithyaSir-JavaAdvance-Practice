package javaad;

import java.util.HashSet;
import java.util.Scanner;

public class HashSet9 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        HashSet<Integer> set = new HashSet<>();
        
        System.out.println("Set");
        for (int i = 0; i < 5; i++) {
        	System.out.println("Enter number:");
     	  set.add(sc.nextInt());
        }
       
        HashSet<Integer> set2 = new HashSet<>(set);
        System.out.println(set2);
        
	}

}
