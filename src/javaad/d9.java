package javaad;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class d9 {

	public static void main(String[] args) {
		List <Integer> a = new LinkedList <>(); 
		 Scanner sc= new Scanner(System.in);
		for(int i=0;i<=3;i++) {
			System.out.println("enter number:");
			int b= sc.nextInt();
			a.add(b);
		}
		
		List <Integer> c = new LinkedList <>(); 
		for(int i=0;i<=3;i++) {
			System.out.println("enter number:");
			int d= sc.nextInt();
			c.add(d);
		}
		
		List <Integer> e = new LinkedList <>(); 
		for(int i=0;i<=3;i++) {
			e.add(a.get(i));
		}
		for(int i=0;i<=3;i++) {
			e.add(c.get(i));
		}
		
		System.out.println(a.toString());
		System.out.println(c.toString());
		System.out.println("Merged: "+e.toString());
		
		for(int i=0;i<e.size();i++) {
			for(int j=0;j<e.size()-i-1;j++) {
				if(e.get(j).compareTo(e.get(j+1))>0) {
					int x=e.get(j);
					int y=e.get(j+1);
					e.set(j, y);
					e.set(j+1,x);
				
				}
			}
			
		}
		System.out.println("Sorted: "+e);
	}

}
