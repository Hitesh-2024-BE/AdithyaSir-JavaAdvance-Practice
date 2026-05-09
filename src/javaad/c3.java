package javaad;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class c3 {

	public static void main(String[] args) {
		ArrayList <String> a = new ArrayList <>(); 
		 Scanner sc= new Scanner(System.in);
		 int n=5;
		for(int i=0;i<n;i++) {
			System.out.println("Enter name: ");
			String b= sc.nextLine();
			
			a.add(b);
		}

		for(int i=0;i<n;i++) {
			for(int j=0;j<n-i-1;j++) {
				if(a.get(j).compareTo(a.get(j+1))>0) {
					String x=a.get(j);
					String y=a.get(j+1);
					/*a.remove(j);
					a.remove(j);
					a.add(j, y);
					a.add(j+1,x);*/
					a.set(j, y);
					a.set(j+1,x);
				
				}
			}
			
		}
		System.out.println(a);
		//Collections.sort(a);
		//System.out.println(a);
	}

}
