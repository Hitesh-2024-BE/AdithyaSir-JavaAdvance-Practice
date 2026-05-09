package javaad;

import java.util.ArrayList;
import java.util.Scanner;

public class c10 {

	public static void main(String[] args) {
		ArrayList <Integer> c = new ArrayList <>(); 
		 
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<=6;i++) {
			System.out.println("enter number:");
			int d= sc.nextInt();
			c.add(d);
		}
		System.out.println(c);
		
		int count=0;
		for(int i=0;i<c.size();i++) {
			for(int j=1+count;j<c.size();j++) {
				if(c.get(i)==c.get(j)) {
					c.set(j, 101);
				}
			}
			count++;
		}
		System.out.println("after "+c);
	}

}
