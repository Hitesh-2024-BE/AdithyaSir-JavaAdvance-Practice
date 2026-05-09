package javaad;

import java.util.ArrayList;
import java.util.Scanner;

public class c9 {

	public static void main(String[] args) {
		ArrayList <Integer> c = new ArrayList <>(); 
		 
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<=6;i++) {
			System.out.println("enter number:");
			int d= sc.nextInt();
			c.add(d);
		}
		System.out.println(c);
		int j=0;
		for(int i=0;i<c.size()-j;i++) {
			if(c.get(i)== 0) {
				c.remove(i);
				c.add(0);
				i--;
				j++;
			}
		}
		System.out.println(c);
	}
}
