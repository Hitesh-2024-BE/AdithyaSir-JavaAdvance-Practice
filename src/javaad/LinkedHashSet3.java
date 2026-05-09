package javaad;

import java.util.LinkedHashSet;
import java.util.Scanner;

public class LinkedHashSet3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		LinkedHashSet <Integer> c = new LinkedHashSet <>();
		for(int i=1;i<=5;i++) {
			System.out.println("Enter");
			int a=sc.nextInt();
			c.add(a);
		}
		System.out.println("Enter an element");
		int b=sc.nextInt();
		
		for(int d:c) {
			if(d==b) {
			System.out.println(b+" exists");
			}
		}
		
	}

}
