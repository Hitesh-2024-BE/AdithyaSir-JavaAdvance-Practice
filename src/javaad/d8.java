package javaad;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class d8 {

	public static void main(String[] args) {
		List <Integer> a = new LinkedList <>(); 
		 Scanner sc= new Scanner(System.in);
		for(int i=0;i<=6;i++) {
			System.out.println("enter number:");
			int b= sc.nextInt();
			a.add(b);
		}
		System.out.println(a.toString());
		
		 for(int i = 0; i < a.size(); i++) { 
				for(int j=i;j<a.size()-1;j++) {
		
					if(a.get(i).equals(a.get(j+1))) {
					a.remove(j+1);
					j--;
				}
				}
			}
		
		System.out.println(a);
	}

	}


