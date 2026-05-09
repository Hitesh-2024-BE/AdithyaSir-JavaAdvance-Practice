package javaad;

import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Scanner;

public class LinkedHashSet2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		LinkedHashSet <String> c = new LinkedHashSet <>();
		for(int i=1;i<=5;i++) {
			System.out.println("Enter");
			String a=sc.nextLine();
			c.add(a);
		}
		
		for(int i=0;i<c.size();i++) {
			for(int j=0;j<c.size()-i-1;j++) {
						
			}
		}
		
		System.out.println(c);
	}

}
