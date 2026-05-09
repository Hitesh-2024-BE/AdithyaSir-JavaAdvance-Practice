package javaad;

import java.util.ArrayList;
import java.util.Scanner;

public class c5 {

	public static void main(String[] args) {
		ArrayList <Integer> a = new ArrayList <>(); 
		 Scanner sc= new Scanner(System.in);
		for(int i=0;i<=3;i++) {
			System.out.println("enter number:");
			int b= sc.nextInt();
			a.add(b);
		}
		System.out.println(a.toString());
		
		ArrayList <Integer> c = new ArrayList <>(); 
		 
		for(int i=0;i<=3;i++) {
			System.out.println("enter number:");
			int d= sc.nextInt();
			c.add(d);
		}
		System.out.println(c.toString());
		
		ArrayList <Integer> e = new ArrayList <>(a); 
		
		for(int i=0;i<=3;i++) {
			e.add(c.get(i));
		}
		
		System.out.println(a.toString());
		System.out.println(c.toString());
		System.out.println("Merged: "+e.toString());
	}

}
