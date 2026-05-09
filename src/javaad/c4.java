package javaad;

import java.util.*;
import java.util.Scanner;

public class c4 {

	public static void main(String[] args) {
		ArrayList <Integer> a = new ArrayList <>(); 
		 Scanner sc= new Scanner(System.in);
		for(int i=0;i<=6;i++) {
			System.out.println("enter number:");
			int b= sc.nextInt();
			a.add(b);
		}
		System.out.println(a.toString());
		//System.out.println(a.get(0)==a.get(1));
		// for(int i = 0; i <6; i++) { 
		/*wrong. ArrayList size becomes 6, then 5, etc.But your loop still tries to access 
		  a.get(j) up to j = 6 .This causes:IndexOutOfBoundsException*/

		 for(int i = 0; i < a.size(); i++) { 
			for(int j=/*0+*/ i;j<a.size()-1;j++) {
			//if(a.get(i)==a.get(j)) { //WRONG .This compares the memory reference, not value.
				if(a.get(i).equals(a.get(j+1))) {
				a.remove(j+1);
				j--;
			}
			}
		}
		
		/*Set <Integer> se = new HashSet <>(); 
		for(int i=0;i<=6;i++) {
			se.add(a.get(i));
			
		}*/
		System.out.println(a.toString());
		
	}

}




