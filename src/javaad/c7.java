package javaad;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class c7 {

	public static void main(String[] args) {
		ArrayList <Integer> c = new ArrayList <>(); 
		 
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<=3;i++) {
			System.out.println("enter number:");
			int d= sc.nextInt();
			c.add(d);
		}
		System.out.println(c.toString());
		
		ArrayList <Integer> b = new ArrayList <>(); 
		for(int i=c.size()-1;i>=0;i--) {
			b.add(c.get(i));
		}
		System.out.println(b.toString());
	}

}
