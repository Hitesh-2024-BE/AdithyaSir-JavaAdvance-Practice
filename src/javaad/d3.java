package javaad;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class d3 {
	 public static void main(String[] args) {
	   LinkedList<Integer> list = new LinkedList<>();
	   
	   Scanner sc=new Scanner(System.in);
		for(int i=0;i<=6;i++) {
			System.out.println("enter number:");
			int d= sc.nextInt();
			list.add(d);
		}
		System.out.println("list"+list);
		Iterator <Integer>it=list.iterator();

		ArrayList <Integer> c = new ArrayList <>(list); 

//		while(it.hasNext()) {
//		    c.add(it.next());
//		   
//		}
		System.out.println("Arraylist"+c);
}
}
