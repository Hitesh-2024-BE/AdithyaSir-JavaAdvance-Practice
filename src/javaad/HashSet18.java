package javaad;

import java.util.HashSet;
import java.util.Scanner;

public class HashSet18 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        HashSet<Integer> set = new HashSet<>();
        
        System.out.println("Set");
        for (int i = 0; i < 9; i++) {
        	System.out.println("Enter number:");
     	  set.add(sc.nextInt());
        }
        System.out.println(set.size()+" distinct number are present in hashset");
	}

}
