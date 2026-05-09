package javaad;

import java.util.HashSet;
import java.util.Scanner;

public class TreeSet1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        HashSet<Integer> n=new HashSet<>();

        System.out.println("Enter 5 number:");

        for (int i = 0; i < 5; i++) {
            int no = sc.nextInt();   
            n.add(no);             
        }

        System.out.println("TreeSet of cities: " + n);
	}

}
