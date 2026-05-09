package javaad;

import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.Set;

public class LinkedHashSet1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		LinkedList <Integer> c = new LinkedList <>();
		for(int i=1;i<=5;i++) {
			System.out.println("Enter");
			int a=sc.nextInt();
			c.add(a);
		}
		System.out.println(c);
		
		LinkedHashSet <Integer> b=new LinkedHashSet<>();
		for(int i=0;i<=c.size()-1;i++) {
			b.add(c.get(i));
		}
		System.out.println(b);
	}

}
