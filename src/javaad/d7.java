package javaad;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class d7 {

	public static void main(String[] args) {
		List <String> c = new LinkedList <>(); 
		 
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<=6;i++) {
			System.out.println("enter name:");
			String d= sc.next();
			c.add(d);
		}
		System.out.println(c);
		int a=c.size()/2;
		System.out.println(c.get(a));
		
	}

}
